package com.dreamlands.core.init;

import com.dreamlands.Dreamlands;
import com.dreamlands.common.item.DreamBoatItem;
import com.dreamlands.common.item.DreamSpawnEggItem;
import com.dreamlands.common.item.MarshmallowOnStickItem;
import com.dreamlands.core.other.DreamBoatTypes;
import com.dreamlands.core.registry.Registration;
import com.dreamlands.core.registry.RegistryEntry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.*;

public class DreamItems {
    public static final Registration<Item> ITEMS = Registration.create(Registries.ITEM, Dreamlands.modId);

    /// shared nature stuff
    public static final RegistryEntry<Item> DREAMY_GRASS_BLOCK = ITEMS.register("dreamy_grass_block", () -> blockItem(DreamBlocks.DREAMY_GRASS_BLOCK.get()));
    public static final RegistryEntry<Item> DREAMY_DIRT = ITEMS.register("dreamy_dirt", () -> blockItem(DreamBlocks.DREAMY_DIRT.get()));
    public static final RegistryEntry<Item> DREAMY_DIRT_PATH = ITEMS.register("dreamy_dirt_path", () -> blockItem(DreamBlocks.DREAMY_DIRT_PATH.get()));
    public static final RegistryEntry<Item> DREAMY_GRASS = ITEMS.register("dreamy_grass", () -> blockItem(DreamBlocks.DREAMY_GRASS.get()));
    public static final RegistryEntry<Item> TALL_DREAMY_GRASS = ITEMS.register("tall_dreamy_grass", () -> blockItem(DreamBlocks.TALL_DREAMY_GRASS.get()));
    public static final RegistryEntry<Item> DREAMY_MUSHROOM_BLOCK = ITEMS.register("dreamy_mushroom_block", () -> blockItem(DreamBlocks.DREAMY_MUSHROOM_BLOCK.get()));
    public static final RegistryEntry<Item> DREAMY_MUSHROOM = ITEMS.register("dreamy_mushroom", () -> blockItem(DreamBlocks.DREAMY_MUSHROOM.get()));

    public static final RegistryEntry<Item> FOREST_SHRUB_LEAVES = ITEMS.register("forest_shrub_leaves", () -> blockItem(DreamBlocks.FOREST_SHRUB_LEAVES.get()));
    public static final RegistryEntry<Item> FOREST_SHRUB = ITEMS.register("forest_shrub", () -> blockItem(DreamBlocks.FOREST_SHRUB.get()));
    public static final RegistryEntry<Item> FOREST_MOSS_BLOCK = ITEMS.register("forest_moss_block", () -> blockItem(DreamBlocks.FOREST_MOSS_BLOCK.get()));
    public static final RegistryEntry<Item> FOREST_MOSS_CARPET = ITEMS.register("forest_moss_carpet", () -> blockItem(DreamBlocks.FOREST_MOSS_CARPET.get()));
    public static final RegistryEntry<Item> FOREST_MUSHROOM_BLOCK = ITEMS.register("forest_mushroom_block", () -> blockItem(DreamBlocks.FOREST_MUSHROOM_BLOCK.get()));
    public static final RegistryEntry<Item> FOREST_MUSHROOM = ITEMS.register("forest_mushroom", () -> blockItem(DreamBlocks.FOREST_MUSHROOM.get()));

    public static final RegistryEntry<Item> GROUND_IVY = ITEMS.register("ground_ivy", () -> blockItem(DreamBlocks.GROUND_IVY.get()));
    public static final RegistryEntry<Item> CLOVERS = ITEMS.register("clovers", () -> blockItem(DreamBlocks.CLOVERS.get()));
    public static final RegistryEntry<Item> WHITE_CLOVERS = ITEMS.register("white_clovers", () -> blockItem(DreamBlocks.WHITE_CLOVERS.get()));
    public static final RegistryEntry<Item> PINK_CLOVERS = ITEMS.register("pink_clovers", () -> blockItem(DreamBlocks.PINK_CLOVERS.get()));
    public static final RegistryEntry<Item> PERIWINKLE = ITEMS.register("periwinkle", () -> blockItem(DreamBlocks.PERIWINKLE.get()));
    public static final RegistryEntry<Item> VIOLETS = ITEMS.register("violets", () -> blockItem(DreamBlocks.VIOLETS.get()));

    public static final RegistryEntry<Item> PETUNIA = ITEMS.register("petunia", () -> blockItem(DreamBlocks.PETUNIA.get()));
    public static final RegistryEntry<Item> PINK_FOXGLOVE = ITEMS.register("pink_foxglove", () -> blockItem(DreamBlocks.PINK_FOXGLOVE.get()));
    public static final RegistryEntry<Item> PINK_HYACINTH = ITEMS.register("pink_hyacinth", () -> blockItem(DreamBlocks.PINK_HYACINTH.get()));
    public static final RegistryEntry<Item> MAGENTA_HYACINTH = ITEMS.register("magenta_hyacinth", () -> blockItem(DreamBlocks.MAGENTA_HYACINTH.get()));
    public static final RegistryEntry<Item> PURPLE_HYACINTH = ITEMS.register("purple_hyacinth", () -> blockItem(DreamBlocks.PURPLE_HYACINTH.get()));
    public static final RegistryEntry<Item> PURPLE_LUPINE = ITEMS.register("purple_lupine", () -> blockItem(DreamBlocks.PURPLE_LUPINE.get()));

