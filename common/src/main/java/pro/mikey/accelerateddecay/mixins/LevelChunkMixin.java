package pro.mikey.accelerateddecay.mixins;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pro.mikey.accelerateddecay.AcceleratedDecay;

@Mixin(LevelChunk.class)
public abstract class LevelChunkMixin {
    @Inject(method = "setBlockState", at = @At("RETURN"))
    private void acceleratedDecay$onSetBlockState(BlockPos pos, BlockState state, boolean isMoving, CallbackInfoReturnable<BlockState> cir) {
        // A null return means the state did not change
        BlockState oldState = cir.getReturnValue();
        if (oldState == null) {
            return;
        }

        Level level = ((LevelChunk) (Object) this).getLevel();
        AcceleratedDecay.onLeafStateChanged(level, pos, oldState, state);
    }
}
