package pro.mikey.accelerateddecay.forge;

import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.fml.common.Mod;
import pro.mikey.accelerateddecay.AcceleratedDecay;

@Mod(AcceleratedDecay.MOD_ID)
public class AcceleratedDecayForge {
    public AcceleratedDecayForge() {
        AcceleratedDecay.init();
        MinecraftForge.EVENT_BUS.addListener(this::levelTick);
    }

    private void levelTick(TickEvent.WorldTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.world instanceof ServerWorld)) {
            return;
        }

        AcceleratedDecay.levelTick((ServerWorld) event.world);
    }
}
