package io.github.randomusert.mods.tincore_example.neoforge;

import io.github.randomusert.mods.tincore_example.Tincore_example;
import net.neoforged.fml.common.Mod;

@Mod(Tincore_example.MOD_ID)
public final class Tincore_exampleNeoForge {
    public Tincore_exampleNeoForge() {
        // Run our common setup.
        Tincore_example.init();
    }
}
