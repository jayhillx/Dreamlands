package com.dreamlands.core.other;

import com.dreamlands.common.item.DreamSpawnEggItem;
import com.dreamlands.core.init.DreamBlocks;
import com.dreamlands.core.init.DreamItems;
import com.dreamlands.util.BlockDataHelper;
import net.minecraft.core.dispenser.DispenseItemBehavior;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DispenserBlock;

import java.util.function.Supplier;

public class DreamCompat {

    public static void registerFlammables() {
        ///DreamBlockFamilies.getAllFamilies().filter(DreamBlockFamily::isFlammable).forEach(DreamCompat::flammableWood);
        flammablePlants(DreamBlocks.DREAMY_GRASS);
        flammablePlants(DreamBlocks.TALL_DREAMY_GRASS);
        flammableLeaves(DreamBlocks.FOREST_SHRUB_LEAVES);
        flammablePlants(DreamBlocks.FOREST_SHRUB);
        flammablePlants(DreamBlocks.CATNIP_BUSH);
        flammablePlants(DreamBlocks.GROUND_IVY);
        flammablePlants(DreamBlocks.CLOVERS);
        flammablePlants(DreamBlocks.WHITE_CLOVERS);
        flammablePlants(DreamBlocks.PINK_CLOVERS);
        flammablePlants(DreamBlocks.PERIWINKLE);
        flammablePlants(DreamBlocks.PETUNIA);
        flammablePlants(DreamBlocks.PINK_FOXGLOVE);
        flammablePlants(DreamBlocks.PINK_HYACINTH);
        flammablePlants(DreamBlocks.MAGENTA_HYACINTH);
        flammablePlants(DreamBlocks.PURPLE_HYACINTH);
        flammablePlants(DreamBlocks.PURPLE_LUPINE);
        flammablePlants(DreamBlocks.PINK_ZINNIA);
        flammablePlants(DreamBlocks.MAGENTA_ZINNIA);
        flammablePlants(DreamBlocks.RED_ZINNIA);
        flammablePlants(DreamBlocks.ORANGE_ZINNIA);
        flammablePlants(DreamBlocks.WHITE_ZINNIA);
        flammablePlants(DreamBlocks.VIOLETS);

        flammableLeaves(DreamBlocks.DREAMY_LEAVES);
        flammableLeaves(DreamBlocks.ASPEN_LEAVES);
        flammableLeaves(DreamBlocks.EVERGREEN_LEAVES);
        flammableLeaves(DreamBlocks.ETHEREAL_LEAVES);
        flammableLeaves(DreamBlocks.LILAC_BUSH_LEAVES);
        flammablePlants(DreamBlocks.LILAC_BUSH);
        flammableLeaves(DreamBlocks.WISTERIA_LEAVES);
        flammableLeaves(DreamBlocks.WISTERIA_BLOSSOMS);
        flammablePlants(DreamBlocks.WISTERIA);
        flammablePlants(DreamBlocks.WISTERIA_PLANT);
        flammablePlants(DreamBlocks.WALL_WISTERIA);
        flammableLeaves(DreamBlocks.MYSTICAL_LEAVES);
        flammableLeaves(DreamBlocks.FAIRY_ROSE_BUSH_LEAVES);
        flammablePlants(DreamBlocks.FAIRY_ROSE_BUSH);
    }

    ///private static void flammableWood(DreamBlockFamily family) {
    ///    family.getVariants().forEach((variant, block) -> {
    ///        switch (variant) {
    ///            case LOG, WOOD, STRIPPED_LOG, STRIPPED_WOOD -> BlockDataHelper.flammable(block, 5, 5);
    ///            case PLANKS, STAIRS, SLAB, FENCE, FENCE_GATE, BUTTON, PRESSURE_PLATE, TRAPDOOR, DOOR, SIGN -> BlockDataHelper.flammable(block, 5, 20);
    ///        }
    ///    });
    ///}

    private static void flammableLeaves(Supplier<Block> block) {
        BlockDataHelper.registerFlammable(block, 30, 60);
    }

    private static void flammablePlants(Supplier<Block> block) {
        BlockDataHelper.registerFlammable(block, 60, 100);
    }

