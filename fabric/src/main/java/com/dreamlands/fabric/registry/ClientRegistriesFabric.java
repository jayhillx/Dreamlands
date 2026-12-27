/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.fabric.registry;

import com.dreamlands.platform.event.EventHandler;
import com.dreamlands.platform.event.client.*;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;

@Environment(EnvType.CLIENT)
public class ClientRegistriesFabric {

    public static void registerEntityModels() {
        EventHandler.post(new EntityModelRegistryEvent((layer, provider) -> {
            EntityModelLayerRegistry.registerModelLayer(layer, provider::create);
        }));
    }

    public static void registerEntityRenderers() {
        EventHandler.post(new EntityRendererRegistryEvent(EntityRendererRegistry::register));
    }

    public static void registerBlockRenderLayers() {
        EventHandler.post(new BlockRenderLayerRegistryEvent(BlockRenderLayerMap.INSTANCE::putBlock));
    }

    public static void registerBlockColors() {
        EventHandler.post(new BlockColorRegistryEvent(ColorProviderRegistry.BLOCK::register));
    }

    public static void registerItemColors() {
        EventHandler.post(new ItemColorRegistryEvent(ColorProviderRegistry.ITEM::register));
    }

    public static void registerParticleTypes() {
        EventHandler.post(new ParticleTypeRegistryEvent((type, registration) -> {
            ParticleFactoryRegistry.getInstance().register((ParticleType<ParticleOptions>) type, ((ParticleTypeRegistryEvent.SpriteParticleRegistration<ParticleOptions>) registration)::create);
        }));
    }

}