package io.github.randomusert.mods.tincore_example.items;

import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.DeferredSupplier;
import dev.architectury.registry.registries.RegistrySupplier;
import io.github.randomusert.mods.tincore_example.Tincore_example;
import io.github.randomusert.mods.tincore_example.blocks.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Tincore_example.MOD_ID, Registries.ITEM);

    public static final DeferredSupplier<Item> EXAMPLE_ITEM = ITEMS.register("example_item",
            () -> new ExampleItem(new Item.Properties()));

    public static final RegistrySupplier<BlockItem> BASIC_TIN_ENERGY_CUBE = ITEMS.register("example_block",
            () -> new BlockItem(ModBlocks.EXAMPLE_BLOCK.get(), new Item.Properties()));

    public static void init() {
        ITEMS.register();
    }
}
