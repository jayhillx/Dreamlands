package com.dreamlands.core.init;

import com.dreamlands.Dreamlands;
import com.dreamlands.core.registry.Registration;
import com.dreamlands.core.registry.RegistryEntry;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class DreamCreativeTabs {
    public static final Registration<CreativeModeTab> CREATIVE_TABS = Registration.create(Registries.CREATIVE_MODE_TAB, Dreamlands.modId);

    public static final RegistryEntry<CreativeModeTab> DREAMLAND_TAB = CREATIVE_TABS.register("dreamland_tab", () -> CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
            .title(Component.translatable("itemGroup.dreamland"))
            .icon(() -> new ItemStack(DreamItems.DREAMLAND.get()))
            .displayItems((parameters, output) -> {
                output.accept(DreamItems.DREAMSTONE.get());
                output.accept(DreamItems.DREAMSTONE_STAIRS.get());
                output.accept(DreamItems.DREAMSTONE_SLAB.get());
                output.accept(DreamItems.DREAMSTONE_PRESSURE_PLATE.get());
                output.accept(DreamItems.DREAMSTONE_BUTTON.get());
                output.accept(DreamItems.DREAMSTONE_WALL.get());
                output.accept(DreamItems.COBBLED_DREAMSTONE.get());
                output.accept(DreamItems.COBBLED_DREAMSTONE_STAIRS.get());
                output.accept(DreamItems.COBBLED_DREAMSTONE_SLAB.get());
                output.accept(DreamItems.COBBLED_DREAMSTONE_WALL.get());
                output.accept(DreamItems.MOSSY_COBBLED_DREAMSTONE.get());
                output.accept(DreamItems.MOSSY_COBBLED_DREAMSTONE_STAIRS.get());
                output.accept(DreamItems.MOSSY_COBBLED_DREAMSTONE_SLAB.get());
                output.accept(DreamItems.MOSSY_COBBLED_DREAMSTONE_WALL.get());
                output.accept(DreamItems.DREAMSTONE_BRICKS.get());
                output.accept(DreamItems.DREAMSTONE_BRICK_STAIRS.get());
                output.accept(DreamItems.DREAMSTONE_BRICK_SLAB.get());
                output.accept(DreamItems.DREAMSTONE_BRICK_WALL.get());
                output.accept(DreamItems.CRACKED_DREAMSTONE_BRICKS.get());
                output.accept(DreamItems.CHISELED_DREAMSTONE_BRICKS.get());
                output.accept(DreamItems.MOSSY_DREAMSTONE_BRICKS.get());
                output.accept(DreamItems.MOSSY_DREAMSTONE_BRICK_STAIRS.get());
                output.accept(DreamItems.MOSSY_DREAMSTONE_BRICK_SLAB.get());
                output.accept(DreamItems.MOSSY_DREAMSTONE_BRICK_WALL.get());

                output.accept(DreamItems.DREAMY_GRASS_BLOCK.get());
                output.accept(DreamItems.DREAMY_DIRT_PATH.get());
                output.accept(DreamItems.DREAMY_DIRT.get());
                output.accept(DreamItems.DREAMY_GRASS.get());
                output.accept(DreamItems.TALL_DREAMY_GRASS.get());

                output.accept(DreamItems.DREAMY_MUSHROOM_BLOCK.get());
                output.accept(DreamItems.DREAMY_MUSHROOM.get());

                output.accept(DreamItems.PINK_MUSHROOM_BLOCK.get());
                output.accept(DreamItems.PINK_MUSHROOM.get());

                output.accept(DreamItems.FAIRY_ROSE_BUSH_LEAVES.get());
                output.accept(DreamItems.FAIRY_ROSE_BUSH.get());
                output.accept(DreamItems.LILAC_BUSH_LEAVES.get());
                output.accept(DreamItems.LILAC_BUSH.get());
                output.accept(DreamItems.CATNIP_BUSH.get());

                output.accept(DreamItems.GROUND_IVY.get());
                output.accept(DreamItems.CLOVERS.get());
                output.accept(DreamItems.WHITE_CLOVERS.get());
                output.accept(DreamItems.PINK_CLOVERS.get());
                output.accept(DreamItems.PERIWINKLE.get());

                output.accept(DreamItems.PETUNIA.get());
                output.accept(DreamItems.PINK_FOXGLOVE.get());
                output.accept(DreamItems.PINK_HYACINTH.get());
                output.accept(DreamItems.MAGENTA_HYACINTH.get());
                output.accept(DreamItems.PURPLE_HYACINTH.get());
                output.accept(DreamItems.PURPLE_LUPINE.get());
                output.accept(DreamItems.PINK_ZINNIA.get());
                output.accept(DreamItems.MAGENTA_ZINNIA.get());
                output.accept(DreamItems.RED_ZINNIA.get());
                output.accept(DreamItems.ORANGE_ZINNIA.get());
                output.accept(DreamItems.WHITE_ZINNIA.get());
                output.accept(DreamItems.VIOLETS.get());
                output.accept(DreamItems.WISTERIA.get());

                output.accept(DreamItems.FOREST_SHRUB_LEAVES.get());
                output.accept(DreamItems.FOREST_SHRUB.get());
                output.accept(DreamItems.FOREST_MOSS_BLOCK.get());
                output.accept(DreamItems.FOREST_MOSS_CARPET.get());
                output.accept(DreamItems.FOREST_MUSHROOM_BLOCK.get());
                output.accept(DreamItems.FOREST_MUSHROOM.get());

                output.accept(DreamItems.TOADSTOOL_BLOCK.get());
                output.accept(DreamItems.TOADSTOOL.get());

                output.accept(DreamItems.DREAMY_LEAVES.get());
                output.accept(DreamItems.DREAMY_SAPLING.get());
                output.accept(DreamItems.DREAMY_LOG.get());
                output.accept(DreamItems.DREAMY_WOOD.get());
                output.accept(DreamItems.STRIPPED_DREAMY_LOG.get());
                output.accept(DreamItems.STRIPPED_DREAMY_WOOD.get());
                output.accept(DreamItems.DREAMY_PLANKS.get());
                output.accept(DreamItems.DREAMY_STAIRS.get());
                output.accept(DreamItems.DREAMY_SLAB.get());
                output.accept(DreamItems.DREAMY_FENCE.get());
                output.accept(DreamItems.DREAMY_FENCE_GATE.get());
                output.accept(DreamItems.DREAMY_BUTTON.get());
                output.accept(DreamItems.DREAMY_PRESSURE_PLATE.get());
                output.accept(DreamItems.DREAMY_TRAPDOOR.get());
                output.accept(DreamItems.DREAMY_DOOR.get());
                output.accept(DreamItems.DREAMY_SIGN.get());
                output.accept(DreamItems.DREAMY_HANGING_SIGN.get());
                output.accept(DreamItems.DREAMY_BOAT.get());
                output.accept(DreamItems.DREAMY_CHEST_BOAT.get());

                output.accept(DreamItems.ASPEN_LEAVES.get());
                output.accept(DreamItems.ASPEN_SAPLING.get());
                output.accept(DreamItems.ASPEN_LOG.get());
                output.accept(DreamItems.ASPEN_WOOD.get());
                output.accept(DreamItems.STRIPPED_ASPEN_LOG.get());
                output.accept(DreamItems.STRIPPED_ASPEN_WOOD.get());
                output.accept(DreamItems.ASPEN_PLANKS.get());
                output.accept(DreamItems.ASPEN_STAIRS.get());
                output.accept(DreamItems.ASPEN_SLAB.get());
                output.accept(DreamItems.ASPEN_FENCE.get());
                output.accept(DreamItems.ASPEN_FENCE_GATE.get());
                output.accept(DreamItems.ASPEN_BUTTON.get());
                output.accept(DreamItems.ASPEN_PRESSURE_PLATE.get());
                output.accept(DreamItems.ASPEN_TRAPDOOR.get());
                output.accept(DreamItems.ASPEN_DOOR.get());
                output.accept(DreamItems.ASPEN_SIGN.get());
                output.accept(DreamItems.ASPEN_HANGING_SIGN.get());
                output.accept(DreamItems.ASPEN_BOAT.get());
                output.accept(DreamItems.ASPEN_CHEST_BOAT.get());

                output.accept(DreamItems.EVERGREEN_LEAVES.get());
                output.accept(DreamItems.EVERGREEN_SAPLING.get());
                output.accept(DreamItems.EVERGREEN_LOG.get());
                output.accept(DreamItems.EVERGREEN_WOOD.get());
                output.accept(DreamItems.STRIPPED_EVERGREEN_LOG.get());
                output.accept(DreamItems.STRIPPED_EVERGREEN_WOOD.get());
                output.accept(DreamItems.EVERGREEN_PLANKS.get());
                output.accept(DreamItems.EVERGREEN_STAIRS.get());
                output.accept(DreamItems.EVERGREEN_SLAB.get());
                output.accept(DreamItems.EVERGREEN_FENCE.get());
                output.accept(DreamItems.EVERGREEN_FENCE_GATE.get());
                output.accept(DreamItems.EVERGREEN_BUTTON.get());
                output.accept(DreamItems.EVERGREEN_PRESSURE_PLATE.get());
                output.accept(DreamItems.EVERGREEN_TRAPDOOR.get());
                output.accept(DreamItems.EVERGREEN_DOOR.get());
                output.accept(DreamItems.EVERGREEN_SIGN.get());
                output.accept(DreamItems.EVERGREEN_HANGING_SIGN.get());
                output.accept(DreamItems.EVERGREEN_BOAT.get());
                output.accept(DreamItems.EVERGREEN_CHEST_BOAT.get());

                output.accept(DreamItems.ETHEREAL_LEAVES.get());
                output.accept(DreamItems.ETHEREAL_SAPLING.get());
                output.accept(DreamItems.ETHEREAL_LOG.get());
                output.accept(DreamItems.ETHEREAL_WOOD.get());
                output.accept(DreamItems.STRIPPED_ETHEREAL_LOG.get());
                output.accept(DreamItems.STRIPPED_ETHEREAL_WOOD.get());
                output.accept(DreamItems.ETHEREAL_PLANKS.get());
                output.accept(DreamItems.ETHEREAL_STAIRS.get());
                output.accept(DreamItems.ETHEREAL_SLAB.get());
                output.accept(DreamItems.ETHEREAL_FENCE.get());
                output.accept(DreamItems.ETHEREAL_FENCE_GATE.get());
                output.accept(DreamItems.ETHEREAL_BUTTON.get());
                output.accept(DreamItems.ETHEREAL_PRESSURE_PLATE.get());
                output.accept(DreamItems.ETHEREAL_TRAPDOOR.get());
                output.accept(DreamItems.ETHEREAL_DOOR.get());
                output.accept(DreamItems.ETHEREAL_SIGN.get());
                output.accept(DreamItems.ETHEREAL_HANGING_SIGN.get());
                output.accept(DreamItems.ETHEREAL_BOAT.get());
                output.accept(DreamItems.ETHEREAL_CHEST_BOAT.get());

                output.accept(DreamItems.PINK_COTTON_CANDY_BLOCK.get());
                output.accept(DreamItems.PINK_COTTON_CANDY_SAPLING.get());
                output.accept(DreamItems.BLUE_COTTON_CANDY_BLOCK.get());
                output.accept(DreamItems.BLUE_COTTON_CANDY_SAPLING.get());
                output.accept(DreamItems.CANDY_LOG.get());
                output.accept(DreamItems.CANDY_WOOD.get());
                output.accept(DreamItems.STRIPPED_CANDY_LOG.get());
                output.accept(DreamItems.STRIPPED_CANDY_WOOD.get());
                output.accept(DreamItems.CANDY_PLANKS.get());
                output.accept(DreamItems.CANDY_STAIRS.get());
                output.accept(DreamItems.CANDY_SLAB.get());
                output.accept(DreamItems.CANDY_FENCE.get());
                output.accept(DreamItems.CANDY_FENCE_GATE.get());
                output.accept(DreamItems.CANDY_BUTTON.get());
                output.accept(DreamItems.CANDY_PRESSURE_PLATE.get());
                output.accept(DreamItems.CANDY_TRAPDOOR.get());
                output.accept(DreamItems.CANDY_DOOR.get());
                output.accept(DreamItems.CANDY_SIGN.get());
                output.accept(DreamItems.CANDY_HANGING_SIGN.get());
                output.accept(DreamItems.CANDY_BOAT.get());
                output.accept(DreamItems.CANDY_CHEST_BOAT.get());

                output.accept(DreamItems.WISTERIA_LEAVES.get());
                output.accept(DreamItems.WISTERIA_BLOSSOMS.get());
                output.accept(DreamItems.WISTERIA_SAPLING.get());
                output.accept(DreamItems.WISTERIA_LOG.get());
                output.accept(DreamItems.WISTERIA_WOOD.get());
                output.accept(DreamItems.STRIPPED_WISTERIA_LOG.get());
                output.accept(DreamItems.STRIPPED_WISTERIA_WOOD.get());
                output.accept(DreamItems.WISTERIA_PLANKS.get());
                output.accept(DreamItems.WISTERIA_STAIRS.get());
                output.accept(DreamItems.WISTERIA_SLAB.get());
                output.accept(DreamItems.WISTERIA_FENCE.get());
                output.accept(DreamItems.WISTERIA_FENCE_GATE.get());
                output.accept(DreamItems.WISTERIA_BUTTON.get());
                output.accept(DreamItems.WISTERIA_PRESSURE_PLATE.get());
                output.accept(DreamItems.WISTERIA_TRAPDOOR.get());
                output.accept(DreamItems.WISTERIA_DOOR.get());
                output.accept(DreamItems.WISTERIA_SIGN.get());
                output.accept(DreamItems.WISTERIA_HANGING_SIGN.get());
                output.accept(DreamItems.WISTERIA_BOAT.get());
                output.accept(DreamItems.WISTERIA_CHEST_BOAT.get());

                output.accept(DreamItems.MYSTICAL_LEAVES.get());
                output.accept(DreamItems.MYSTICAL_SAPLING.get());
                output.accept(DreamItems.MYSTICAL_LOG.get());
                output.accept(DreamItems.MYSTICAL_WOOD.get());
                output.accept(DreamItems.STRIPPED_MYSTICAL_LOG.get());
                output.accept(DreamItems.STRIPPED_MYSTICAL_WOOD.get());
                output.accept(DreamItems.MYSTICAL_PLANKS.get());
                output.accept(DreamItems.MYSTICAL_STAIRS.get());
                output.accept(DreamItems.MYSTICAL_SLAB.get());
                output.accept(DreamItems.MYSTICAL_FENCE.get());
                output.accept(DreamItems.MYSTICAL_FENCE_GATE.get());
                output.accept(DreamItems.MYSTICAL_BUTTON.get());
                output.accept(DreamItems.MYSTICAL_PRESSURE_PLATE.get());
                output.accept(DreamItems.MYSTICAL_TRAPDOOR.get());
                output.accept(DreamItems.MYSTICAL_DOOR.get());
                output.accept(DreamItems.MYSTICAL_SIGN.get());
                output.accept(DreamItems.MYSTICAL_HANGING_SIGN.get());
                output.accept(DreamItems.MYSTICAL_BOAT.get());
                output.accept(DreamItems.MYSTICAL_CHEST_BOAT.get());

                output.accept(DreamItems.MUSHROOM_STEM.get());
                output.accept(DreamItems.MUSHROOM_HYPHAE.get());
                output.accept(DreamItems.STRIPPED_MUSHROOM_STEM.get());
                output.accept(DreamItems.STRIPPED_MUSHROOM_HYPHAE.get());
                output.accept(DreamItems.MUSHROOM_PLANKS.get());
                output.accept(DreamItems.MUSHROOM_STAIRS.get());
                output.accept(DreamItems.MUSHROOM_SLAB.get());
                output.accept(DreamItems.MUSHROOM_FENCE.get());
                output.accept(DreamItems.MUSHROOM_FENCE_GATE.get());
                output.accept(DreamItems.MUSHROOM_BUTTON.get());
                output.accept(DreamItems.MUSHROOM_PRESSURE_PLATE.get());
                output.accept(DreamItems.MUSHROOM_TRAPDOOR.get());
                output.accept(DreamItems.MUSHROOM_DOOR.get());
                output.accept(DreamItems.MUSHROOM_SIGN.get());
                output.accept(DreamItems.MUSHROOM_HANGING_SIGN.get());
                output.accept(DreamItems.MUSHROOM_BOAT.get());
                output.accept(DreamItems.MUSHROOM_CHEST_BOAT.get());

                output.accept(DreamItems.PINK_FLUFF.get());
                output.accept(DreamItems.RED_FLUFF.get());
                output.accept(DreamItems.ORANGE_FLUFF.get());
                output.accept(DreamItems.YELLOW_FLUFF.get());
                output.accept(DreamItems.LIME_FLUFF .get());
                output.accept(DreamItems.GREEN_FLUFF.get());
                output.accept(DreamItems.CYAN_FLUFF.get());
                output.accept(DreamItems.LIGHT_BLUE_FLUFF.get());
                output.accept(DreamItems.BLUE_FLUFF.get());
                output.accept(DreamItems.PURPLE_FLUFF.get());
                output.accept(DreamItems.MAGENTA_FLUFF.get());
                output.accept(DreamItems.BROWN_FLUFF.get());
                output.accept(DreamItems.BLACK_FLUFF.get());
                output.accept(DreamItems.GRAY_FLUFF.get());
                output.accept(DreamItems.LIGHT_GRAY_FLUFF.get());
                output.accept(DreamItems.WHITE_FLUFF.get());

                output.accept(DreamItems.DREAMY_MUSHROOM_SOUP.get());

                output.accept(DreamItems.MARSHMALLOW.get());
                output.accept(DreamItems.TOASTED_MARSHMALLOW.get());
                output.accept(DreamItems.BURNT_MARSHMALLOW.get());
                output.accept(DreamItems.MARSHMALLOW_ON_A_STICK.get());
                output.accept(DreamItems.SMORE.get());

                output.accept(DreamItems.FAWN_SPAWN_EGG.get());
                output.accept(DreamItems.FOREST_FOX_SPAWN_EGG.get());
                output.accept(DreamItems.GNOME_SPAWN_EGG.get());
                output.accept(DreamItems.COTTON_CANDY_SHEEP_SPAWN_EGG.get());
                output.accept(DreamItems.CAT_VILLAGER_SPAWN_EGG.get());
            }).build()
    );

}