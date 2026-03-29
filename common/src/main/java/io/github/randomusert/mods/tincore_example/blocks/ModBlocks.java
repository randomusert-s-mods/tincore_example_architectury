package io.github.randomusert.mods.tincore_example.blocks;

import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import io.github.randomusert.mods.tincore_example.Tincore_example;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Tincore_example.MOD_ID, Registries.BLOCK);

    public static final RegistrySupplier<Block> EXAMPLE_BLOCK =
            BLOCKS.register("example_block", () -> new ExampleBlock(BlockBehaviour.Properties.of().requiresCorrectToolForDrops().strength(4f)));

    public static void init() {
        BLOCKS.register();
    }
}