    /// dreamstone
    public static final RegistryEntry<Item> DREAMSTONE = ITEMS.register("dreamstone", () -> blockItem(DreamBlocks.DREAMSTONE.get()));
    public static final RegistryEntry<Item> DREAMSTONE_STAIRS = ITEMS.register("dreamstone_stairs", () -> blockItem(DreamBlocks.DREAMSTONE_STAIRS.get()));
    public static final RegistryEntry<Item> DREAMSTONE_SLAB = ITEMS.register("dreamstone_slab", () -> blockItem(DreamBlocks.DREAMSTONE_SLAB.get()));
    public static final RegistryEntry<Item> DREAMSTONE_PRESSURE_PLATE = ITEMS.register("dreamstone_pressure_plate", () -> blockItem(DreamBlocks.DREAMSTONE_PRESSURE_PLATE.get()));
    public static final RegistryEntry<Item> DREAMSTONE_BUTTON = ITEMS.register("dreamstone_button", () -> blockItem(DreamBlocks.DREAMSTONE_BUTTON.get()));
    public static final RegistryEntry<Item> DREAMSTONE_WALL = ITEMS.register("dreamstone_wall", () -> blockItem(DreamBlocks.DREAMSTONE_WALL.get()));
    public static final RegistryEntry<Item> COBBLED_DREAMSTONE = ITEMS.register("cobbled_dreamstone", () -> blockItem(DreamBlocks.COBBLED_DREAMSTONE.get()));
    public static final RegistryEntry<Item> COBBLED_DREAMSTONE_STAIRS = ITEMS.register("cobbled_dreamstone_stairs", () -> blockItem(DreamBlocks.COBBLED_DREAMSTONE_STAIRS.get()));
    public static final RegistryEntry<Item> COBBLED_DREAMSTONE_SLAB = ITEMS.register("cobbled_dreamstone_slab", () -> blockItem(DreamBlocks.COBBLED_DREAMSTONE_SLAB.get()));
    public static final RegistryEntry<Item> COBBLED_DREAMSTONE_WALL = ITEMS.register("cobbled_dreamstone_wall", () -> blockItem(DreamBlocks.COBBLED_DREAMSTONE_WALL.get()));
    public static final RegistryEntry<Item> MOSSY_COBBLED_DREAMSTONE = ITEMS.register("mossy_cobbled_dreamstone", () -> blockItem(DreamBlocks.MOSSY_COBBLED_DREAMSTONE.get()));
    public static final RegistryEntry<Item> MOSSY_COBBLED_DREAMSTONE_STAIRS = ITEMS.register("mossy_cobbled_dreamstone_stairs", () -> blockItem(DreamBlocks.MOSSY_COBBLED_DREAMSTONE_STAIRS.get()));
    public static final RegistryEntry<Item> MOSSY_COBBLED_DREAMSTONE_SLAB = ITEMS.register("mossy_cobbled_dreamstone_slab", () -> blockItem(DreamBlocks.MOSSY_COBBLED_DREAMSTONE_SLAB.get()));
    public static final RegistryEntry<Item> MOSSY_COBBLED_DREAMSTONE_WALL = ITEMS.register("mossy_cobbled_dreamstone_wall", () -> blockItem(DreamBlocks.MOSSY_COBBLED_DREAMSTONE_WALL.get()));
    public static final RegistryEntry<Item> DREAMSTONE_BRICKS = ITEMS.register("dreamstone_bricks", () -> blockItem(DreamBlocks.DREAMSTONE_BRICKS.get()));
    public static final RegistryEntry<Item> DREAMSTONE_BRICK_STAIRS = ITEMS.register("dreamstone_brick_stairs", () -> blockItem(DreamBlocks.DREAMSTONE_BRICK_STAIRS.get()));
    public static final RegistryEntry<Item> DREAMSTONE_BRICK_SLAB = ITEMS.register("dreamstone_brick_slab", () -> blockItem(DreamBlocks.DREAMSTONE_BRICK_SLAB.get()));
    public static final RegistryEntry<Item> DREAMSTONE_BRICK_WALL = ITEMS.register("dreamstone_brick_wall", () -> blockItem(DreamBlocks.DREAMSTONE_BRICK_WALL.get()));
    public static final RegistryEntry<Item> CRACKED_DREAMSTONE_BRICKS = ITEMS.register("cracked_dreamstone_bricks", () -> blockItem(DreamBlocks.CRACKED_DREAMSTONE_BRICKS.get()));
    public static final RegistryEntry<Item> CHISELED_DREAMSTONE_BRICKS = ITEMS.register("chiseled_dreamstone_bricks", () -> blockItem(DreamBlocks.CHISELED_DREAMSTONE_BRICKS.get()));
    public static final RegistryEntry<Item> MOSSY_DREAMSTONE_BRICKS = ITEMS.register("mossy_dreamstone_bricks", () -> blockItem(DreamBlocks.MOSSY_DREAMSTONE_BRICKS.get()));
    public static final RegistryEntry<Item> MOSSY_DREAMSTONE_BRICK_STAIRS = ITEMS.register("mossy_dreamstone_stairs", () -> blockItem(DreamBlocks.MOSSY_DREAMSTONE_BRICK_STAIRS.get()));
    public static final RegistryEntry<Item> MOSSY_DREAMSTONE_BRICK_SLAB = ITEMS.register("mossy_dreamstone_brick_slab", () -> blockItem(DreamBlocks.MOSSY_DREAMSTONE_BRICK_SLAB.get()));
    public static final RegistryEntry<Item> MOSSY_DREAMSTONE_BRICK_WALL = ITEMS.register("mossy_dreamstone_brick_wall", () -> blockItem(DreamBlocks.MOSSY_DREAMSTONE_BRICK_WALL.get()));

    /// dreamy wood
    public static final RegistryEntry<Item> DREAMY_LEAVES = ITEMS.register("dreamy_leaves", () -> blockItem(DreamBlocks.DREAMY_LEAVES.get()));
    public static final RegistryEntry<Item> DREAMY_SAPLING = ITEMS.register("dreamy_sapling", () -> blockItem(DreamBlocks.DREAMY_SAPLING.get()));
    public static final RegistryEntry<Item> DREAMY_LOG = ITEMS.register("dreamy_log", () -> blockItem(DreamBlocks.DREAMY_LOG.get()));
    public static final RegistryEntry<Item> STRIPPED_DREAMY_LOG = ITEMS.register("stripped_dreamy_log", () -> blockItem(DreamBlocks.STRIPPED_DREAMY_LOG.get()));
    public static final RegistryEntry<Item> DREAMY_WOOD = ITEMS.register("dreamy_wood", () -> blockItem(DreamBlocks.DREAMY_WOOD.get()));
    public static final RegistryEntry<Item> STRIPPED_DREAMY_WOOD = ITEMS.register("stripped_dreamy_wood", () -> blockItem(DreamBlocks.STRIPPED_DREAMY_WOOD.get()));
    public static final RegistryEntry<Item> DREAMY_PLANKS = ITEMS.register("dreamy_planks", () -> blockItem(DreamBlocks.DREAMY_PLANKS.get()));
    public static final RegistryEntry<Item> DREAMY_STAIRS = ITEMS.register("dreamy_stairs", () -> blockItem(DreamBlocks.DREAMY_STAIRS.get()));
    public static final RegistryEntry<Item> DREAMY_SLAB = ITEMS.register("dreamy_slab", () -> blockItem(DreamBlocks.DREAMY_SLAB.get()));
    public static final RegistryEntry<Item> DREAMY_FENCE = ITEMS.register("dreamy_fence", () -> blockItem(DreamBlocks.DREAMY_FENCE.get()));
    public static final RegistryEntry<Item> DREAMY_FENCE_GATE = ITEMS.register("dreamy_fence_gate", () -> blockItem(DreamBlocks.DREAMY_FENCE_GATE.get()));
    public static final RegistryEntry<Item> DREAMY_BUTTON = ITEMS.register("dreamy_button", () -> blockItem(DreamBlocks.DREAMY_BUTTON.get()));
    public static final RegistryEntry<Item> DREAMY_PRESSURE_PLATE = ITEMS.register("dreamy_pressure_plate", () -> blockItem(DreamBlocks.DREAMY_PRESSURE_PLATE.get()));
    public static final RegistryEntry<Item> DREAMY_TRAPDOOR = ITEMS.register("dreamy_trapdoor", () -> blockItem(DreamBlocks.DREAMY_TRAPDOOR.get()));
    public static final RegistryEntry<Item> DREAMY_DOOR = ITEMS.register("dreamy_door", () -> blockItem(DreamBlocks.DREAMY_DOOR.get()));
    public static final RegistryEntry<Item> DREAMY_SIGN = ITEMS.register("dreamy_sign", () -> signItem(DreamBlocks.DREAMY_SIGN.get(), DreamBlocks.DREAMY_WALL_SIGN.get()));
    public static final RegistryEntry<Item> DREAMY_HANGING_SIGN = ITEMS.register("dreamy_hanging_sign", () -> hangingSignItem(DreamBlocks.DREAMY_HANGING_SIGN.get(), DreamBlocks.DREAMY_WALL_HANGING_SIGN.get()));
    public static final RegistryEntry<Item> DREAMY_BOAT = ITEMS.register("dreamy_boat", () -> boatItem(DreamBoatTypes.DREAMY));
    public static final RegistryEntry<Item> DREAMY_CHEST_BOAT = ITEMS.register("dreamy_chest_boat", () -> chestBoatItem(DreamBoatTypes.DREAMY));

