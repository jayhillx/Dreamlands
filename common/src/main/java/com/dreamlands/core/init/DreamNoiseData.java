package com.dreamlands.core.init;

import com.dreamlands.Dreamlands;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.synth.NormalNoise;

public class DreamNoiseData {

    private static ResourceKey<NormalNoise.NoiseParameters> createKey(String path) {
        return ResourceKey.create(Registries.NOISE, Dreamlands.modLoc(path));
    }

    public static void bootstrap(BootstapContext<NormalNoise.NoiseParameters> context) {

    }

    private static void register(BootstapContext<NormalNoise.NoiseParameters> context, ResourceKey<NormalNoise.NoiseParameters> key, int firstOctave, double amplitude, double... octaves) {
        context.register(key, new NormalNoise.NoiseParameters(firstOctave, amplitude, octaves));
    }

}