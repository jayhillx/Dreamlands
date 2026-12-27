package com.dreamlands;

import com.dreamlands.common.event.DreamingPlayerEvents;
import com.dreamlands.common.event.SleepingPlayerEntityEvents;
import com.dreamlands.core.init.*;
import com.dreamlands.core.other.DreamClient;
import com.dreamlands.core.other.DreamCompat;
import com.dreamlands.core.other.DreamWoodTypes;
import com.dreamlands.platform.event.EventHandler;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

public class Dreamlands {
    public static final String modId = "dreamlands";
    public static final Logger logger = LogManager.getLogger(modId);

    public static ResourceLocation modLoc(String path) {
        return ResourceLocation.tryBuild(modId, path);
    }

    public static void init() {
        DreamBlocks.BLOCKS.register();
        DreamBlockEntityTypes.BLOCK_ENTITIES.register();
        DreamEntityTypes.ENTITIES.register();
        DreamEffects.EFFECTS.register();
        DreamFeatures.FEATURES.register();
        DreamFeatures.DECORATORS.register();
        DreamItems.ITEMS.register();
        DreamParticleTypes.PARTICLES.register();
        DreamCreativeTabs.CREATIVE_TABS.register();
    }

    public static void setupCommon() {
        DreamCompat.registerFlammables();
        DreamCompat.registerCompostables();
        ///DreamCompat.registerStrippables();
        DreamCompat.registerDispenserBehavior();
        DreamCriteriaTriggers.registerCriteriaTriggers();
        DreamEntitySerializers.registerEntitySerializers();

        EventHandler.addListener(DreamEntityTypes::registerEntityAttributes);
        EventHandler.addListener(DreamEntityTypes::registerEntitySpawnPlacements);

        DreamingPlayerEvents.registerAll();
        SleepingPlayerEntityEvents.registerAll();
    }

    public static void setupClient() {
        DreamWoodTypes.registerWoodTypes();
        DreamBlockEntityTypes.registerBlockEntityRenderLayers();

        EventHandler.addListener(DreamClient::registerBlockRenderLayers);
        EventHandler.addListener(DreamClient::registerBlockColors);
        EventHandler.addListener(DreamClient::registerItemColors);
        EventHandler.addListener(DreamEntityTypes::registerEntityModels);
        EventHandler.addListener(DreamEntityTypes::registerEntityRenderers);
        EventHandler.addListener(DreamParticleTypes::registerParticleTypes);
    }

    public static <T> List<T> getEntriesFromRegistry(Registry<T> registry) {
        return registry.stream().filter((entry) -> {
            ResourceLocation key = registry.getKey(entry);
            return key != null && key.getNamespace().equals(modId);
        }).toList();
    }

}