    /// aspen forest
    public static final RegistryEntry<Item> ASPEN_LEAVES = ITEMS.register("aspen_leaves", () -> blockItem(DreamBlocks.ASPEN_LEAVES.get()));
    public static final RegistryEntry<Item> ASPEN_SAPLING = ITEMS.register("aspen_sapling", () -> blockItem(DreamBlocks.ASPEN_SAPLING.get()));
    public static final RegistryEntry<Item> ASPEN_LOG = ITEMS.register("aspen_log", () -> blockItem(DreamBlocks.ASPEN_LOG.get()));
    public static final RegistryEntry<Item> STRIPPED_ASPEN_LOG = ITEMS.register("stripped_aspen_log", () -> blockItem(DreamBlocks.STRIPPED_ASPEN_LOG.get()));
    public static final RegistryEntry<Item> ASPEN_WOOD = ITEMS.register("aspen_wood", () -> blockItem(DreamBlocks.ASPEN_WOOD.get()));
    public static final RegistryEntry<Item> STRIPPED_ASPEN_WOOD = ITEMS.register("stripped_aspen_wood", () -> blockItem(DreamBlocks.STRIPPED_ASPEN_WOOD.get()));
    public static final RegistryEntry<Item> ASPEN_PLANKS = ITEMS.register("aspen_planks", () -> blockItem(DreamBlocks.ASPEN_PLANKS.get()));
    public static final RegistryEntry<Item> ASPEN_STAIRS = ITEMS.register("aspen_stairs", () -> blockItem(DreamBlocks.ASPEN_STAIRS.get()));
    public static final RegistryEntry<Item> ASPEN_SLAB = ITEMS.register("aspen_slab", () -> blockItem(DreamBlocks.ASPEN_SLAB.get()));
    public static final RegistryEntry<Item> ASPEN_FENCE = ITEMS.register("aspen_fence", () -> blockItem(DreamBlocks.ASPEN_FENCE.get()));
    public static final RegistryEntry<Item> ASPEN_FENCE_GATE = ITEMS.register("aspen_fence_gate", () -> blockItem(DreamBlocks.ASPEN_FENCE_GATE.get()));
    public static final RegistryEntry<Item> ASPEN_BUTTON = ITEMS.register("aspen_button", () -> blockItem(DreamBlocks.ASPEN_BUTTON.get()));
    public static final RegistryEntry<Item> ASPEN_PRESSURE_PLATE = ITEMS.register("aspen_pressure_plate", () -> blockItem(DreamBlocks.ASPEN_PRESSURE_PLATE.get()));
    public static final RegistryEntry<Item> ASPEN_TRAPDOOR = ITEMS.register("aspen_trapdoor", () -> blockItem(DreamBlocks.ASPEN_TRAPDOOR.get()));
    public static final RegistryEntry<Item> ASPEN_DOOR = ITEMS.register("aspen_door", () -> blockItem(DreamBlocks.ASPEN_DOOR.get()));
    public static final RegistryEntry<Item> ASPEN_SIGN = ITEMS.register("aspen_sign", () -> signItem(DreamBlocks.ASPEN_SIGN.get(), DreamBlocks.ASPEN_WALL_SIGN.get()));
    public static final RegistryEntry<Item> ASPEN_HANGING_SIGN = ITEMS.register("aspen_hanging_sign", () -> hangingSignItem(DreamBlocks.ASPEN_HANGING_SIGN.get(), DreamBlocks.ASPEN_WALL_HANGING_SIGN.get()));
    public static final RegistryEntry<Item> ASPEN_BOAT = ITEMS.register("aspen_boat", () -> boatItem(DreamBoatTypes.ASPEN));
    public static final RegistryEntry<Item> ASPEN_CHEST_BOAT = ITEMS.register("aspen_chest_boat", () -> chestBoatItem(DreamBoatTypes.ASPEN));

