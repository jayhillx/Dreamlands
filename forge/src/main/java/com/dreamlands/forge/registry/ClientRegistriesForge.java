/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.forge.registry;

import com.dreamlands.Dreamlands;
import com.dreamlands.core.init.*;
import com.dreamlands.platform.event.EventHandler;
import com.dreamlands.platform.event.client.*;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Dreamlands.modId, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientRegistriesForge {

    @SubscribeEvent
    public static void registerEntityModels(EntityRenderersEvent.RegisterLayerDefinitions event) {
        DreamEntityTypes.registerEntityModels(new EntityModelRegistryEvent((layer, provider) -> {
            event.registerLayerDefinition(layer, provider::create);
        }));
    }

    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        DreamEntityTypes.registerEntityRenderers(new EntityRendererRegistryEvent(event::registerEntityRenderer));
    }

    @SubscribeEvent
    public static void registerBlockColors(RegisterColorHandlersEvent.Block event) {
        EventHandler.post(new BlockColorRegistryEvent(event::register));
    }

    @SubscribeEvent
    public static void registerItemColors(RegisterColorHandlersEvent.Item event) {
        EventHandler.post(new ItemColorRegistryEvent(event::register));
    }

    @SubscribeEvent
    public static void registerParticleTypes(RegisterParticleProvidersEvent event) {
        EventHandler.post(new ParticleTypeRegistryEvent((type, registration) -> {
            event.registerSpriteSet((ParticleType<ParticleOptions>) type, ((ParticleTypeRegistryEvent.SpriteParticleRegistration<ParticleOptions>) registration)::create);
        }));
    }

}