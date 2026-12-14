package pro.mikey.accelerateddecay.neoforge;

import net.minecraft.server.level.ServerLevel;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.TickEvent;
import pro.mikey.accelerateddecay.AcceleratedDecay;

@Mod(AcceleratedDecay.MOD_ID)
public class AcceleratedDecayNeoforge {
    public AcceleratedDecayNeoforge() {
        AcceleratedDecay.init();
        NeoForge.EVENT_BUS.addListener(this::levelTick);
    }

    private void levelTick(TickEvent.LevelTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.level instanceof ServerLevel serverLevel)) {
            return;
        }

        AcceleratedDecay.levelTick(serverLevel);
    }
}
