package com.dreamlands.core.init;

import com.dreamlands.Dreamlands;
import com.dreamlands.common.block.*;
import com.dreamlands.common.block.MushroomBlock;
import com.dreamlands.common.block.grower.DreamMegaTreeGrowers;
import com.dreamlands.common.block.grower.DreamTreeGrowers;
import com.dreamlands.core.other.DreamBlockSetTypes;
import com.dreamlands.core.other.DreamWoodTypes;
import com.dreamlands.common.worldgen.feature.DreamTreeFeatures;
import com.dreamlands.core.registry.Registration;
import com.dreamlands.core.registry.RegistryEntry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.grower.AbstractTreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public class DreamBlocks {
    public static final Registration<Block> BLOCKS = Registration.create(Registries.BLOCK, Dreamlands.modId);

    /// shared nature stuff
    public static final RegistryEntry<Block> DREAMY_GRASS_BLOCK = BLOCKS.register("dreamy_grass_block", () -> new DreamGrassBlock(BlockBehaviour.Properties.of().mapColor(MapColor.GRASS).randomTicks().strength(0.6F).sound(SoundType.GRASS)));
    public static final RegistryEntry<Block> DREAMY_DIRT_PATH = BLOCKS.register("dreamy_dirt_path", () -> new DreamDirtPathBlock(BlockBehaviour.Properties.of().mapColor(MapColor.DIRT).strength(0.65F).sound(SoundType.GRASS)));
    public static final RegistryEntry<Block> DREAMY_DIRT = BLOCKS.register("dreamy_dirt", () -> new DreamDirtBlock(BlockBehaviour.Properties.of().mapColor(MapColor.DIRT).strength(0.5F).sound(SoundType.GRAVEL)));

    public static final RegistryEntry<Block> DREAMY_GRASS = BLOCKS.register("dreamy_grass", DreamBlocks::plant);
    public static final RegistryEntry<Block> TALL_DREAMY_GRASS = BLOCKS.register("tall_dreamy_grass", DreamBlocks::doublePlant);
    public static final RegistryEntry<Block> FOREST_MOSS_BLOCK = BLOCKS.register("forest_moss_block", () -> new DreamMossBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GREEN).strength(0.1F).sound(SoundType.MOSS).pushReaction(PushReaction.DESTROY)));
    public static final RegistryEntry<Block> FOREST_MOSS_CARPET = BLOCKS.register("forest_moss_carpet", () -> new CarpetBlock(copy(FOREST_MOSS_BLOCK.get()).sound(SoundType.MOSS_CARPET)));

    public static final RegistryEntry<Block> FOREST_SHRUB_LEAVES = BLOCKS.register("forest_shrub_leaves", DreamBlocks::leaves);
    public static final RegistryEntry<Block> FOREST_SHRUB = BLOCKS.register("forest_shrub", () -> shrub(new DreamTreeGrowers(DreamTreeFeatures.FOREST_SHRUB)));
    public static final RegistryEntry<Block> FAIRY_ROSE_BUSH_LEAVES = BLOCKS.register("fairy_rose_bush_leaves", () -> new FloweringBushLeavesBlock(leafProperties()));
    public static final RegistryEntry<Block> FAIRY_ROSE_BUSH = BLOCKS.register("fairy_rose_bush", () -> shrub(new DreamTreeGrowers(DreamTreeFeatures.FAIRY_ROSE_BUSH)));
    public static final RegistryEntry<Block> LILAC_BUSH_LEAVES = BLOCKS.register("lilac_bush_leaves", () -> new FloweringBushLeavesBlock(leafProperties()));
    public static final RegistryEntry<Block> LILAC_BUSH = BLOCKS.register("lilac_bush", () -> shrub(new DreamTreeGrowers(DreamTreeFeatures.LILAC_BUSH)));
    public static final RegistryEntry<Block> CATNIP_BUSH = BLOCKS.register("catnip_bush", DreamBlocks::plant);

    public static final RegistryEntry<Block> GROUND_IVY = BLOCKS.register("ground_ivy", () -> new CloverBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().sound(SoundType.PINK_PETALS).replaceable().pushReaction(PushReaction.DESTROY)));
    public static final RegistryEntry<Block> CLOVERS = BLOCKS.register("clovers", () -> new CloverBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().sound(SoundType.PINK_PETALS).replaceable().pushReaction(PushReaction.DESTROY)));
    public static final RegistryEntry<Block> PINK_CLOVERS = BLOCKS.register("pink_clovers", () -> new CloverBlock(copy(CLOVERS.get())));
    public static final RegistryEntry<Block> WHITE_CLOVERS = BLOCKS.register("white_clovers", () -> new CloverBlock(copy(CLOVERS.get())));
    public static final RegistryEntry<Block> VIOLETS = BLOCKS.register("violets", DreamBlocks::flower);
    public static final RegistryEntry<Block> PERIWINKLE = BLOCKS.register("periwinkle", () -> new PeriwinkleFlowerBlock(flowerProperties(false)));

    public static final RegistryEntry<Block> PETUNIA = BLOCKS.register("petunia", DreamBlocks::flower);

    public static final RegistryEntry<Block> PINK_FOXGLOVE = BLOCKS.register("pink_foxglove", () -> new FoxgloveFlowerBlock(flowerProperties()));

    public static final RegistryEntry<Block> PINK_HYACINTH = BLOCKS.register("pink_hyacinth", () -> new HyacinthFlowerBlock(flowerProperties()));
    public static final RegistryEntry<Block> MAGENTA_HYACINTH = BLOCKS.register("magenta_hyacinth", () -> new HyacinthFlowerBlock(flowerProperties()));
    public static final RegistryEntry<Block> PURPLE_HYACINTH = BLOCKS.register("purple_hyacinth", () -> new HyacinthFlowerBlock(flowerProperties()));

    public static final RegistryEntry<Block> PURPLE_LUPINE = BLOCKS.register("purple_lupine", () -> new LupineFlowerBlock(flowerProperties()));

    public static final RegistryEntry<Block> PINK_ZINNIA = BLOCKS.register("pink_zinnia", DreamBlocks::flower);
    public static final RegistryEntry<Block> MAGENTA_ZINNIA = BLOCKS.register("magenta_zinnia", DreamBlocks::flower);
    public static final RegistryEntry<Block> RED_ZINNIA = BLOCKS.register("red_zinnia", DreamBlocks::flower);
    public static final RegistryEntry<Block> ORANGE_ZINNIA = BLOCKS.register("orange_zinnia", DreamBlocks::flower);
    public static final RegistryEntry<Block> WHITE_ZINNIA = BLOCKS.register("white_zinnia", DreamBlocks::flower);

    public static final RegistryEntry<Block> WISTERIA = BLOCKS.register("wisteria", () -> new WisteriaBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).noCollission().sound(SoundType.FLOWERING_AZALEA).pushReaction(PushReaction.DESTROY)));
    public static final RegistryEntry<Block> WISTERIA_PLANT = BLOCKS.register("wisteria_plant", () -> new WisteriaPlantBlock(copy(WISTERIA.get())));
    public static final RegistryEntry<Block> WALL_WISTERIA = BLOCKS.register("wall_wisteria", () -> new WallWisteriaBlock(copy(WISTERIA.get())));

    public static final RegistryEntry<Block> DREAMY_MUSHROOM_BLOCK = BLOCKS.register("dreamy_mushroom_block", () -> mushroomBlock(MapColor.COLOR_MAGENTA));
    public static final RegistryEntry<Block> DREAMY_MUSHROOM = BLOCKS.register("dreamy_mushroom", () -> mushroom(DreamTreeFeatures.DREAMY_MUSHROOM, MapColor.COLOR_MAGENTA));
    public static final RegistryEntry<Block> FOREST_MUSHROOM_BLOCK = BLOCKS.register("forest_mushroom_block", () -> mushroomBlock(MapColor.COLOR_BROWN));
    public static final RegistryEntry<Block> FOREST_MUSHROOM = BLOCKS.register("forest_mushroom", () -> mushroom(DreamTreeFeatures.FOREST_MUSHROOM, MapColor.COLOR_BROWN));
    public static final RegistryEntry<Block> PINK_MUSHROOM_BLOCK = BLOCKS.register("pink_mushroom_block", () -> mushroomBlock(MapColor.COLOR_PINK));
    public static final RegistryEntry<Block> PINK_MUSHROOM = BLOCKS.register("pink_mushroom", () -> mushroom(DreamTreeFeatures.PINK_MUSHROOM, MapColor.COLOR_PINK));
    public static final RegistryEntry<Block> TOADSTOOL_BLOCK = BLOCKS.register("toadstool_block", () -> mushroomBlock(MapColor.WOOD));
    public static final RegistryEntry<Block> TOADSTOOL = BLOCKS.register("toadstool", () -> mushroom(DreamTreeFeatures.TOADSTOOL, MapColor.WOOD));

    /// dreamstone
    public static final RegistryEntry<Block> DREAMSTONE = BLOCKS.register("dreamstone", () -> stone(MapColor.STONE));
    public static final RegistryEntry<Block> DREAMSTONE_STAIRS = BLOCKS.register("dreamstone_stairs", () -> stoneStairs(DREAMSTONE.get()));
    public static final RegistryEntry<Block> DREAMSTONE_SLAB = BLOCKS.register("dreamstone_slab", () -> slab(DREAMSTONE.get()));
    public static final RegistryEntry<Block> DREAMSTONE_PRESSURE_PLATE = BLOCKS.register("dreamstone_pressure_plate", () -> stonePressurePlate(DREAMSTONE.get(), DreamBlockSetTypes.DREAMSTONE));
    public static final RegistryEntry<Block> DREAMSTONE_BUTTON = BLOCKS.register("dreamstone_button", () -> stoneButton(DreamBlockSetTypes.DREAMSTONE));
    public static final RegistryEntry<Block> DREAMSTONE_WALL = BLOCKS.register("dreamstone_wall", () -> wall(DREAMSTONE.get()));
    public static final RegistryEntry<Block> COBBLED_DREAMSTONE = BLOCKS.register("cobbled_dreamstone", () -> stone(MapColor.STONE));
    public static final RegistryEntry<Block> COBBLED_DREAMSTONE_STAIRS = BLOCKS.register("cobbled_dreamstone_stairs", () -> stoneStairs(COBBLED_DREAMSTONE.get()));
    public static final RegistryEntry<Block> COBBLED_DREAMSTONE_SLAB = BLOCKS.register("cobbled_dreamstone_slab", () -> slab(COBBLED_DREAMSTONE.get()));
    public static final RegistryEntry<Block> COBBLED_DREAMSTONE_WALL = BLOCKS.register("cobbled_dreamstone_wall", () -> wall(COBBLED_DREAMSTONE.get()));
    public static final RegistryEntry<Block> MOSSY_COBBLED_DREAMSTONE = BLOCKS.register("mossy_cobbled_dreamstone", () -> fromBlock(DREAMSTONE.get()));
    public static final RegistryEntry<Block> MOSSY_COBBLED_DREAMSTONE_STAIRS = BLOCKS.register("mossy_cobbled_dreamstone_stairs", () -> stoneStairs(MOSSY_COBBLED_DREAMSTONE.get()));
    public static final RegistryEntry<Block> MOSSY_COBBLED_DREAMSTONE_SLAB = BLOCKS.register("mossy_cobbled_dreamstone_slab", () -> slab(MOSSY_COBBLED_DREAMSTONE.get()));
    public static final RegistryEntry<Block> MOSSY_COBBLED_DREAMSTONE_WALL = BLOCKS.register("mossy_cobbled_dreamstone_wall", () -> wall(MOSSY_COBBLED_DREAMSTONE.get()));
    public static final RegistryEntry<Block> DREAMSTONE_BRICKS = BLOCKS.register("dreamstone_bricks", () -> fromBlock(DREAMSTONE.get()));
    public static final RegistryEntry<Block> DREAMSTONE_BRICK_STAIRS = BLOCKS.register("dreamstone_brick_stairs", () -> stoneStairs(DREAMSTONE_BRICKS.get()));
    public static final RegistryEntry<Block> DREAMSTONE_BRICK_SLAB = BLOCKS.register("dreamstone_brick_slab", () -> slab(DREAMSTONE_BRICKS.get()));
    public static final RegistryEntry<Block> DREAMSTONE_BRICK_WALL = BLOCKS.register("dreamstone_brick_wall", () -> wall(DREAMSTONE_BRICKS.get()));
    public static final RegistryEntry<Block> CRACKED_DREAMSTONE_BRICKS = BLOCKS.register("cracked_dreamstone_bricks", () -> fromBlock(DREAMSTONE.get()));
    public static final RegistryEntry<Block> CHISELED_DREAMSTONE_BRICKS = BLOCKS.register("chiseled_dreamstone_bricks", () -> fromBlock(DREAMSTONE.get()));
    public static final RegistryEntry<Block> MOSSY_DREAMSTONE_BRICKS = BLOCKS.register("mossy_dreamstone_bricks", () -> fromBlock(DREAMSTONE.get()));
    public static final RegistryEntry<Block> MOSSY_DREAMSTONE_BRICK_STAIRS = BLOCKS.register("mossy_dreamstone_stairs", () -> stoneStairs(DREAMSTONE.get()));
    public static final RegistryEntry<Block> MOSSY_DREAMSTONE_BRICK_SLAB = BLOCKS.register("mossy_dreamstone_brick_slab", () -> slab(MOSSY_DREAMSTONE_BRICKS.get()));
    public static final RegistryEntry<Block> MOSSY_DREAMSTONE_BRICK_WALL = BLOCKS.register("mossy_dreamstone_brick_wall", () -> wall(MOSSY_DREAMSTONE_BRICKS.get()));

    /// dreamy wood
    public static final RegistryEntry<Block> DREAMY_LEAVES = BLOCKS.register("dreamy_leaves", DreamBlocks::leaves);
    public static final RegistryEntry<Block> DREAMY_SAPLING = BLOCKS.register("dreamy_sapling", () -> sapling(new DreamTreeGrowers(DreamTreeFeatures.DREAMY_TREE)));
    public static final RegistryEntry<Block> DREAMY_LOG = BLOCKS.register("dreamy_log", () -> log(MapColor.WOOD, MapColor.COLOR_BROWN));
    public static final RegistryEntry<Block> STRIPPED_DREAMY_LOG = BLOCKS.register("stripped_dreamy_log", () -> log(MapColor.WOOD));
    public static final RegistryEntry<Block> DREAMY_WOOD = BLOCKS.register("dreamy_wood", () -> log(MapColor.WOOD));
    public static final RegistryEntry<Block> STRIPPED_DREAMY_WOOD = BLOCKS.register("stripped_dreamy_wood", () -> log(MapColor.WOOD));
    public static final RegistryEntry<Block> DREAMY_PLANKS = BLOCKS.register("dreamy_planks", () -> planks(MapColor.WOOD));
    public static final RegistryEntry<Block> DREAMY_STAIRS = BLOCKS.register("dreamy_stairs", () -> stairs(DREAMY_PLANKS.get()));
    public static final RegistryEntry<Block> DREAMY_SLAB = BLOCKS.register("dreamy_slab", () -> slab(DREAMY_PLANKS.get()));
    public static final RegistryEntry<Block> DREAMY_FENCE = BLOCKS.register("dreamy_fence", () -> fence(DREAMY_PLANKS.get()));
    public static final RegistryEntry<Block> DREAMY_FENCE_GATE = BLOCKS.register("dreamy_fence_gate", () -> fenceGate(DREAMY_PLANKS.get(), DreamWoodTypes.DREAMY));
    public static final RegistryEntry<Block> DREAMY_BUTTON = BLOCKS.register("dreamy_button", () -> button(DreamBlockSetTypes.DREAMY));
    public static final RegistryEntry<Block> DREAMY_PRESSURE_PLATE = BLOCKS.register("dreamy_pressure_plate", () -> pressurePlate(DREAMY_PLANKS.get(), DreamBlockSetTypes.DREAMY));
    public static final RegistryEntry<Block> DREAMY_TRAPDOOR = BLOCKS.register("dreamy_trapdoor", () -> trapdoor(DREAMY_PLANKS.get(), DreamBlockSetTypes.DREAMY));
    public static final RegistryEntry<Block> DREAMY_DOOR = BLOCKS.register("dreamy_door", () -> door(DREAMY_PLANKS.get(), DreamBlockSetTypes.DREAMY));
    public static final RegistryEntry<Block> DREAMY_SIGN = BLOCKS.register("dreamy_sign", () -> sign(DREAMY_PLANKS.get(), DreamWoodTypes.DREAMY));
    public static final RegistryEntry<Block> DREAMY_WALL_SIGN = BLOCKS.register("dreamy_wall_sign", () -> wallSign(DREAMY_SIGN.get(), DreamWoodTypes.DREAMY));
    public static final RegistryEntry<Block> DREAMY_HANGING_SIGN = BLOCKS.register("dreamy_hanging_sign", () -> hangingSign(DREAMY_PLANKS.get(), DreamWoodTypes.DREAMY));
    public static final RegistryEntry<Block> DREAMY_WALL_HANGING_SIGN = BLOCKS.register("dreamy_wall_hanging_sign", () -> wallHangingSign(DREAMY_HANGING_SIGN.get(), DreamWoodTypes.DREAMY));

    /// aspen forest
    public static final RegistryEntry<Block> ASPEN_LEAVES = BLOCKS.register("aspen_leaves", () -> new DreamLeavesBlock(DreamParticleTypes.ASPEN_LEAF, leafProperties()));
    public static final RegistryEntry<Block> ASPEN_SAPLING = BLOCKS.register("aspen_sapling", () -> sapling(new DreamTreeGrowers(DreamTreeFeatures.ASPEN_TREE)));
    public static final RegistryEntry<Block> ASPEN_LOG = BLOCKS.register("aspen_log", () -> log(MapColor.SAND, MapColor.QUARTZ));
    public static final RegistryEntry<Block> STRIPPED_ASPEN_LOG = BLOCKS.register("stripped_aspen_log", () -> log(MapColor.SAND));
    public static final RegistryEntry<Block> ASPEN_WOOD = BLOCKS.register("aspen_wood", () -> log(MapColor.SAND));
    public static final RegistryEntry<Block> STRIPPED_ASPEN_WOOD = BLOCKS.register("stripped_aspen_wood", () -> log(MapColor.SAND));
    public static final RegistryEntry<Block> ASPEN_PLANKS = BLOCKS.register("aspen_planks", () -> planks(MapColor.SAND));
    public static final RegistryEntry<Block> ASPEN_STAIRS = BLOCKS.register("aspen_stairs", () -> stairs(ASPEN_PLANKS.get()));
    public static final RegistryEntry<Block> ASPEN_SLAB = BLOCKS.register("aspen_slab", () -> slab(ASPEN_PLANKS.get()));
    public static final RegistryEntry<Block> ASPEN_FENCE = BLOCKS.register("aspen_fence", () -> fence(ASPEN_PLANKS.get()));
    public static final RegistryEntry<Block> ASPEN_FENCE_GATE = BLOCKS.register("aspen_fence_gate", () -> fenceGate(ASPEN_PLANKS.get(), DreamWoodTypes.ASPEN));
    public static final RegistryEntry<Block> ASPEN_BUTTON = BLOCKS.register("aspen_button", () -> button(DreamBlockSetTypes.ASPEN));
    public static final RegistryEntry<Block> ASPEN_PRESSURE_PLATE = BLOCKS.register("aspen_pressure_plate", () -> pressurePlate(ASPEN_PLANKS.get(), DreamBlockSetTypes.ASPEN));
    public static final RegistryEntry<Block> ASPEN_TRAPDOOR = BLOCKS.register("aspen_trapdoor", () -> trapdoor(ASPEN_PLANKS.get(), DreamBlockSetTypes.ASPEN));
    public static final RegistryEntry<Block> ASPEN_DOOR = BLOCKS.register("aspen_door", () -> door(ASPEN_PLANKS.get(), DreamBlockSetTypes.ASPEN));
    public static final RegistryEntry<Block> ASPEN_SIGN = BLOCKS.register("aspen_sign", () -> sign(ASPEN_PLANKS.get(), DreamWoodTypes.ASPEN));
    public static final RegistryEntry<Block> ASPEN_WALL_SIGN = BLOCKS.register("aspen_wall_sign", () -> wallSign(ASPEN_SIGN.get(), DreamWoodTypes.ASPEN));
    public static final RegistryEntry<Block> ASPEN_HANGING_SIGN = BLOCKS.register("aspen_hanging_sign", () -> hangingSign(ASPEN_PLANKS.get(), DreamWoodTypes.ASPEN));
    public static final RegistryEntry<Block> ASPEN_WALL_HANGING_SIGN = BLOCKS.register("aspen_wall_hanging_sign", () -> wallHangingSign(ASPEN_HANGING_SIGN.get(), DreamWoodTypes.ASPEN));

    /// evergreen forest
    public static final RegistryEntry<Block> EVERGREEN_LEAVES = BLOCKS.register("evergreen_leaves", DreamBlocks::leaves);
    public static final RegistryEntry<Block> EVERGREEN_SAPLING = BLOCKS.register("evergreen_sapling", () -> sapling(new DreamMegaTreeGrowers(DreamTreeFeatures.EVERGREEN_TREE, DreamTreeFeatures.LARGE_EVERGREEN_TREE)));
    public static final RegistryEntry<Block> EVERGREEN_LOG = BLOCKS.register("evergreen_log", () -> log(MapColor.TERRACOTTA_GREEN, MapColor.COLOR_BROWN));
    public static final RegistryEntry<Block> STRIPPED_EVERGREEN_LOG = BLOCKS.register("stripped_evergreen_log", () -> log(MapColor.TERRACOTTA_GREEN));
    public static final RegistryEntry<Block> EVERGREEN_WOOD = BLOCKS.register("evergreen_wood", () -> log(MapColor.TERRACOTTA_GREEN));
    public static final RegistryEntry<Block> STRIPPED_EVERGREEN_WOOD = BLOCKS.register("stripped_evergreen_wood", () -> log(MapColor.TERRACOTTA_GREEN));
    public static final RegistryEntry<Block> EVERGREEN_PLANKS = BLOCKS.register("evergreen_planks", () -> planks(MapColor.TERRACOTTA_GREEN));
    public static final RegistryEntry<Block> EVERGREEN_STAIRS = BLOCKS.register("evergreen_stairs", () -> stairs(EVERGREEN_PLANKS.get()));
    public static final RegistryEntry<Block> EVERGREEN_SLAB = BLOCKS.register("evergreen_slab", () -> slab(EVERGREEN_PLANKS.get()));
    public static final RegistryEntry<Block> EVERGREEN_FENCE = BLOCKS.register("evergreen_fence", () -> fence(EVERGREEN_PLANKS.get()));
    public static final RegistryEntry<Block> EVERGREEN_FENCE_GATE = BLOCKS.register("evergreen_fence_gate", () -> fenceGate(EVERGREEN_PLANKS.get(), DreamWoodTypes.EVERGREEN));
    public static final RegistryEntry<Block> EVERGREEN_BUTTON = BLOCKS.register("evergreen_button", () -> button(DreamBlockSetTypes.EVERGREEN));
    public static final RegistryEntry<Block> EVERGREEN_PRESSURE_PLATE = BLOCKS.register("evergreen_pressure_plate", () -> pressurePlate(EVERGREEN_PLANKS.get(), DreamBlockSetTypes.EVERGREEN));
    public static final RegistryEntry<Block> EVERGREEN_TRAPDOOR = BLOCKS.register("evergreen_trapdoor", () -> trapdoor(EVERGREEN_PLANKS.get(), DreamBlockSetTypes.EVERGREEN));
    public static final RegistryEntry<Block> EVERGREEN_DOOR = BLOCKS.register("evergreen_door", () -> door(EVERGREEN_PLANKS.get(), DreamBlockSetTypes.EVERGREEN));
    public static final RegistryEntry<Block> EVERGREEN_SIGN = BLOCKS.register("evergreen_sign", () -> sign(EVERGREEN_PLANKS.get(), DreamWoodTypes.EVERGREEN));
    public static final RegistryEntry<Block> EVERGREEN_WALL_SIGN = BLOCKS.register("evergreen_wall_sign", () -> wallSign(EVERGREEN_SIGN.get(), DreamWoodTypes.EVERGREEN));
    public static final RegistryEntry<Block> EVERGREEN_HANGING_SIGN = BLOCKS.register("evergreen_hanging_sign", () -> hangingSign(EVERGREEN_PLANKS.get(), DreamWoodTypes.EVERGREEN));
    public static final RegistryEntry<Block> EVERGREEN_WALL_HANGING_SIGN = BLOCKS.register("evergreen_wall_hanging_sign", () -> wallHangingSign(EVERGREEN_HANGING_SIGN.get(), DreamWoodTypes.EVERGREEN));

    /// ethereal forest
    public static final RegistryEntry<Block> ETHEREAL_LEAVES = BLOCKS.register("ethereal_leaves", () -> new FloweringLeavesBlock(leafProperties()));
    public static final RegistryEntry<Block> ETHEREAL_SAPLING = BLOCKS.register("ethereal_sapling", () -> sapling(new DreamMegaTreeGrowers(DreamTreeFeatures.ETHEREAL_TREE, DreamTreeFeatures.ETHEREAL_TREE)));
    public static final RegistryEntry<Block> ETHEREAL_LOG = BLOCKS.register("ethereal_log", () -> log(MapColor.COLOR_CYAN, MapColor.TERRACOTTA_BLUE));
    public static final RegistryEntry<Block> STRIPPED_ETHEREAL_LOG = BLOCKS.register("stripped_ethereal_log", () -> log(MapColor.COLOR_CYAN));
    public static final RegistryEntry<Block> ETHEREAL_WOOD = BLOCKS.register("ethereal_wood", () -> log(MapColor.COLOR_CYAN));
    public static final RegistryEntry<Block> STRIPPED_ETHEREAL_WOOD = BLOCKS.register("stripped_ethereal_wood", () -> log(MapColor.COLOR_CYAN));
    public static final RegistryEntry<Block> ETHEREAL_PLANKS = BLOCKS.register("ethereal_planks", () -> planks(MapColor.COLOR_CYAN));
    public static final RegistryEntry<Block> ETHEREAL_STAIRS = BLOCKS.register("ethereal_stairs", () -> stairs(ETHEREAL_PLANKS.get()));
    public static final RegistryEntry<Block> ETHEREAL_SLAB = BLOCKS.register("ethereal_slab", () -> slab(ETHEREAL_PLANKS.get()));
    public static final RegistryEntry<Block> ETHEREAL_FENCE = BLOCKS.register("ethereal_fence", () -> fence(ETHEREAL_PLANKS.get()));
    public static final RegistryEntry<Block> ETHEREAL_FENCE_GATE = BLOCKS.register("ethereal_fence_gate", () -> fenceGate(ETHEREAL_PLANKS.get(), DreamWoodTypes.ETHEREAL));
    public static final RegistryEntry<Block> ETHEREAL_BUTTON = BLOCKS.register("ethereal_button", () -> button(DreamBlockSetTypes.ETHEREAL));
    public static final RegistryEntry<Block> ETHEREAL_PRESSURE_PLATE = BLOCKS.register("ethereal_pressure_plate", () -> pressurePlate(ETHEREAL_PLANKS.get(), DreamBlockSetTypes.ETHEREAL));
    public static final RegistryEntry<Block> ETHEREAL_TRAPDOOR = BLOCKS.register("ethereal_trapdoor", () -> trapdoor(ETHEREAL_PLANKS.get(), DreamBlockSetTypes.ETHEREAL));
    public static final RegistryEntry<Block> ETHEREAL_DOOR = BLOCKS.register("ethereal_door", () -> door(ETHEREAL_PLANKS.get(), DreamBlockSetTypes.ETHEREAL));
    public static final RegistryEntry<Block> ETHEREAL_SIGN = BLOCKS.register("ethereal_sign", () -> sign(ETHEREAL_PLANKS.get(), DreamWoodTypes.ETHEREAL));
    public static final RegistryEntry<Block> ETHEREAL_WALL_SIGN = BLOCKS.register("ethereal_wall_sign", () -> wallSign(ETHEREAL_SIGN.get(), DreamWoodTypes.ETHEREAL));
    public static final RegistryEntry<Block> ETHEREAL_HANGING_SIGN = BLOCKS.register("ethereal_hanging_sign", () -> hangingSign(ETHEREAL_PLANKS.get(), DreamWoodTypes.ETHEREAL));
    public static final RegistryEntry<Block> ETHEREAL_WALL_HANGING_SIGN = BLOCKS.register("ethereal_wall_hanging_sign", () -> wallHangingSign(ETHEREAL_HANGING_SIGN.get(), DreamWoodTypes.ETHEREAL));

    /// cotton candy forest
    public static final RegistryEntry<Block> PINK_COTTON_CANDY_BLOCK = BLOCKS.register("pink_cotton_candy_block", DreamBlocks::leaves);
    public static final RegistryEntry<Block> PINK_COTTON_CANDY_SAPLING = BLOCKS.register("pink_cotton_candy_sapling", () -> sapling(new DreamTreeGrowers(DreamTreeFeatures.PINK_COTTON_CANDY_TREE)));
    public static final RegistryEntry<Block> BLUE_COTTON_CANDY_BLOCK = BLOCKS.register("blue_cotton_candy_block", DreamBlocks::leaves);
    public static final RegistryEntry<Block> BLUE_COTTON_CANDY_SAPLING = BLOCKS.register("blue_cotton_candy_sapling", () -> sapling(new DreamTreeGrowers(DreamTreeFeatures.BLUE_COTTON_CANDY_TREE)));
    public static final RegistryEntry<Block> CANDY_LOG = BLOCKS.register("candy_log", () -> log(MapColor.COLOR_PINK, MapColor.QUARTZ));
    public static final RegistryEntry<Block> STRIPPED_CANDY_LOG = BLOCKS.register("stripped_candy_log", () -> log(MapColor.COLOR_PINK));
    public static final RegistryEntry<Block> CANDY_WOOD = BLOCKS.register("candy_wood", () -> log(MapColor.COLOR_PINK));
    public static final RegistryEntry<Block> STRIPPED_CANDY_WOOD = BLOCKS.register("stripped_candy_wood", () -> log(MapColor.COLOR_PINK));
    public static final RegistryEntry<Block> CANDY_PLANKS = BLOCKS.register("candy_planks", () -> planks(MapColor.COLOR_PINK));
    public static final RegistryEntry<Block> CANDY_STAIRS = BLOCKS.register("candy_stairs", () -> stairs(CANDY_PLANKS.get()));
    public static final RegistryEntry<Block> CANDY_SLAB = BLOCKS.register("candy_slab", () -> slab(CANDY_PLANKS.get()));
    public static final RegistryEntry<Block> CANDY_FENCE = BLOCKS.register("candy_fence", () -> fence(CANDY_PLANKS.get()));
    public static final RegistryEntry<Block> CANDY_FENCE_GATE = BLOCKS.register("candy_fence_gate", () -> fenceGate(CANDY_PLANKS.get(), DreamWoodTypes.CANDY));
    public static final RegistryEntry<Block> CANDY_BUTTON = BLOCKS.register("candy_button", () -> button(DreamBlockSetTypes.CANDY));
    public static final RegistryEntry<Block> CANDY_PRESSURE_PLATE = BLOCKS.register("candy_pressure_plate", () -> pressurePlate(CANDY_PLANKS.get(), DreamBlockSetTypes.CANDY));
    public static final RegistryEntry<Block> CANDY_TRAPDOOR = BLOCKS.register("candy_trapdoor", () -> trapdoor(CANDY_PLANKS.get(), DreamBlockSetTypes.CANDY));
    public static final RegistryEntry<Block> CANDY_DOOR = BLOCKS.register("candy_door", () -> door(CANDY_PLANKS.get(), DreamBlockSetTypes.CANDY));
    public static final RegistryEntry<Block> CANDY_SIGN = BLOCKS.register("candy_sign", () -> sign(CANDY_PLANKS.get(), DreamWoodTypes.CANDY));
    public static final RegistryEntry<Block> CANDY_WALL_SIGN = BLOCKS.register("candy_wall_sign", () -> wallSign(CANDY_SIGN.get(), DreamWoodTypes.CANDY));
    public static final RegistryEntry<Block> CANDY_HANGING_SIGN = BLOCKS.register("candy_hanging_sign", () -> hangingSign(CANDY_PLANKS.get(), DreamWoodTypes.CANDY));
    public static final RegistryEntry<Block> CANDY_WALL_HANGING_SIGN = BLOCKS.register("candy_wall_hanging_sign", () -> wallHangingSign(CANDY_HANGING_SIGN.get(), DreamWoodTypes.CANDY));

    /// wisteria grove
    public static final RegistryEntry<Block> WISTERIA_LEAVES = BLOCKS.register("wisteria_leaves", () -> new FloweringLeavesBlock(leafProperties()));
    public static final RegistryEntry<Block> WISTERIA_BLOSSOMS = BLOCKS.register("wisteria_blossoms", DreamBlocks::leaves);
    public static final RegistryEntry<Block> WISTERIA_SAPLING = BLOCKS.register("wisteria_sapling", () -> sapling(new DreamTreeGrowers(DreamTreeFeatures.WISTERIA_TREE)));
    public static final RegistryEntry<Block> WISTERIA_LOG = BLOCKS.register("wisteria_log", () -> log(MapColor.COLOR_PURPLE, MapColor.TERRACOTTA_LIGHT_GRAY));
    public static final RegistryEntry<Block> STRIPPED_WISTERIA_LOG = BLOCKS.register("stripped_wisteria_log", () -> log(MapColor.COLOR_PURPLE));
    public static final RegistryEntry<Block> WISTERIA_WOOD = BLOCKS.register("wisteria_wood", () -> log(MapColor.COLOR_PURPLE));
    public static final RegistryEntry<Block> STRIPPED_WISTERIA_WOOD = BLOCKS.register("stripped_wisteria_wood", () -> log(MapColor.COLOR_PURPLE));
    public static final RegistryEntry<Block> WISTERIA_PLANKS = BLOCKS.register("wisteria_planks", () -> planks(MapColor.COLOR_PURPLE));
    public static final RegistryEntry<Block> WISTERIA_STAIRS = BLOCKS.register("wisteria_stairs", () -> stairs(WISTERIA_PLANKS.get()));
    public static final RegistryEntry<Block> WISTERIA_SLAB = BLOCKS.register("wisteria_slab", () -> slab(WISTERIA_PLANKS.get()));
    public static final RegistryEntry<Block> WISTERIA_FENCE = BLOCKS.register("wisteria_fence", () -> fence(WISTERIA_PLANKS.get()));
    public static final RegistryEntry<Block> WISTERIA_FENCE_GATE = BLOCKS.register("wisteria_fence_gate", () -> fenceGate(WISTERIA_PLANKS.get(), DreamWoodTypes.WISTERIA));
    public static final RegistryEntry<Block> WISTERIA_BUTTON = BLOCKS.register("wisteria_button", () -> button(DreamBlockSetTypes.WISTERIA));
    public static final RegistryEntry<Block> WISTERIA_PRESSURE_PLATE = BLOCKS.register("wisteria_pressure_plate", () -> pressurePlate(WISTERIA_PLANKS.get(), DreamBlockSetTypes.WISTERIA));
    public static final RegistryEntry<Block> WISTERIA_TRAPDOOR = BLOCKS.register("wisteria_trapdoor", () -> trapdoor(WISTERIA_PLANKS.get(), DreamBlockSetTypes.WISTERIA));
    public static final RegistryEntry<Block> WISTERIA_DOOR = BLOCKS.register("wisteria_door", () -> door(WISTERIA_PLANKS.get(), DreamBlockSetTypes.WISTERIA));
    public static final RegistryEntry<Block> WISTERIA_SIGN = BLOCKS.register("wisteria_sign", () -> sign(WISTERIA_PLANKS.get(), DreamWoodTypes.WISTERIA));
    public static final RegistryEntry<Block> WISTERIA_WALL_SIGN = BLOCKS.register("wisteria_wall_sign", () -> wallSign(WISTERIA_SIGN.get(), DreamWoodTypes.WISTERIA));
    public static final RegistryEntry<Block> WISTERIA_HANGING_SIGN = BLOCKS.register("wisteria_hanging_sign", () -> hangingSign(WISTERIA_PLANKS.get(), DreamWoodTypes.WISTERIA));
    public static final RegistryEntry<Block> WISTERIA_WALL_HANGING_SIGN = BLOCKS.register("wisteria_wall_hanging_sign", () -> wallHangingSign(WISTERIA_HANGING_SIGN.get(), DreamWoodTypes.WISTERIA));

    /// faerie grotto
    public static final RegistryEntry<Block> MYSTICAL_LEAVES = BLOCKS.register("mystical_leaves", DreamBlocks::leaves);
    public static final RegistryEntry<Block> MYSTICAL_SAPLING = BLOCKS.register("mystical_sapling", () -> sapling(new DreamMegaTreeGrowers(DreamTreeFeatures.MYSTICAL_TREE, DreamTreeFeatures.MYSTICAL_TREE)));
    public static final RegistryEntry<Block> MYSTICAL_LOG = BLOCKS.register("mystical_log", () -> log(MapColor.TERRACOTTA_MAGENTA, MapColor.COLOR_BROWN));
    public static final RegistryEntry<Block> STRIPPED_MYSTICAL_LOG = BLOCKS.register("stripped_mystical_log", () -> log(MapColor.TERRACOTTA_MAGENTA));
    public static final RegistryEntry<Block> MYSTICAL_WOOD = BLOCKS.register("mystical_wood", () -> log(MapColor.TERRACOTTA_MAGENTA));
    public static final RegistryEntry<Block> STRIPPED_MYSTICAL_WOOD = BLOCKS.register("stripped_mystical_wood", () -> log(MapColor.TERRACOTTA_MAGENTA));
    public static final RegistryEntry<Block> MYSTICAL_PLANKS = BLOCKS.register("mystical_planks", () -> planks(MapColor.TERRACOTTA_MAGENTA));
    public static final RegistryEntry<Block> MYSTICAL_STAIRS = BLOCKS.register("mystical_stairs", () -> stairs(MYSTICAL_PLANKS.get()));
    public static final RegistryEntry<Block> MYSTICAL_SLAB = BLOCKS.register("mystical_slab", () -> slab(MYSTICAL_PLANKS.get()));
    public static final RegistryEntry<Block> MYSTICAL_FENCE = BLOCKS.register("mystical_fence", () -> fence(MYSTICAL_PLANKS.get()));
    public static final RegistryEntry<Block> MYSTICAL_FENCE_GATE = BLOCKS.register("mystical_fence_gate", () -> fenceGate(MYSTICAL_PLANKS.get(), DreamWoodTypes.MYSTICAL));
    public static final RegistryEntry<Block> MYSTICAL_BUTTON = BLOCKS.register("mystical_button", () -> button(DreamBlockSetTypes.MYSTICAL));
    public static final RegistryEntry<Block> MYSTICAL_PRESSURE_PLATE = BLOCKS.register("mystical_pressure_plate", () -> pressurePlate(MYSTICAL_PLANKS.get(), DreamBlockSetTypes.MYSTICAL));
    public static final RegistryEntry<Block> MYSTICAL_TRAPDOOR = BLOCKS.register("mystical_trapdoor", () -> trapdoor(MYSTICAL_PLANKS.get(), DreamBlockSetTypes.MYSTICAL));
    public static final RegistryEntry<Block> MYSTICAL_DOOR = BLOCKS.register("mystical_door", () -> door(MYSTICAL_PLANKS.get(), DreamBlockSetTypes.MYSTICAL));
    public static final RegistryEntry<Block> MYSTICAL_SIGN = BLOCKS.register("mystical_sign", () -> sign(MYSTICAL_PLANKS.get(), DreamWoodTypes.MYSTICAL));
    public static final RegistryEntry<Block> MYSTICAL_WALL_SIGN = BLOCKS.register("mystical_wall_sign", () -> wallSign(MYSTICAL_SIGN.get(), DreamWoodTypes.MYSTICAL));
    public static final RegistryEntry<Block> MYSTICAL_HANGING_SIGN = BLOCKS.register("mystical_hanging_sign", () -> hangingSign(MYSTICAL_PLANKS.get(), DreamWoodTypes.MYSTICAL));
    public static final RegistryEntry<Block> MYSTICAL_WALL_HANGING_SIGN = BLOCKS.register("mystical_wall_hanging_sign", () -> wallHangingSign(MYSTICAL_HANGING_SIGN.get(), DreamWoodTypes.MYSTICAL));

    /// mushroom wood
    public static final RegistryEntry<Block> MUSHROOM_STEM = BLOCKS.register("mushroom_stem", () -> log(MapColor.QUARTZ, MapColor.TERRACOTTA_WHITE));
    public static final RegistryEntry<Block> STRIPPED_MUSHROOM_STEM = BLOCKS.register("stripped_mushroom_stem", () -> log(MapColor.QUARTZ));
    public static final RegistryEntry<Block> MUSHROOM_HYPHAE = BLOCKS.register("mushroom_hyphae", () -> log(MapColor.QUARTZ));
    public static final RegistryEntry<Block> STRIPPED_MUSHROOM_HYPHAE = BLOCKS.register("stripped_mushroom_hyphae", () -> log(MapColor.QUARTZ));
    public static final RegistryEntry<Block> MUSHROOM_PLANKS = BLOCKS.register("mushroom_planks", () -> planks(MapColor.QUARTZ));
    public static final RegistryEntry<Block> MUSHROOM_STAIRS = BLOCKS.register("mushroom_stairs", () -> stairs(MUSHROOM_PLANKS.get()));
    public static final RegistryEntry<Block> MUSHROOM_SLAB = BLOCKS.register("mushroom_slab", () -> slab(MUSHROOM_PLANKS.get()));
    public static final RegistryEntry<Block> MUSHROOM_FENCE = BLOCKS.register("mushroom_fence", () -> fence(MUSHROOM_PLANKS.get()));
    public static final RegistryEntry<Block> MUSHROOM_FENCE_GATE = BLOCKS.register("mushroom_fence_gate", () -> fenceGate(MUSHROOM_PLANKS.get(), DreamWoodTypes.MUSHROOM));
    public static final RegistryEntry<Block> MUSHROOM_BUTTON = BLOCKS.register("mushroom_button", () -> button(DreamBlockSetTypes.MUSHROOM));
    public static final RegistryEntry<Block> MUSHROOM_PRESSURE_PLATE = BLOCKS.register("mushroom_pressure_plate", () -> pressurePlate(MUSHROOM_PLANKS.get(), DreamBlockSetTypes.MUSHROOM));
    public static final RegistryEntry<Block> MUSHROOM_TRAPDOOR = BLOCKS.register("mushroom_trapdoor", () -> trapdoor(MUSHROOM_PLANKS.get(), DreamBlockSetTypes.MUSHROOM));
    public static final RegistryEntry<Block> MUSHROOM_DOOR = BLOCKS.register("mushroom_door", () -> door(MUSHROOM_PLANKS.get(), DreamBlockSetTypes.MUSHROOM));
    public static final RegistryEntry<Block> MUSHROOM_SIGN = BLOCKS.register("mushroom_sign", () -> sign(MUSHROOM_PLANKS.get(), DreamWoodTypes.MUSHROOM));
    public static final RegistryEntry<Block> MUSHROOM_WALL_SIGN = BLOCKS.register("mushroom_wall_sign", () -> wallSign(MUSHROOM_SIGN.get(), DreamWoodTypes.MUSHROOM));
    public static final RegistryEntry<Block> MUSHROOM_HANGING_SIGN = BLOCKS.register("mushroom_hanging_sign", () -> hangingSign(MUSHROOM_PLANKS.get(), DreamWoodTypes.MUSHROOM));
    public static final RegistryEntry<Block> MUSHROOM_WALL_HANGING_SIGN = BLOCKS.register("mushroom_wall_hanging_sign", () -> wallHangingSign(MUSHROOM_HANGING_SIGN.get(), DreamWoodTypes.MUSHROOM));

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    public static final RegistryEntry<Block> PINK_FLUFF = BLOCKS.register("pink_fluff", () -> new FluffBlock(MapColor.COLOR_PINK));
    public static final RegistryEntry<Block> RED_FLUFF = BLOCKS.register("red_fluff", () -> new FluffBlock(MapColor.COLOR_RED));
    public static final RegistryEntry<Block> ORANGE_FLUFF = BLOCKS.register("orange_fluff", () -> new FluffBlock(MapColor.COLOR_ORANGE));
    public static final RegistryEntry<Block> YELLOW_FLUFF = BLOCKS.register("yellow_fluff", () -> new FluffBlock(MapColor.COLOR_YELLOW));
    public static final RegistryEntry<Block> LIME_FLUFF = BLOCKS.register("lime_fluff", () -> new FluffBlock(MapColor.COLOR_LIGHT_GREEN));
    public static final RegistryEntry<Block> GREEN_FLUFF = BLOCKS.register("green_fluff", () -> new FluffBlock(MapColor.COLOR_GREEN));
    public static final RegistryEntry<Block> CYAN_FLUFF = BLOCKS.register("cyan_fluff", () -> new FluffBlock(MapColor.COLOR_CYAN));
    public static final RegistryEntry<Block> LIGHT_BLUE_FLUFF = BLOCKS.register("light_blue_fluff", () -> new FluffBlock(MapColor.COLOR_LIGHT_BLUE));
    public static final RegistryEntry<Block> BLUE_FLUFF = BLOCKS.register("blue_fluff", () -> new FluffBlock(MapColor.COLOR_BLUE));
    public static final RegistryEntry<Block> PURPLE_FLUFF = BLOCKS.register("purple_fluff", () -> new FluffBlock(MapColor.COLOR_PURPLE));
    public static final RegistryEntry<Block> MAGENTA_FLUFF = BLOCKS.register("magenta_fluff", () -> new FluffBlock(MapColor.COLOR_MAGENTA));
    public static final RegistryEntry<Block> BROWN_FLUFF = BLOCKS.register("brown_fluff", () -> new FluffBlock(MapColor.COLOR_BROWN));
    public static final RegistryEntry<Block> BLACK_FLUFF = BLOCKS.register("black_fluff", () -> new FluffBlock(MapColor.COLOR_BLACK));
    public static final RegistryEntry<Block> GRAY_FLUFF = BLOCKS.register("gray_fluff", () -> new FluffBlock(MapColor.COLOR_GRAY));
    public static final RegistryEntry<Block> LIGHT_GRAY_FLUFF = BLOCKS.register("light_gray_fluff", () -> new FluffBlock(MapColor.COLOR_LIGHT_GRAY));
    public static final RegistryEntry<Block> WHITE_FLUFF = BLOCKS.register("white_fluff", () -> new FluffBlock(MapColor.SNOW));

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    ///public static final RegistryEntry<Block> POTTED_FOREST_SHRUB = BLOCKS.register("potted_forest_shrub", () -> potted(FOREST_SHRUB.get()));
    public static final RegistryEntry<Block> POTTED_FOREST_MUSHROOM = BLOCKS.register("potted_forest_mushroom", () -> potted(FOREST_MUSHROOM.get()));
    public static final RegistryEntry<Block> POTTED_DREAMY_SAPLING = BLOCKS.register("potted_dreamy_sapling", () -> potted(DREAMY_SAPLING.get()));
    public static final RegistryEntry<Block> POTTED_DREAMY_MUSHROOM = BLOCKS.register("potted_dreamy_mushroom", () -> potted(DREAMY_MUSHROOM.get()));
    public static final RegistryEntry<Block> POTTED_ASPEN_SAPLING = BLOCKS.register("potted_aspen_sapling", () -> potted(ASPEN_SAPLING.get()));
    public static final RegistryEntry<Block> POTTED_EVERGREEN_SAPLING = BLOCKS.register("potted_evergreen_sapling", () -> potted(EVERGREEN_SAPLING.get()));
    public static final RegistryEntry<Block> POTTED_TOADSTOOL = BLOCKS.register("potted_toadstool", () -> potted(TOADSTOOL.get()));
    public static final RegistryEntry<Block> POTTED_ETHEREAL_SAPLING = BLOCKS.register("potted_ethereal_sapling", () -> potted(ETHEREAL_SAPLING.get()));
    ///public static final RegistryEntry<Block> POTTED_LILAC_BUSH = BLOCKS.register("potted_lilac_bush", () -> potted(LILAC_BUSH.get()));
    public static final RegistryEntry<Block> POTTED_PINK_COTTON_CANDY_SAPLING = BLOCKS.register("potted_pink_cotton_candy_sapling", () -> potted(PINK_COTTON_CANDY_SAPLING.get()));
    public static final RegistryEntry<Block> POTTED_BLUE_COTTON_CANDY_SAPLING = BLOCKS.register("potted_blue_cotton_candy_sapling", () -> potted(BLUE_COTTON_CANDY_SAPLING.get()));
    public static final RegistryEntry<Block> POTTED_WISTERIA_SAPLING = BLOCKS.register("potted_wisteria_sapling", () -> potted(WISTERIA_SAPLING.get()));
    public static final RegistryEntry<Block> POTTED_MYSTICAL_SAPLING = BLOCKS.register("potted_mystical_sapling", () -> potted(MYSTICAL_SAPLING.get()));
    ///public static final RegistryEntry<Block> POTTED_FAIRY_ROSE_BUSH = BLOCKS.register("potted_fairy_rose_bush", () -> potted(FAIRY_ROSE_BUSH.get()));
    public static final RegistryEntry<Block> POTTED_PINK_MUSHROOM = BLOCKS.register("potted_pink_mushroom", () -> potted(PINK_MUSHROOM.get()));

    private static Block fromBlock(Block block) {
        return new Block(copy(block));
    }

    private static Block stone(MapColor mapColor) {
        return new Block(BlockBehaviour.Properties.of()
                .mapColor(mapColor)
                .strength(1.5F, 6.0F)
                .requiresCorrectToolForDrops()
                .instrument(NoteBlockInstrument.BASEDRUM)
        );
    }

    private static Block log(MapColor mapColor) {
        return log(mapColor, mapColor);
    }

    private static Block log(MapColor yColor, MapColor xzColor) {
        return new RotatedPillarBlock(logProperties(yColor, xzColor));
    }

    private static Block planks(MapColor mapColor) {
        return new Block(BlockBehaviour.Properties.of()
                .mapColor(mapColor)
                .sound(SoundType.WOOD)
                .strength(2.0F, 3.0F)
                .ignitedByLava()
                .instrument(NoteBlockInstrument.BASS)
        );
    }

    private static Block stairs(Block baseBlock) {
        return new StairBlock(baseBlock.defaultBlockState(), copy(baseBlock));
    }

    private static Block stoneStairs(Block baseBlock) {
        return new StairBlock(baseBlock.defaultBlockState(), copy(baseBlock).strength(2.0F, 6.0F));
    }

    private static Block slab(Block baseBlock) {
        return new SlabBlock(copy(baseBlock));
    }

    private static Block fence(Block baseBlock) {
        return new FenceBlock(copy(baseBlock).forceSolidOn());
    }

    private static Block fenceGate(Block baseBlock, WoodType woodType) {
        return new FenceGateBlock(copy(baseBlock).forceSolidOn(), woodType);
    }

    private static Block button(BlockSetType setType) {
        return new ButtonBlock(buttonProperties(), setType, 30, true);
    }

    private static Block stoneButton(BlockSetType setType) {
        return new ButtonBlock(buttonProperties(), setType, 20, true);
    }

    private static Block pressurePlate(Block baseBlock, BlockSetType setType) {
        return new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING, pressurePlateProperties(baseBlock.defaultMapColor()).instrument(NoteBlockInstrument.BASS), setType);
    }

    private static Block stonePressurePlate(Block baseBlock, BlockSetType setType) {
        return new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING, pressurePlateProperties(baseBlock.defaultMapColor()).requiresCorrectToolForDrops().instrument(NoteBlockInstrument.BASEDRUM), setType);
    }

    private static Block trapdoor(Block baseBlock, BlockSetType setType) {
        return new TrapDoorBlock(doorProperties(baseBlock.defaultMapColor()).isValidSpawn(DreamBlocks::never), setType);
    }

    private static Block door(Block baseBlock, BlockSetType setType) {
        return new DoorBlock(doorProperties(baseBlock.defaultMapColor()).pushReaction(PushReaction.DESTROY), setType);
    }

    private static Block sign(Block block, WoodType woodType) {
        return new DreamStandingSignBlock(woodType, signProperties(block.defaultMapColor()));
    }

    private static Block wallSign(Block signBlock, WoodType woodType) {
        return new DreamWallSignBlock(woodType, copy(signBlock).dropsLike(signBlock));
    }

    private static Block hangingSign(Block block, WoodType woodType) {
        return new DreamCeilingHangingSignBlock(woodType, signProperties(block.defaultMapColor()));
    }

    private static Block wallHangingSign(Block hangingSignBlock, WoodType woodType) {
        return new DreamWallHangingSignBlock(woodType, copy(hangingSignBlock).dropsLike(hangingSignBlock));
    }

    private static Block wall(Block block) {
        return new WallBlock(copy(block).forceSolidOn());
    }

    private static Block leaves() {
        return new DreamLeavesBlock(leafProperties());
    }

    private static Block sapling(AbstractTreeGrower grower) {
        return new SaplingBlock(grower, BlockBehaviour.Properties.of()
                .mapColor(MapColor.PLANT)
                .sound(SoundType.GRASS)
                .randomTicks()
                .noCollission()
                .instabreak()
                .pushReaction(PushReaction.DESTROY)
        );
    }

    private static Block shrub(AbstractTreeGrower grower) {
        return new ShrubBlock(grower, BlockBehaviour.Properties.of()
                .mapColor(MapColor.PLANT)
                .sound(SoundType.AZALEA)
                .noOcclusion()
                .instabreak()
                .forceSolidOff()
                .pushReaction(PushReaction.DESTROY)
        );
    }

    private static Block plant() {
        return new DreamPlantBlock(grassProperties());
    }

    private static Block doublePlant() {
        return new DreamTallPlantBlock(grassProperties());
    }

    private static Block flower() {
        return new DreamFlowerBlock(DreamEffects.DREAMING, 5, flowerProperties());
    }

    private static Block tallFlower() {
        return new DreamTallFlowerBlock(flowerProperties());
    }

    private static Block mushroom(ResourceKey<ConfiguredFeature<?, ?>> feature, MapColor mapColor) {
        return new MushroomBlock(feature, BlockBehaviour.Properties.of()
                .mapColor(mapColor)
                .sound(SoundType.GRASS)
                .randomTicks()
                .instabreak()
                .noCollission()
                .hasPostProcess(DreamBlocks::always)
                .pushReaction(PushReaction.DESTROY)
        );
    }

    private static Block mushroomBlock(MapColor mapColor) {
        return new HugeMushroomBlock(BlockBehaviour.Properties.of()
                .mapColor(mapColor)
                .sound(SoundType.WOOD)
                .strength(0.2F)
                .ignitedByLava()
                .instrument(NoteBlockInstrument.BASS)
        );
    }

    private static Block potted(Block block) {
        return new FlowerPotBlock(
                block,
                BlockBehaviour.Properties.of()
                        .instabreak()
                        .noOcclusion()
                        .pushReaction(PushReaction.DESTROY)
        );
    }

    private static BlockBehaviour.Properties copy(Block block) {
        return BlockBehaviour.Properties.copy(block);
    }

    private static BlockBehaviour.Properties waterProperties() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.WATER)
                .sound(SoundType.EMPTY)
                .strength(100.0F)
                .replaceable()
                .noCollission()
                .noLootTable()
                .liquid()
                .pushReaction(PushReaction.DESTROY);
    }

    private static BlockBehaviour.Properties leafProperties() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.PLANT)
                .sound(SoundType.GRASS)
                .strength(0.2F)
                .ignitedByLava()
                .randomTicks()
                .noOcclusion()
                .isValidSpawn(DreamBlocks::ocelotOrParrot)
                .isViewBlocking(DreamBlocks::never)
                .isSuffocating(DreamBlocks::never)
                .isRedstoneConductor(DreamBlocks::never)
                .pushReaction(PushReaction.DESTROY);
    }

    private static BlockBehaviour.Properties logProperties(MapColor yColor, MapColor xzColor) {
        return BlockBehaviour.Properties.of()
                .mapColor(state -> state.getValue(RotatedPillarBlock.AXIS) == Direction.Axis.Y ? yColor : xzColor)
                .sound(SoundType.WOOD)
                .strength(2.0F)
                .ignitedByLava()
                .instrument(NoteBlockInstrument.BASS);
    }

    private static BlockBehaviour.Properties buttonProperties() {
        return BlockBehaviour.Properties.of()
                .strength(0.5F)
                .noCollission()
                .pushReaction(PushReaction.DESTROY);
    }

    private static BlockBehaviour.Properties pressurePlateProperties(MapColor mapColor) {
        return BlockBehaviour.Properties.of()
                .mapColor(mapColor)
                .strength(0.5F)
                .noCollission()
                .forceSolidOn()
                .pushReaction(PushReaction.DESTROY);
    }

    private static BlockBehaviour.Properties doorProperties(MapColor mapColor) {
        return BlockBehaviour.Properties.of()
                .mapColor(mapColor)
                .strength(3.0F)
                .noOcclusion()
                .ignitedByLava()
                .instrument(NoteBlockInstrument.BASS);
    }

    private static BlockBehaviour.Properties signProperties(MapColor mapColor) {
        return BlockBehaviour.Properties.of()
                .mapColor(mapColor)
                .strength(1.0F)
                .noCollission()
                .forceSolidOn()
                .ignitedByLava()
                .instrument(NoteBlockInstrument.BASS);
    }

    private static BlockBehaviour.Properties grassProperties() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.GRASS)
                .sound(SoundType.GRASS)
                .instabreak()
                .ignitedByLava()
                .replaceable()
                .noCollission()
                .offsetType(BlockBehaviour.OffsetType.XYZ)
                .pushReaction(PushReaction.DESTROY);
    }

    private static BlockBehaviour.Properties flowerProperties() {
        return flowerProperties(true);
    }

    private static BlockBehaviour.Properties flowerProperties(boolean hasOffset) {
        BlockBehaviour.Properties properties = BlockBehaviour.Properties.of()
                .mapColor(MapColor.PLANT)
                .sound(SoundType.GRASS)
                .instabreak()
                .noCollission()
                .pushReaction(PushReaction.DESTROY);
        if (hasOffset) {
            properties.offsetType(BlockBehaviour.OffsetType.XZ);
        }

        return properties;
    }

    private static Boolean ocelotOrParrot(BlockState state, BlockGetter getter, BlockPos pos, EntityType<?> entityType) {
        return entityType == EntityType.OCELOT || entityType == EntityType.PARROT;
    }

    private static Boolean never(BlockState state, BlockGetter getter, BlockPos pos, EntityType<?> entityType) {
        return false;
    }

    private static boolean never(BlockState state, BlockGetter blockGetter, BlockPos pos) {
        return false;
    }

    private static boolean always(BlockState state, BlockGetter blockGetter, BlockPos pos) {
        return true;
    }

}