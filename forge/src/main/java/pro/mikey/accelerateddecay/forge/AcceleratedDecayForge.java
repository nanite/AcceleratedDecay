package pro.mikey.accelerateddecay.forge;

import net.minecraft.server.level.ServerLevel;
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

    private void levelTick(TickEvent.LevelTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.level instanceof ServerLevel serverLevel)) {
            return;
        }

        AcceleratedDecay.levelTick(serverLevel);
    }
}