    /// evergreen forest
    public static final RegistryEntry<Item> EVERGREEN_LEAVES = ITEMS.register("evergreen_leaves", () -> blockItem(DreamBlocks.EVERGREEN_LEAVES.get()));
    public static final RegistryEntry<Item> EVERGREEN_SAPLING = ITEMS.register("evergreen_sapling", () -> blockItem(DreamBlocks.EVERGREEN_SAPLING.get()));
    public static final RegistryEntry<Item> EVERGREEN_LOG = ITEMS.register("evergreen_log", () -> blockItem(DreamBlocks.EVERGREEN_LOG.get()));
    public static final RegistryEntry<Item> STRIPPED_EVERGREEN_LOG = ITEMS.register("stripped_evergreen_log", () -> blockItem(DreamBlocks.STRIPPED_EVERGREEN_LOG.get()));
    public static final RegistryEntry<Item> EVERGREEN_WOOD = ITEMS.register("evergreen_wood", () -> blockItem(DreamBlocks.EVERGREEN_WOOD.get()));
    public static final RegistryEntry<Item> STRIPPED_EVERGREEN_WOOD = ITEMS.register("stripped_evergreen_wood", () -> blockItem(DreamBlocks.STRIPPED_EVERGREEN_WOOD.get()));
    public static final RegistryEntry<Item> EVERGREEN_PLANKS = ITEMS.register("evergreen_planks", () -> blockItem(DreamBlocks.EVERGREEN_PLANKS.get()));
    public static final RegistryEntry<Item> EVERGREEN_STAIRS = ITEMS.register("evergreen_stairs", () -> blockItem(DreamBlocks.EVERGREEN_STAIRS.get()));
    public static final RegistryEntry<Item> EVERGREEN_SLAB = ITEMS.register("evergreen_slab", () -> blockItem(DreamBlocks.EVERGREEN_SLAB.get()));
    public static final RegistryEntry<Item> EVERGREEN_FENCE = ITEMS.register("evergreen_fence", () -> blockItem(DreamBlocks.EVERGREEN_FENCE.get()));
    public static final RegistryEntry<Item> EVERGREEN_FENCE_GATE = ITEMS.register("evergreen_fence_gate", () -> blockItem(DreamBlocks.EVERGREEN_FENCE_GATE.get()));
    public static final RegistryEntry<Item> EVERGREEN_BUTTON = ITEMS.register("evergreen_button", () -> blockItem(DreamBlocks.EVERGREEN_BUTTON.get()));
    public static final RegistryEntry<Item> EVERGREEN_PRESSURE_PLATE = ITEMS.register("evergreen_pressure_plate", () -> blockItem(DreamBlocks.EVERGREEN_PRESSURE_PLATE.get()));
    public static final RegistryEntry<Item> EVERGREEN_TRAPDOOR = ITEMS.register("evergreen_trapdoor", () -> blockItem(DreamBlocks.EVERGREEN_TRAPDOOR.get()));
    public static final RegistryEntry<Item> EVERGREEN_DOOR = ITEMS.register("evergreen_door", () -> blockItem(DreamBlocks.EVERGREEN_DOOR.get()));
    public static final RegistryEntry<Item> EVERGREEN_SIGN = ITEMS.register("evergreen_sign", () -> signItem(DreamBlocks.EVERGREEN_SIGN.get(), DreamBlocks.EVERGREEN_WALL_SIGN.get()));
    public static final RegistryEntry<Item> EVERGREEN_HANGING_SIGN = ITEMS.register("evergreen_hanging_sign", () -> hangingSignItem(DreamBlocks.EVERGREEN_HANGING_SIGN.get(), DreamBlocks.EVERGREEN_WALL_HANGING_SIGN.get()));
    public static final RegistryEntry<Item> EVERGREEN_BOAT = ITEMS.register("evergreen_boat", () -> boatItem(DreamBoatTypes.EVERGREEN));
    public static final RegistryEntry<Item> EVERGREEN_CHEST_BOAT = ITEMS.register("evergreen_chest_boat", () -> chestBoatItem(DreamBoatTypes.EVERGREEN));

    public static final RegistryEntry<Item> TOADSTOOL_BLOCK = ITEMS.register("toadstool_block", () -> blockItem(DreamBlocks.TOADSTOOL_BLOCK.get()));
    public static final RegistryEntry<Item> TOADSTOOL = ITEMS.register("toadstool", () -> blockItem(DreamBlocks.TOADSTOOL.get()));

    /// ethereal forest
    public static final RegistryEntry<Item> ETHEREAL_LEAVES = ITEMS.register("ethereal_leaves", () -> blockItem(DreamBlocks.ETHEREAL_LEAVES.get()));
    public static final RegistryEntry<Item> ETHEREAL_SAPLING = ITEMS.register("ethereal_sapling", () -> blockItem(DreamBlocks.ETHEREAL_SAPLING.get()));
    public static final RegistryEntry<Item> ETHEREAL_LOG = ITEMS.register("ethereal_log", () -> blockItem(DreamBlocks.ETHEREAL_LOG.get()));
    public static final RegistryEntry<Item> STRIPPED_ETHEREAL_LOG = ITEMS.register("stripped_ethereal_log", () -> blockItem(DreamBlocks.STRIPPED_ETHEREAL_LOG.get()));
    public static final RegistryEntry<Item> ETHEREAL_WOOD = ITEMS.register("ethereal_wood", () -> blockItem(DreamBlocks.ETHEREAL_WOOD.get()));
    public static final RegistryEntry<Item> STRIPPED_ETHEREAL_WOOD = ITEMS.register("stripped_ethereal_wood", () -> blockItem(DreamBlocks.STRIPPED_ETHEREAL_WOOD.get()));
    public static final RegistryEntry<Item> ETHEREAL_PLANKS = ITEMS.register("ethereal_planks", () -> blockItem(DreamBlocks.ETHEREAL_PLANKS.get()));
    public static final RegistryEntry<Item> ETHEREAL_STAIRS = ITEMS.register("ethereal_stairs", () -> blockItem(DreamBlocks.ETHEREAL_STAIRS.get()));
    public static final RegistryEntry<Item> ETHEREAL_SLAB = ITEMS.register("ethereal_slab", () -> blockItem(DreamBlocks.ETHEREAL_SLAB.get()));
    public static final RegistryEntry<Item> ETHEREAL_FENCE = ITEMS.register("ethereal_fence", () -> blockItem(DreamBlocks.ETHEREAL_FENCE.get()));
    public static final RegistryEntry<Item> ETHEREAL_FENCE_GATE = ITEMS.register("ethereal_fence_gate", () -> blockItem(DreamBlocks.ETHEREAL_FENCE_GATE.get()));
    public static final RegistryEntry<Item> ETHEREAL_BUTTON = ITEMS.register("ethereal_button", () -> blockItem(DreamBlocks.ETHEREAL_BUTTON.get()));
    public static final RegistryEntry<Item> ETHEREAL_PRESSURE_PLATE = ITEMS.register("ethereal_pressure_plate", () -> blockItem(DreamBlocks.ETHEREAL_PRESSURE_PLATE.get()));
    public static final RegistryEntry<Item> ETHEREAL_TRAPDOOR = ITEMS.register("ethereal_trapdoor", () -> blockItem(DreamBlocks.ETHEREAL_TRAPDOOR.get()));
    public static final RegistryEntry<Item> ETHEREAL_DOOR = ITEMS.register("ethereal_door", () -> blockItem(DreamBlocks.ETHEREAL_DOOR.get()));
    public static final RegistryEntry<Item> ETHEREAL_SIGN = ITEMS.register("ethereal_sign", () -> signItem(DreamBlocks.ETHEREAL_SIGN.get(), DreamBlocks.ETHEREAL_WALL_SIGN.get()));
    public static final RegistryEntry<Item> ETHEREAL_HANGING_SIGN = ITEMS.register("ethereal_hanging_sign", () -> hangingSignItem(DreamBlocks.ETHEREAL_HANGING_SIGN.get(), DreamBlocks.ETHEREAL_WALL_HANGING_SIGN.get()));
    public static final RegistryEntry<Item> ETHEREAL_BOAT = ITEMS.register("ethereal_boat", () -> boatItem(DreamBoatTypes.ETHEREAL));
    public static final RegistryEntry<Item> ETHEREAL_CHEST_BOAT = ITEMS.register("ethereal_chest_boat", () -> chestBoatItem(DreamBoatTypes.ETHEREAL));

