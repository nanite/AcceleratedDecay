package pro.mikey.accelerateddecay.mixins;

import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(LeavesBlock.class)
public interface LeavesBlockAccessor {
    @Invoker("decaying")
    boolean acceleratedDecay$decaying(BlockState state);
}
