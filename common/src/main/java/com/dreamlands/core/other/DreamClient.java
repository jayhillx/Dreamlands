package com.dreamlands.core.other;

import com.dreamlands.client.renderer.DreamBiomeColors;
import com.dreamlands.common.item.DreamSpawnEggItem;
import com.dreamlands.core.init.DreamBlocks;
import com.dreamlands.platform.event.client.*;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.ItemLike;

/**
 * A place for far too many client-side registrations to share between loaders.
 * <p>
 * Each entry is registered into a given platform and its way things are registered.
 */
public class DreamClient {

    public static void registerBlockRenderLayers(BlockRenderLayerRegistryEvent event) {
        event.accept(DreamBlocks.DREAMY_LEAVES.get(), RenderType.cutoutMipped());
        event.accept(DreamBlocks.DREAMY_LEAVES.get(), RenderType.cutoutMipped());

        event.accept(DreamBlocks.DREAMY_LEAVES.get(), RenderType.cutoutMipped());
        event.accept(DreamBlocks.DREAMY_SAPLING.get(), RenderType.cutout());
        event.accept(DreamBlocks.DREAMY_MUSHROOM.get(), RenderType.cutout());
        event.accept(DreamBlocks.ASPEN_LEAVES.get(), RenderType.cutoutMipped());
        event.accept(DreamBlocks.ASPEN_SAPLING.get(), RenderType.cutout());
        event.accept(DreamBlocks.EVERGREEN_LEAVES.get(), RenderType.cutoutMipped());
        event.accept(DreamBlocks.EVERGREEN_SAPLING.get(), RenderType.cutout());
        event.accept(DreamBlocks.TOADSTOOL.get(), RenderType.cutout());
        event.accept(DreamBlocks.ETHEREAL_LEAVES.get(), RenderType.cutoutMipped());
        event.accept(DreamBlocks.ETHEREAL_SAPLING.get(), RenderType.cutout());
        event.accept(DreamBlocks.LILAC_BUSH_LEAVES.get(), RenderType.cutoutMipped());
        event.accept(DreamBlocks.LILAC_BUSH.get(), RenderType.cutout());
        event.accept(DreamBlocks.PINK_COTTON_CANDY_SAPLING.get(), RenderType.cutout());
        event.accept(DreamBlocks.BLUE_COTTON_CANDY_SAPLING.get(), RenderType.cutout());
        event.accept(DreamBlocks.WISTERIA_LEAVES.get(), RenderType.cutoutMipped());
        event.accept(DreamBlocks.WISTERIA_BLOSSOMS.get(), RenderType.cutoutMipped());
        event.accept(DreamBlocks.WISTERIA_SAPLING.get(), RenderType.cutout());
        event.accept(DreamBlocks.WISTERIA.get(), RenderType.cutout());
        event.accept(DreamBlocks.MYSTICAL_LEAVES.get(), RenderType.cutoutMipped());
        event.accept(DreamBlocks.MYSTICAL_SAPLING.get(), RenderType.cutout());
        event.accept(DreamBlocks.FAIRY_ROSE_BUSH_LEAVES.get(), RenderType.cutoutMipped());
        event.accept(DreamBlocks.FAIRY_ROSE_BUSH.get(), RenderType.cutout());
        event.accept(DreamBlocks.PINK_MUSHROOM.get(), RenderType.cutout());

        event.accept(DreamBlocks.DREAMY_GRASS_BLOCK.get(), RenderType.cutoutMipped());
        event.accept(DreamBlocks.DREAMY_DIRT.get(), RenderType.cutoutMipped());
        event.accept(DreamBlocks.DREAMY_GRASS.get(), RenderType.cutout());
        event.accept(DreamBlocks.TALL_DREAMY_GRASS.get(), RenderType.cutout());
        event.accept(DreamBlocks.FOREST_SHRUB_LEAVES.get(), RenderType.cutoutMipped());
        event.accept(DreamBlocks.FOREST_SHRUB.get(), RenderType.cutout());
        event.accept(DreamBlocks.FOREST_MUSHROOM.get(), RenderType.cutout());
        event.accept(DreamBlocks.CATNIP_BUSH.get(), RenderType.cutout());
        event.accept(DreamBlocks.GROUND_IVY.get(), RenderType.cutout());
        event.accept(DreamBlocks.CLOVERS.get(), RenderType.cutout());
        event.accept(DreamBlocks.WHITE_CLOVERS.get(), RenderType.cutout());
        event.accept(DreamBlocks.PINK_CLOVERS.get(), RenderType.cutout());
        event.accept(DreamBlocks.PERIWINKLE.get(), RenderType.cutout());
        event.accept(DreamBlocks.PETUNIA.get(), RenderType.cutout());
        event.accept(DreamBlocks.PINK_FOXGLOVE.get(), RenderType.cutout());
        event.accept(DreamBlocks.PINK_HYACINTH.get(), RenderType.cutout());
        event.accept(DreamBlocks.MAGENTA_HYACINTH.get(), RenderType.cutout());
        event.accept(DreamBlocks.PURPLE_HYACINTH.get(), RenderType.cutout());
        event.accept(DreamBlocks.PURPLE_LUPINE.get(), RenderType.cutout());
        event.accept(DreamBlocks.PINK_ZINNIA.get(), RenderType.cutout());
        event.accept(DreamBlocks.MAGENTA_ZINNIA.get(), RenderType.cutout());
        event.accept(DreamBlocks.RED_ZINNIA.get(), RenderType.cutout());
        event.accept(DreamBlocks.ORANGE_ZINNIA.get(), RenderType.cutout());
        event.accept(DreamBlocks.WHITE_ZINNIA.get(), RenderType.cutout());
        event.accept(DreamBlocks.VIOLETS.get(), RenderType.cutout());
        event.accept(DreamBlocks.WISTERIA.get(), RenderType.cutout());
        event.accept(DreamBlocks.WALL_WISTERIA.get(), RenderType.cutout());
        
        event.accept(DreamBlocks.DREAMY_DOOR.get(), RenderType.cutout());
        event.accept(DreamBlocks.DREAMY_TRAPDOOR.get(), RenderType.cutout());

        event.accept(DreamBlocks.ASPEN_DOOR.get(), RenderType.cutout());
        event.accept(DreamBlocks.ASPEN_TRAPDOOR.get(), RenderType.cutout());

        event.accept(DreamBlocks.EVERGREEN_DOOR.get(), RenderType.cutout());
        event.accept(DreamBlocks.EVERGREEN_TRAPDOOR.get(), RenderType.cutout());

        event.accept(DreamBlocks.ETHEREAL_DOOR.get(), RenderType.cutout());
        event.accept(DreamBlocks.ETHEREAL_TRAPDOOR.get(), RenderType.cutout());

        event.accept(DreamBlocks.CANDY_DOOR.get(), RenderType.cutout());
        event.accept(DreamBlocks.CANDY_TRAPDOOR.get(), RenderType.cutout());

        event.accept(DreamBlocks.WISTERIA_DOOR.get(), RenderType.cutout());
        event.accept(DreamBlocks.WISTERIA_TRAPDOOR.get(), RenderType.cutout());

        event.accept(DreamBlocks.MYSTICAL_DOOR.get(), RenderType.cutout());
        event.accept(DreamBlocks.MYSTICAL_TRAPDOOR.get(), RenderType.cutout());

        event.accept(DreamBlocks.MUSHROOM_DOOR.get(), RenderType.cutout());
        event.accept(DreamBlocks.MUSHROOM_TRAPDOOR.get(), RenderType.cutout());
    }