    public static final RegistryEntry<Item> LILAC_BUSH_LEAVES = ITEMS.register("lilac_bush_leaves", () -> blockItem(DreamBlocks.LILAC_BUSH_LEAVES.get()));
    public static final RegistryEntry<Item> LILAC_BUSH = ITEMS.register("lilac_bush", () -> blockItem(DreamBlocks.LILAC_BUSH.get()));

    /// cotton candy forest
    public static final RegistryEntry<Item> PINK_COTTON_CANDY_BLOCK = ITEMS.register("pink_cotton_candy_block", () -> blockItem(DreamBlocks.PINK_COTTON_CANDY_BLOCK.get()));
    public static final RegistryEntry<Item> PINK_COTTON_CANDY_SAPLING = ITEMS.register("pink_cotton_candy_sapling", () -> blockItem(DreamBlocks.PINK_COTTON_CANDY_SAPLING.get()));
    public static final RegistryEntry<Item> BLUE_COTTON_CANDY_BLOCK = ITEMS.register("blue_cotton_candy_block", () -> blockItem(DreamBlocks.BLUE_COTTON_CANDY_BLOCK.get()));
    public static final RegistryEntry<Item> BLUE_COTTON_CANDY_SAPLING = ITEMS.register("blue_cotton_candy_sapling", () -> blockItem(DreamBlocks.BLUE_COTTON_CANDY_SAPLING.get()));
    public static final RegistryEntry<Item> CANDY_LOG = ITEMS.register("candy_log", () -> blockItem(DreamBlocks.CANDY_LOG.get()));
    public static final RegistryEntry<Item> STRIPPED_CANDY_LOG = ITEMS.register("stripped_candy_log", () -> blockItem(DreamBlocks.STRIPPED_CANDY_LOG.get()));
    public static final RegistryEntry<Item> CANDY_WOOD = ITEMS.register("candy_wood", () -> blockItem(DreamBlocks.CANDY_WOOD.get()));
    public static final RegistryEntry<Item> STRIPPED_CANDY_WOOD = ITEMS.register("stripped_candy_wood", () -> blockItem(DreamBlocks.STRIPPED_CANDY_WOOD.get()));
    public static final RegistryEntry<Item> CANDY_PLANKS = ITEMS.register("candy_planks", () -> blockItem(DreamBlocks.CANDY_PLANKS.get()));
    public static final RegistryEntry<Item> CANDY_STAIRS = ITEMS.register("candy_stairs", () -> blockItem(DreamBlocks.CANDY_STAIRS.get()));
    public static final RegistryEntry<Item> CANDY_SLAB = ITEMS.register("candy_slab", () -> blockItem(DreamBlocks.CANDY_SLAB.get()));
    public static final RegistryEntry<Item> CANDY_FENCE = ITEMS.register("candy_fence", () -> blockItem(DreamBlocks.CANDY_FENCE.get()));
    public static final RegistryEntry<Item> CANDY_FENCE_GATE = ITEMS.register("candy_fence_gate", () -> blockItem(DreamBlocks.CANDY_FENCE_GATE.get()));
    public static final RegistryEntry<Item> CANDY_BUTTON = ITEMS.register("candy_button", () -> blockItem(DreamBlocks.CANDY_BUTTON.get()));
    public static final RegistryEntry<Item> CANDY_PRESSURE_PLATE = ITEMS.register("candy_pressure_plate", () -> blockItem(DreamBlocks.CANDY_PRESSURE_PLATE.get()));
    public static final RegistryEntry<Item> CANDY_TRAPDOOR = ITEMS.register("candy_trapdoor", () -> blockItem(DreamBlocks.CANDY_TRAPDOOR.get()));
    public static final RegistryEntry<Item> CANDY_DOOR = ITEMS.register("candy_door", () -> blockItem(DreamBlocks.CANDY_DOOR.get()));
    public static final RegistryEntry<Item> CANDY_SIGN = ITEMS.register("candy_sign", () -> signItem(DreamBlocks.CANDY_SIGN.get(), DreamBlocks.CANDY_WALL_SIGN.get()));
    public static final RegistryEntry<Item> CANDY_HANGING_SIGN = ITEMS.register("candy_hanging_sign", () -> hangingSignItem(DreamBlocks.CANDY_HANGING_SIGN.get(), DreamBlocks.CANDY_WALL_HANGING_SIGN.get()));
    public static final RegistryEntry<Item> CANDY_BOAT = ITEMS.register("candy_boat", () -> boatItem(DreamBoatTypes.CANDY));
    public static final RegistryEntry<Item> CANDY_CHEST_BOAT = ITEMS.register("candy_chest_boat", () -> chestBoatItem(DreamBoatTypes.CANDY));

