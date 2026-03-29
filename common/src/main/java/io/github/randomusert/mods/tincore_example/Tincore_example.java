package io.github.randomusert.mods.tincore_example;


import io.github.randomusert.mods.tincore_example.blocks.ModBlocks;
import io.github.randomusert.mods.tincore_example.items.ModItems;

public final class Tincore_example {
    public static final String MOD_ID = "tincore_example";

    public static void init() {
        ModBlocks.init();
        ModItems.init();
    }
}
