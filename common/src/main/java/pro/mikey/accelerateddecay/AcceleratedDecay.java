package pro.mikey.accelerateddecay;

import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.LevelEvent;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.gameevent.GameEvent;
import pro.mikey.accelerateddecay.mixins.LeavesBlockAccessor;

import java.util.Map;
import java.util.WeakHashMap;

public class AcceleratedDecay {
    public static final String MOD_ID = "accelerateddecay";

    /**
     * Leaves broken every tick, before any backlog is considered
     */
    private static final int BASE_PER_TICK = 5;

    /**
     * How many ticks it should take to catch up on a backlog
     */
    private static final int CATCH_UP_TICKS = 20;

    /**
     * Most time we'll spend breaking leaves in a single tick
     */
    private static final long MAX_TICK_TIME_NANOS = 2_000_000L;

    /**
     * Ticks to wait between playing the break sound and particles, so a large tree isn't too noisy
     */
    private static final int TICKS_BETWEEN_EFFECTS = 4;

    private static final int DECAY_DISTANCE = 7;

    /**
     * Anything past this is left to vanilla decay
     */
    private static final int MAX_QUEUED = 100_000;

    private static final Map<ServerLevel, DecayQueue> QUEUES = new WeakHashMap<>();

    public static void init() {
    }

    public static void onLeafStateChanged(Level level, BlockPos pos, BlockState oldState, BlockState newState) {
        if (!(level instanceof ServerLevel serverLevel) || !serverLevel.getServer().isSameThread()) {
            return;
        }

        // Newly placed leaves start at distance 7 until their first update, so only existing leaves count
        if (!oldState.is(BlockTags.LEAVES) || !isDecaying(newState) || isDecaying(oldState)) {
            return;
        }

        QUEUES.computeIfAbsent(serverLevel, l -> new DecayQueue()).add(pos.asLong());
    }

    public static void levelTick(ServerLevel level) {
        DecayQueue queue = QUEUES.get(level);
        if (queue == null || queue.isEmpty()) {
            return;
        }

        int toBreak = BASE_PER_TICK + queue.size() / CATCH_UP_TICKS;
        long deadline = System.nanoTime() + MAX_TICK_TIME_NANOS;
        boolean playEffects = level.getGameTime() >= queue.nextEffectsTick;
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

        while (toBreak > 0 && !queue.isEmpty() && System.nanoTime() < deadline) {
            pos.set(queue.poll());

            // Vanilla decays these when the chunk is loaded again
            LevelChunk chunk = level.getChunkSource().getChunkNow(SectionPos.blockToSectionCoord(pos.getX()), SectionPos.blockToSectionCoord(pos.getZ()));
            if (chunk == null) {
                continue;
            }

            BlockState state = chunk.getBlockState(pos);
            if (!isDecaying(state)) {
                continue;
            }

            breakLeaf(level, pos.immutable(), state, playEffects);
            if (playEffects) {
                queue.nextEffectsTick = level.getGameTime() + TICKS_BETWEEN_EFFECTS;
                playEffects = false;
            }

            toBreak--;
        }
    }

    private static boolean isDecaying(BlockState state) {
        if (!state.is(BlockTags.LEAVES)) {
            return false;
        }

        // Leaves can opt out of decay by overriding this, so ask the block instead of only reading its properties
        if (state.getBlock() instanceof LeavesBlock) {
            return ((LeavesBlockAccessor) state.getBlock()).acceleratedDecay$decaying(state);
        }

        return state.hasProperty(BlockStateProperties.PERSISTENT)
                && state.hasProperty(BlockStateProperties.DISTANCE)
                && !state.getValue(BlockStateProperties.PERSISTENT)
                && state.getValue(BlockStateProperties.DISTANCE) == DECAY_DISTANCE;
    }

    /**
     * Same as vanilla's destroyBlock, but particles and sound are optional
     */
    private static void breakLeaf(ServerLevel level, BlockPos pos, BlockState state, boolean playEffects) {
        if (playEffects) {
            level.levelEvent(LevelEvent.PARTICLES_DESTROY_BLOCK, pos, Block.getId(state));
        }

        BlockEntity blockEntity = state.hasBlockEntity() ? level.getBlockEntity(pos) : null;
        Block.dropResources(state, level, pos, blockEntity, null, ItemStack.EMPTY);

        if (level.setBlock(pos, level.getFluidState(pos).createLegacyBlock(), Block.UPDATE_ALL)) {
            level.gameEvent(GameEvent.BLOCK_DESTROY, pos, GameEvent.Context.of(null, state));
        }
    }

    private static final class DecayQueue {
        private final LongArrayFIFOQueue order = new LongArrayFIFOQueue();
        private final LongOpenHashSet queued = new LongOpenHashSet();
        private long nextEffectsTick;

        void add(long pos) {
            if (this.queued.size() >= MAX_QUEUED || !this.queued.add(pos)) {
                return;
            }

            this.order.enqueue(pos);
        }

        long poll() {
            long pos = this.order.dequeueLong();
            this.queued.remove(pos);
            return pos;
        }

        int size() {
            return this.order.size();
        }

        boolean isEmpty() {
            return this.order.isEmpty();
        }
    }
}