    /// wisteria grove
    public static final RegistryEntry<Item> WISTERIA_LEAVES = ITEMS.register("wisteria_leaves", () -> blockItem(DreamBlocks.WISTERIA_LEAVES.get()));
    public static final RegistryEntry<Item> WISTERIA_BLOSSOMS = ITEMS.register("wisteria_blossoms", () -> blockItem(DreamBlocks.WISTERIA_BLOSSOMS.get()));
    public static final RegistryEntry<Item> WISTERIA_SAPLING = ITEMS.register("wisteria_sapling", () -> blockItem(DreamBlocks.WISTERIA_SAPLING.get()));
    public static final RegistryEntry<Item> WISTERIA_LOG = ITEMS.register("wisteria_log", () -> blockItem(DreamBlocks.WISTERIA_LOG.get()));
    public static final RegistryEntry<Item> STRIPPED_WISTERIA_LOG = ITEMS.register("stripped_wisteria_log", () -> blockItem(DreamBlocks.STRIPPED_WISTERIA_LOG.get()));
    public static final RegistryEntry<Item> WISTERIA_WOOD = ITEMS.register("wisteria_wood", () -> blockItem(DreamBlocks.WISTERIA_WOOD.get()));
    public static final RegistryEntry<Item> STRIPPED_WISTERIA_WOOD = ITEMS.register("stripped_wisteria_wood", () -> blockItem(DreamBlocks.STRIPPED_WISTERIA_WOOD.get()));
    public static final RegistryEntry<Item> WISTERIA_PLANKS = ITEMS.register("wisteria_planks", () -> blockItem(DreamBlocks.WISTERIA_PLANKS.get()));
    public static final RegistryEntry<Item> WISTERIA_STAIRS = ITEMS.register("wisteria_stairs", () -> blockItem(DreamBlocks.WISTERIA_STAIRS.get()));
    public static final RegistryEntry<Item> WISTERIA_SLAB = ITEMS.register("wisteria_slab", () -> blockItem(DreamBlocks.WISTERIA_SLAB.get()));
    public static final RegistryEntry<Item> WISTERIA_FENCE = ITEMS.register("wisteria_fence", () -> blockItem(DreamBlocks.WISTERIA_FENCE.get()));
    public static final RegistryEntry<Item> WISTERIA_FENCE_GATE = ITEMS.register("wisteria_fence_gate", () -> blockItem(DreamBlocks.WISTERIA_FENCE_GATE.get()));
    public static final RegistryEntry<Item> WISTERIA_BUTTON = ITEMS.register("wisteria_button", () -> blockItem(DreamBlocks.WISTERIA_BUTTON.get()));
    public static final RegistryEntry<Item> WISTERIA_PRESSURE_PLATE = ITEMS.register("wisteria_pressure_plate", () -> blockItem(DreamBlocks.WISTERIA_PRESSURE_PLATE.get()));
    public static final RegistryEntry<Item> WISTERIA_TRAPDOOR = ITEMS.register("wisteria_trapdoor", () -> blockItem(DreamBlocks.WISTERIA_TRAPDOOR.get()));
    public static final RegistryEntry<Item> WISTERIA_DOOR = ITEMS.register("wisteria_door", () -> blockItem(DreamBlocks.WISTERIA_DOOR.get()));
    public static final RegistryEntry<Item> WISTERIA_SIGN = ITEMS.register("wisteria_sign", () -> signItem(DreamBlocks.WISTERIA_SIGN.get(), DreamBlocks.WISTERIA_WALL_SIGN.get()));
    public static final RegistryEntry<Item> WISTERIA_HANGING_SIGN = ITEMS.register("wisteria_hanging_sign", () -> hangingSignItem(DreamBlocks.WISTERIA_HANGING_SIGN.get(), DreamBlocks.WISTERIA_WALL_HANGING_SIGN.get()));
    public static final RegistryEntry<Item> WISTERIA_BOAT = ITEMS.register("wisteria_boat", () -> boatItem(DreamBoatTypes.WISTERIA));
    public static final RegistryEntry<Item> WISTERIA_CHEST_BOAT = ITEMS.register("wisteria_chest_boat", () -> chestBoatItem(DreamBoatTypes.WISTERIA));

    public static final RegistryEntry<Item> WISTERIA = ITEMS.register("wisteria", () -> new ItemNameBlockItem(DreamBlocks.WISTERIA.get(), new Item.Properties()));

    /// flower fields
    public static final RegistryEntry<Item> CATNIP_BUSH = ITEMS.register("catnip_bush", () -> blockItem(DreamBlocks.CATNIP_BUSH.get()));
    public static final RegistryEntry<Item> PINK_ZINNIA = ITEMS.register("pink_zinnia", () -> blockItem(DreamBlocks.PINK_ZINNIA.get()));
    public static final RegistryEntry<Item> MAGENTA_ZINNIA = ITEMS.register("magenta_zinnia", () -> blockItem(DreamBlocks.MAGENTA_ZINNIA.get()));
    public static final RegistryEntry<Item> RED_ZINNIA = ITEMS.register("red_zinnia", () -> blockItem(DreamBlocks.RED_ZINNIA.get()));
    public static final RegistryEntry<Item> ORANGE_ZINNIA = ITEMS.register("orange_zinnia", () -> blockItem(DreamBlocks.ORANGE_ZINNIA.get()));
    public static final RegistryEntry<Item> WHITE_ZINNIA = ITEMS.register("white_zinnia", () -> blockItem(DreamBlocks.WHITE_ZINNIA.get()));

