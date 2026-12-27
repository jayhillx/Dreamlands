/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.forge.registry;

import com.dreamlands.Dreamlands;
import com.dreamlands.platform.event.EventHandler;
import com.dreamlands.platform.event.registry.RegistrationEvent;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegisterEvent;

import java.util.function.Supplier;

@Mod.EventBusSubscriber(modid = Dreamlands.modId, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class RegistrationForge {

    @SubscribeEvent
    public static void registerAll(RegisterEvent event) {
        EventHandler.post(new RegistrationEvent(event.getRegistryKey(), (id, supplier) -> {
            registerEntry(event, event.getRegistryKey(), id, supplier);
        }));
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void registerEntry(RegisterEvent event, ResourceKey<? extends Registry<?>> registryKey, ResourceLocation id, Supplier<?> supplier) {
        event.register((ResourceKey) registryKey, id, (Supplier) supplier);
    }

}