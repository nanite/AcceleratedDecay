package pro.mikey.accelerateddecay.fabric;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import pro.mikey.accelerateddecay.AcceleratedDecay;

public class AcceleratedDecayFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        ServerTickEvents.END_LEVEL_TICK.register(AcceleratedDecay::levelTick);
    }
}