    /// faerie forest
    public static final RegistryEntry<Item> MYSTICAL_LEAVES = ITEMS.register("mystical_leaves", () -> blockItem(DreamBlocks.MYSTICAL_LEAVES.get()));
    public static final RegistryEntry<Item> MYSTICAL_SAPLING = ITEMS.register("mystical_sapling", () -> blockItem(DreamBlocks.MYSTICAL_SAPLING.get()));
    public static final RegistryEntry<Item> MYSTICAL_LOG = ITEMS.register("mystical_log", () -> blockItem(DreamBlocks.MYSTICAL_LOG.get()));
    public static final RegistryEntry<Item> STRIPPED_MYSTICAL_LOG = ITEMS.register("stripped_mystical_log", () -> blockItem(DreamBlocks.STRIPPED_MYSTICAL_LOG.get()));
    public static final RegistryEntry<Item> MYSTICAL_WOOD = ITEMS.register("mystical_wood", () -> blockItem(DreamBlocks.MYSTICAL_WOOD.get()));
    public static final RegistryEntry<Item> STRIPPED_MYSTICAL_WOOD = ITEMS.register("stripped_mystical_wood", () -> blockItem(DreamBlocks.STRIPPED_MYSTICAL_WOOD.get()));
    public static final RegistryEntry<Item> MYSTICAL_PLANKS = ITEMS.register("mystical_planks", () -> blockItem(DreamBlocks.MYSTICAL_PLANKS.get()));
    public static final RegistryEntry<Item> MYSTICAL_STAIRS = ITEMS.register("mystical_stairs", () -> blockItem(DreamBlocks.MYSTICAL_STAIRS.get()));
    public static final RegistryEntry<Item> MYSTICAL_SLAB = ITEMS.register("mystical_slab", () -> blockItem(DreamBlocks.MYSTICAL_SLAB.get()));
    public static final RegistryEntry<Item> MYSTICAL_FENCE = ITEMS.register("mystical_fence", () -> blockItem(DreamBlocks.MYSTICAL_FENCE.get()));
    public static final RegistryEntry<Item> MYSTICAL_FENCE_GATE = ITEMS.register("mystical_fence_gate", () -> blockItem(DreamBlocks.MYSTICAL_FENCE_GATE.get()));
    public static final RegistryEntry<Item> MYSTICAL_BUTTON = ITEMS.register("mystical_button", () -> blockItem(DreamBlocks.MYSTICAL_BUTTON.get()));
    public static final RegistryEntry<Item> MYSTICAL_PRESSURE_PLATE = ITEMS.register("mystical_pressure_plate", () -> blockItem(DreamBlocks.MYSTICAL_PRESSURE_PLATE.get()));
    public static final RegistryEntry<Item> MYSTICAL_TRAPDOOR = ITEMS.register("mystical_trapdoor", () -> blockItem(DreamBlocks.MYSTICAL_TRAPDOOR.get()));
    public static final RegistryEntry<Item> MYSTICAL_DOOR = ITEMS.register("mystical_door", () -> blockItem(DreamBlocks.MYSTICAL_DOOR.get()));
    public static final RegistryEntry<Item> MYSTICAL_SIGN = ITEMS.register("mystical_sign", () -> signItem(DreamBlocks.MYSTICAL_SIGN.get(), DreamBlocks.MYSTICAL_WALL_SIGN.get()));
    public static final RegistryEntry<Item> MYSTICAL_HANGING_SIGN = ITEMS.register("mystical_hanging_sign", () -> hangingSignItem(DreamBlocks.MYSTICAL_HANGING_SIGN.get(), DreamBlocks.MYSTICAL_WALL_HANGING_SIGN.get()));
    public static final RegistryEntry<Item> MYSTICAL_BOAT = ITEMS.register("mystical_boat", () -> boatItem(DreamBoatTypes.MYSTICAL));
    public static final RegistryEntry<Item> MYSTICAL_CHEST_BOAT = ITEMS.register("mystical_chest_boat", () -> chestBoatItem(DreamBoatTypes.MYSTICAL));

    public static final RegistryEntry<Item> FAIRY_ROSE_BUSH_LEAVES = ITEMS.register("fairy_rose_bush_leaves", () -> blockItem(DreamBlocks.FAIRY_ROSE_BUSH_LEAVES.get()));
    public static final RegistryEntry<Item> FAIRY_ROSE_BUSH = ITEMS.register("fairy_rose_bush", () -> blockItem(DreamBlocks.FAIRY_ROSE_BUSH.get()));

    public static final RegistryEntry<Item> PINK_MUSHROOM_BLOCK = ITEMS.register("pink_mushroom_block", () -> blockItem(DreamBlocks.PINK_MUSHROOM_BLOCK.get()));
    public static final RegistryEntry<Item> PINK_MUSHROOM = ITEMS.register("pink_mushroom", () -> blockItem(DreamBlocks.PINK_MUSHROOM.get()));

    /// mushroom wood
    public static final RegistryEntry<Item> MUSHROOM_STEM = ITEMS.register("mushroom_stem", () -> blockItem(DreamBlocks.MUSHROOM_STEM.get()));
    public static final RegistryEntry<Item> STRIPPED_MUSHROOM_STEM = ITEMS.register("stripped_mushroom_stem", () -> blockItem(DreamBlocks.STRIPPED_MUSHROOM_STEM.get()));
    public static final RegistryEntry<Item> MUSHROOM_HYPHAE = ITEMS.register("mushroom_hyphae", () -> blockItem(DreamBlocks.MUSHROOM_HYPHAE.get()));
    public static final RegistryEntry<Item> STRIPPED_MUSHROOM_HYPHAE = ITEMS.register("stripped_mushroom_hyphae", () -> blockItem(DreamBlocks.STRIPPED_MUSHROOM_HYPHAE.get()));
    public static final RegistryEntry<Item> MUSHROOM_PLANKS = ITEMS.register("mushroom_planks", () -> blockItem(DreamBlocks.MUSHROOM_PLANKS.get()));
    public static final RegistryEntry<Item> MUSHROOM_STAIRS = ITEMS.register("mushroom_stairs", () -> blockItem(DreamBlocks.MUSHROOM_STAIRS.get()));
    public static final RegistryEntry<Item> MUSHROOM_SLAB = ITEMS.register("mushroom_slab", () -> blockItem(DreamBlocks.MUSHROOM_SLAB.get()));
    public static final RegistryEntry<Item> MUSHROOM_FENCE = ITEMS.register("mushroom_fence", () -> blockItem(DreamBlocks.MUSHROOM_FENCE.get()));
    public static final RegistryEntry<Item> MUSHROOM_FENCE_GATE = ITEMS.register("mushroom_fence_gate", () -> blockItem(DreamBlocks.MUSHROOM_FENCE_GATE.get()));
    public static final RegistryEntry<Item> MUSHROOM_BUTTON = ITEMS.register("mushroom_button", () -> blockItem(DreamBlocks.MUSHROOM_BUTTON.get()));
    public static final RegistryEntry<Item> MUSHROOM_PRESSURE_PLATE = ITEMS.register("mushroom_pressure_plate", () -> blockItem(DreamBlocks.MUSHROOM_PRESSURE_PLATE.get()));
    public static final RegistryEntry<Item> MUSHROOM_TRAPDOOR = ITEMS.register("mushroom_trapdoor", () -> blockItem(DreamBlocks.MUSHROOM_TRAPDOOR.get()));
    public static final RegistryEntry<Item> MUSHROOM_DOOR = ITEMS.register("mushroom_door", () -> blockItem(DreamBlocks.MUSHROOM_DOOR.get()));
    public static final RegistryEntry<Item> MUSHROOM_SIGN = ITEMS.register("mushroom_sign", () -> signItem(DreamBlocks.MUSHROOM_SIGN.get(), DreamBlocks.MUSHROOM_WALL_SIGN.get()));
    public static final RegistryEntry<Item> MUSHROOM_HANGING_SIGN = ITEMS.register("mushroom_hanging_sign", () -> hangingSignItem(DreamBlocks.MUSHROOM_HANGING_SIGN.get(), DreamBlocks.MUSHROOM_WALL_HANGING_SIGN.get()));
    public static final RegistryEntry<Item> MUSHROOM_BOAT = ITEMS.register("mushroom_boat", () -> boatItem(DreamBoatTypes.MUSHROOM));
    public static final RegistryEntry<Item> MUSHROOM_CHEST_BOAT = ITEMS.register("mushroom_chest_boat", () -> chestBoatItem(DreamBoatTypes.MUSHROOM));