    public static void registerCompostables() {
        BlockDataHelper.registerCompostable(DreamItems.DREAMY_GRASS, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.TALL_DREAMY_GRASS, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.FOREST_SHRUB_LEAVES, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.FOREST_SHRUB, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.FOREST_MOSS_BLOCK, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.FOREST_MOSS_CARPET, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.FOREST_MUSHROOM_BLOCK, 0.85F);
        BlockDataHelper.registerCompostable(DreamItems.FOREST_MUSHROOM, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.CATNIP_BUSH, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.GROUND_IVY, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.CLOVERS, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.WHITE_CLOVERS, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.PINK_CLOVERS, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.PERIWINKLE, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.PETUNIA, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.PINK_FOXGLOVE, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.PINK_HYACINTH, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.MAGENTA_HYACINTH, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.PURPLE_HYACINTH, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.PURPLE_LUPINE, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.PINK_ZINNIA, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.MAGENTA_ZINNIA, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.RED_ZINNIA, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.ORANGE_ZINNIA, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.WHITE_ZINNIA, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.VIOLETS, 0.3F);
        ///////////////////////////////////////
        BlockDataHelper.registerCompostable(DreamItems.DREAMY_LEAVES, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.DREAMY_SAPLING, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.DREAMY_MUSHROOM_BLOCK, 0.85F);
        BlockDataHelper.registerCompostable(DreamItems.DREAMY_MUSHROOM, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.ASPEN_LEAVES, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.ASPEN_SAPLING, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.EVERGREEN_LEAVES, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.EVERGREEN_SAPLING, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.TOADSTOOL, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.TOADSTOOL_BLOCK, 0.85F);
        BlockDataHelper.registerCompostable(DreamItems.ETHEREAL_LEAVES, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.ETHEREAL_SAPLING, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.LILAC_BUSH_LEAVES, 0.65F);
        BlockDataHelper.registerCompostable(DreamItems.LILAC_BUSH, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.PINK_COTTON_CANDY_SAPLING, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.BLUE_COTTON_CANDY_SAPLING, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.WISTERIA_LEAVES, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.WISTERIA_BLOSSOMS, 0.65F);
        BlockDataHelper.registerCompostable(DreamItems.WISTERIA_SAPLING, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.WISTERIA, 0.65F);
        BlockDataHelper.registerCompostable(DreamItems.MYSTICAL_LEAVES, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.MYSTICAL_SAPLING, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.FAIRY_ROSE_BUSH_LEAVES, 0.65F);
        BlockDataHelper.registerCompostable(DreamItems.FAIRY_ROSE_BUSH, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.PINK_MUSHROOM, 0.3F);
        BlockDataHelper.registerCompostable(DreamItems.PINK_MUSHROOM_BLOCK, 0.85F);
    }

    public static void registerStrippables() {
        BlockDataHelper.registerStrippable(DreamBlocks.DREAMY_LOG, DreamBlocks.STRIPPED_DREAMY_LOG);
        BlockDataHelper.registerStrippable(DreamBlocks.DREAMY_WOOD, DreamBlocks.STRIPPED_DREAMY_WOOD);
        BlockDataHelper.registerStrippable(DreamBlocks.ASPEN_LOG, DreamBlocks.STRIPPED_ASPEN_LOG);
        BlockDataHelper.registerStrippable(DreamBlocks.ASPEN_WOOD, DreamBlocks.STRIPPED_ASPEN_WOOD);
        BlockDataHelper.registerStrippable(DreamBlocks.EVERGREEN_LOG, DreamBlocks.STRIPPED_EVERGREEN_LOG);
        BlockDataHelper.registerStrippable(DreamBlocks.EVERGREEN_WOOD, DreamBlocks.STRIPPED_EVERGREEN_WOOD);
        BlockDataHelper.registerStrippable(DreamBlocks.ETHEREAL_LOG, DreamBlocks.STRIPPED_ETHEREAL_LOG);
        BlockDataHelper.registerStrippable(DreamBlocks.ETHEREAL_WOOD, DreamBlocks.STRIPPED_ETHEREAL_WOOD);
        BlockDataHelper.registerStrippable(DreamBlocks.CANDY_LOG, DreamBlocks.STRIPPED_CANDY_LOG);
        BlockDataHelper.registerStrippable(DreamBlocks.CANDY_WOOD, DreamBlocks.STRIPPED_CANDY_WOOD);
        BlockDataHelper.registerStrippable(DreamBlocks.WISTERIA_LOG, DreamBlocks.STRIPPED_WISTERIA_LOG);
        BlockDataHelper.registerStrippable(DreamBlocks.WISTERIA_WOOD, DreamBlocks.STRIPPED_WISTERIA_WOOD);
        BlockDataHelper.registerStrippable(DreamBlocks.MYSTICAL_LOG, DreamBlocks.STRIPPED_MYSTICAL_LOG);
        BlockDataHelper.registerStrippable(DreamBlocks.MYSTICAL_WOOD, DreamBlocks.STRIPPED_MYSTICAL_WOOD);
        BlockDataHelper.registerStrippable(DreamBlocks.MUSHROOM_STEM, DreamBlocks.STRIPPED_MUSHROOM_STEM);
        BlockDataHelper.registerStrippable(DreamBlocks.MUSHROOM_HYPHAE, DreamBlocks.STRIPPED_MUSHROOM_HYPHAE);
    }

    public static void registerDispenserBehavior() {
        DreamSpawnEggItem.SPAWN_EGGS.forEach((item) -> {
            DispenseItemBehavior behavior = item.defaultDispenseBehavior();
            if (behavior != null) {
                DispenserBlock.registerBehavior(item, behavior);
            }

            DreamSpawnEggItem.TYPE_MAP.put(item.entityType, item);
        });
    }

}