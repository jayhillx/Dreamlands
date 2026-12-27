package com.dreamlands.core.init;

import com.dreamlands.Dreamlands;
import com.dreamlands.common.worldgen.feature.*;
import com.dreamlands.common.worldgen.feature.config.*;
import com.dreamlands.common.worldgen.feature.decorator.*;
import com.dreamlands.common.worldgen.feature.misc.*;
import com.dreamlands.common.worldgen.feature.tree.*;
import com.dreamlands.common.worldgen.placement.*;
import com.dreamlands.core.registry.Registration;
import com.dreamlands.core.registry.RegistryEntry;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public class DreamFeatures {
    public static final Registration<Feature<?>> FEATURES = Registration.create(Registries.FEATURE, Dreamlands.modId);
    public static final Registration<TreeDecoratorType<?>> DECORATORS = Registration.create(Registries.TREE_DECORATOR_TYPE, Dreamlands.modId);

    public static final RegistryEntry<DreamTreeFeature> SHRUB = FEATURES.register("shrub", () -> new ShrubFeature(DreamTreeConfiguration.CODEC));
    public static final RegistryEntry<DreamTreeFeature> BUSH = FEATURES.register("bush", () -> new BushFeature(DreamTreeConfiguration.CODEC));
    public static final RegistryEntry<DreamTreeFeature> FLOWERING_BUSH = FEATURES.register("flowering_bush", () -> new FloweringBushFeature(DreamTreeConfiguration.CODEC));
    public static final RegistryEntry<DreamTreeFeature> DREAMY_TREE = FEATURES.register("dreamy_tree", () -> new DreamyTreeFeature(DreamTreeConfiguration.CODEC));
    public static final RegistryEntry<DreamTreeFeature> ASPEN_TREE = FEATURES.register("aspen_tree", () -> new AspenTreeFeature(DreamTreeConfiguration.CODEC));
    public static final RegistryEntry<DreamTreeFeature> EVERGREEN_TREE = FEATURES.register("evergreen_tree", () -> new EvergreenTreeFeature(DreamTreeConfiguration.CODEC));
    public static final RegistryEntry<DreamTreeFeature> ETHEREAL_TREE = FEATURES.register("ethereal_tree", () -> new EtherealTreeFeature(DreamTreeConfiguration.CODEC));
    public static final RegistryEntry<DreamTreeFeature> COTTON_CANDY_TREE = FEATURES.register("cotton_candy_tree", () -> new CottonCandyTreeFeature(DreamTreeConfiguration.CODEC));
    public static final RegistryEntry<DreamTreeFeature> WISTERIA_TREE = FEATURES.register("wisteria_tree", () -> new WisteriaTreeFeature(DreamTreeConfiguration.CODEC));
    public static final RegistryEntry<DreamTreeFeature> MYSTICAL_TREE = FEATURES.register("mystical_tree", () -> new MysticalTreeFeature(DreamTreeConfiguration.CODEC));
    public static final RegistryEntry<MushroomFeature> MUSHROOM = FEATURES.register("mushroom", () -> new MushroomFeature(MushroomConfiguration.CODEC));

    public static final RegistryEntry<Feature<MossPatchConfiguration>> MOSS_PATCH = FEATURES.register("moss_patch", () -> new MossPatchFeature(MossPatchConfiguration.CODEC));

    public static final RegistryEntry<TreeDecoratorType<HangingWisteriaDecorator>> HANGING_WISTERIA = DECORATORS.register("hanging_wisteria", () -> new TreeDecoratorType<>(HangingWisteriaDecorator.CODEC));

    public static class Configured {
        public static ResourceKey<ConfiguredFeature<?, ?>> createKey(String name) {
            return ResourceKey.create(Registries.CONFIGURED_FEATURE, Dreamlands.modLoc(name));
        }

        public static void bootstrap(BootstapContext<ConfiguredFeature<?, ?>> context) {
            DreamTreeFeatures.bootstrap(context);
            DreamVegetationFeatures.bootstrap(context);
        }
    }

    public static class Placed {
        public static ResourceKey<PlacedFeature> createKey(String name) {
            return ResourceKey.create(Registries.PLACED_FEATURE, Dreamlands.modLoc(name));
        }

        public static void bootstrap(BootstapContext<PlacedFeature> context) {
            DreamTreePlacements.bootstrap(context);
            DreamVegetationPlacements.bootstrap(context);
        }
    }
    
}