    public static final RegistryEntry<Item> DREAMLANDS = ITEMS.register("dreamlands", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryEntry<Item> DREAMLAND = ITEMS.register("dreamland", () -> new Item(new Item.Properties().stacksTo(1)));

    /// fluff
    public static final RegistryEntry<Item> PINK_FLUFF = ITEMS.register("pink_fluff", () -> blockItem(DreamBlocks.PINK_FLUFF.get()));
    public static final RegistryEntry<Item> RED_FLUFF = ITEMS.register("red_fluff", () -> blockItem(DreamBlocks.RED_FLUFF.get()));
    public static final RegistryEntry<Item> ORANGE_FLUFF = ITEMS.register("orange_fluff", () -> blockItem(DreamBlocks.ORANGE_FLUFF.get()));
    public static final RegistryEntry<Item> YELLOW_FLUFF = ITEMS.register("yellow_fluff", () -> blockItem(DreamBlocks.YELLOW_FLUFF.get()));
    public static final RegistryEntry<Item> LIME_FLUFF = ITEMS.register("lime_fluff", () -> blockItem(DreamBlocks.LIME_FLUFF.get()));
    public static final RegistryEntry<Item> GREEN_FLUFF = ITEMS.register("green_fluff", () -> blockItem(DreamBlocks.GREEN_FLUFF.get()));
    public static final RegistryEntry<Item> CYAN_FLUFF = ITEMS.register("cyan_fluff", () -> blockItem(DreamBlocks.CYAN_FLUFF.get()));
    public static final RegistryEntry<Item> LIGHT_BLUE_FLUFF = ITEMS.register("light_blue_fluff", () -> blockItem(DreamBlocks.LIGHT_BLUE_FLUFF.get()));
    public static final RegistryEntry<Item> BLUE_FLUFF = ITEMS.register("blue_fluff", () -> blockItem(DreamBlocks.BLUE_FLUFF.get()));
    public static final RegistryEntry<Item> PURPLE_FLUFF = ITEMS.register("purple_fluff", () -> blockItem(DreamBlocks.PURPLE_FLUFF.get()));
    public static final RegistryEntry<Item> MAGENTA_FLUFF = ITEMS.register("magenta_fluff", () -> blockItem(DreamBlocks.MAGENTA_FLUFF.get()));
    public static final RegistryEntry<Item> BROWN_FLUFF = ITEMS.register("brown_fluff", () -> blockItem(DreamBlocks.BROWN_FLUFF.get()));
    public static final RegistryEntry<Item> BLACK_FLUFF = ITEMS.register("black_fluff", () -> blockItem(DreamBlocks.BLACK_FLUFF.get()));
    public static final RegistryEntry<Item> GRAY_FLUFF = ITEMS.register("gray_fluff", () -> blockItem(DreamBlocks.GRAY_FLUFF.get()));
    public static final RegistryEntry<Item> LIGHT_GRAY_FLUFF = ITEMS.register("light_gray_fluff", () -> blockItem(DreamBlocks.LIGHT_GRAY_FLUFF.get()));
    public static final RegistryEntry<Item> WHITE_FLUFF = ITEMS.register("white_fluff", () -> blockItem(DreamBlocks.WHITE_FLUFF.get()));

    public static final RegistryEntry<Item> DREAMY_MUSHROOM_SOUP = ITEMS.register("dreamy_mushroom_soup", () -> new Item(new Item.Properties().stacksTo(1).food(new FoodProperties.Builder().nutrition(6).effect(new MobEffectInstance(DreamEffects.DREAMING.get(), 6000), 1.0F).build())));

    public static final RegistryEntry<Item> MARSHMALLOW = ITEMS.register("marshmallow", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).build())));
    public static final RegistryEntry<Item> TOASTED_MARSHMALLOW = ITEMS.register("toasted_marshmallow", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).build())));
    public static final RegistryEntry<Item> BURNT_MARSHMALLOW = ITEMS.register("burnt_marshmallow", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).build())));
    public static final RegistryEntry<Item> MARSHMALLOW_ON_A_STICK = ITEMS.register("marshmallow_on_a_stick", () -> new MarshmallowOnStickItem(new Item.Properties().stacksTo(1)));

    public static final RegistryEntry<Item> SMORE = ITEMS.register("smore", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(6).alwaysEat().effect(new MobEffectInstance(DreamEffects.SLEEPY.get(), 600), 1.0F).build())));

    public static final RegistryEntry<Item> FAWN_SPAWN_EGG = ITEMS.register("fawn_spawn_egg", () -> new DreamSpawnEggItem(DreamEntityTypes.FAWN.get(), 9067055, 13942172, new Item.Properties()));
    public static final RegistryEntry<Item> FOREST_FOX_SPAWN_EGG = ITEMS.register("forest_fox_spawn_egg", () -> new DreamSpawnEggItem(DreamEntityTypes.FOREST_FOX.get(), 13337415, 15778937, new Item.Properties()));
    public static final RegistryEntry<Item> GNOME_SPAWN_EGG = ITEMS.register("gnome_spawn_egg", () -> new DreamSpawnEggItem(DreamEntityTypes.GNOME.get(), 14711153, 12642510, new Item.Properties()));
    public static final RegistryEntry<Item> COTTON_CANDY_SHEEP_SPAWN_EGG = ITEMS.register("cotton_candy_sheep_spawn_egg", () -> new DreamSpawnEggItem(DreamEntityTypes.COTTON_CANDY_SHEEP.get(), 10676660, 16035526, new Item.Properties()));
    public static final RegistryEntry<Item> CAT_VILLAGER_SPAWN_EGG = ITEMS.register("cat_villager_spawn_egg", () -> new DreamSpawnEggItem(DreamEntityTypes.CAT_VILLAGER.get(), 11966061, 15526607, new Item.Properties()));

    private static BlockItem blockItem(Block block) {
        return new BlockItem(block, new Item.Properties());
    }

    private static Item signItem(Block sign, Block wallSign) {
        return new SignItem(new Item.Properties().stacksTo(16), sign, wallSign);
    }

    private static Item hangingSignItem(Block sign, Block wallSign) {
        return new HangingSignItem(sign, wallSign, new Item.Properties().stacksTo(16));
    }

    private static Item boatItem(ResourceLocation type) {
        return new DreamBoatItem(false, type, new Item.Properties().stacksTo(1));
    }

    private static Item chestBoatItem(ResourceLocation type) {
        return new DreamBoatItem(true, type, new Item.Properties().stacksTo(1));
    }

}