    public static void registerBlockColors(BlockColorRegistryEvent event) {
        event.accept((state, level, pos, tintIndex) -> {
            if (tintIndex == 0) return getGrassColor(level, pos);
            if (tintIndex == 1) return DreamBiomeColors.getDefaultDirtColor();
            return -1;
            },
                DreamBlocks.DREAMY_GRASS_BLOCK.get()
        );

        event.accept((state, level, pos, tintIndex) -> tintIndex == 1 ? DreamBiomeColors.getDefaultDirtColor() : -1,
                DreamBlocks.DREAMY_DIRT.get(),
                DreamBlocks.DREAMY_DIRT_PATH.get()
        );

        event.accept((state, level, pos, tintIndex) -> tintIndex == 0 ? getFoliageColor(level, pos) : -1,
                DreamBlocks.DREAMY_LEAVES.get()
        );

        event.accept((state, level, pos, tintIndex) -> tintIndex == 0 ? getGrassColor(level, pos) : -1,
                DreamBlocks.DREAMY_GRASS.get(),
                DreamBlocks.TALL_DREAMY_GRASS.get()
        );
    }

    private static int getFoliageColor(BlockAndTintGetter level, BlockPos pos) {
        return level != null && pos != null
                ? BiomeColors.getAverageFoliageColor(level, pos)
                : DreamBiomeColors.getDefaultFoliageColor();
    }

    private static int getGrassColor(BlockAndTintGetter level, BlockPos pos) {
        return level != null && pos != null
                ? BiomeColors.getAverageGrassColor(level, pos)
                : DreamBiomeColors.getDefaultGrassColor();
    }

    public static void registerItemColors(ItemColorRegistryEvent event) {
        event.accept((stack, tint) -> ((DreamSpawnEggItem) stack.getItem()).getColor(tint), DreamSpawnEggItem.SPAWN_EGGS.toArray(ItemLike[]::new));

        event.accept((stack, tintIndex) -> {
            if (tintIndex == 0) return DreamBiomeColors.getDefaultGrassColor();
            if (tintIndex == 1) return DreamBiomeColors.getDefaultDirtColor();
            return -1;
        },
                DreamBlocks.DREAMY_GRASS_BLOCK.get());

        event.accept((stack, tintIndex) -> DreamBiomeColors.getDefaultDirtColor(),
                DreamBlocks.DREAMY_DIRT.get(),
                DreamBlocks.DREAMY_DIRT_PATH.get()
        );

        event.accept((stack, tintIndex) -> DreamBiomeColors.getDefaultFoliageColor(),
                DreamBlocks.DREAMY_LEAVES.get()
        );
    }

}