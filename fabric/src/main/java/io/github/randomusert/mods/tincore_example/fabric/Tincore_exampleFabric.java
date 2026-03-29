package io.github.randomusert.mods.tincore_example.fabric;

import io.github.randomusert.mods.tincore_example.Tincore_example;
import net.fabricmc.api.ModInitializer;

public final class Tincore_exampleFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        // This code runs as soon as Minecraft is in a mod-load-ready state.
        // However, some things (like resources) may still be uninitialized.
        // Proceed with mild caution.

        // Run our common setup.
        Tincore_example.init();
    }
}
