package com.dreamlands.common.worldgen.noise;

import net.minecraft.core.HolderGetter;
import net.minecraft.world.level.levelgen.*;
import net.minecraft.world.level.levelgen.synth.NormalNoise;

/**
 * I don't know what im doing here T-T
 *
 * the terrain essentially is all marbled between two factors
 *      1. NORMAL (normal terrain)
 *      2. SHATTERED (end island bits shattered and broken apart)
 *
 * edges between a biome meeting a shattered section should taper off like a \ /
 *
 * biomes can have nested biomes, like a "woods" and "deep woods" biome.
 *
 * also be able to specify the height of what these nested biomes will be at.
 *      i.e. the deep ethereal forest being set lower than the ethereal forest.
 *
 * specify the size a biome can be.
 */
public class DreamNoiseRouterData extends NoiseRouterData {

    public static NoiseRouter fromOverworld(HolderGetter<DensityFunction> densityFunctions, HolderGetter<NormalNoise.NoiseParameters> noiseParameters) {
        return overworld(densityFunctions, noiseParameters, false, false);
    }

    public static NoiseRouter dreamlands(HolderGetter<DensityFunction> densityFunctions, HolderGetter<NormalNoise.NoiseParameters> noises) {
        DensityFunction zero = DensityFunctions.zero();
        return new NoiseRouter(
                zero, /// barrierNoise
                zero, /// fluidLevelFloodednessNoise
                zero, /// fluidLevelSpreadNoise
                zero, /// lavaNoise
                zero, /// temperature
                zero, /// vegetation
                zero, /// continents
                zero, /// erosion
                zero, /// depth
                zero, /// ridges
                zero, /// initialDensityWithoutJaggedness
                zero, /// finalDensity
                zero, /// veinToggle
                zero, /// veinRidged
                zero  /// veinGap
        );
    }

}