package pro.mikey.accelerateddecay.mixins;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pro.mikey.accelerateddecay.AcceleratedDecay;

@Mixin(Chunk.class)
public abstract class LevelChunkMixin {
    @Inject(method = "setBlockState", at = @At("RETURN"))
    private void acceleratedDecay$onSetBlockState(BlockPos pos, BlockState state, boolean isMoving, CallbackInfoReturnable<BlockState> cir) {
        // A null return means the state did not change
        BlockState oldState = cir.getReturnValue();
        if (oldState == null) {
            return;
        }

        World level = ((Chunk) (Object) this).getLevel();
        AcceleratedDecay.onLeafStateChanged(level, pos, oldState, state);
    }
}
