/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.fabric.registry;

import com.dreamlands.core.registry.Registration;
import com.dreamlands.platform.event.EventHandler;
import com.dreamlands.platform.event.registry.RegistrationEvent;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.Supplier;

public final class RegistrationFabric {

    public static void registerAll() {
        Set<ResourceKey<? extends Registry<?>>> registryKeys = new LinkedHashSet<>();

        for (var registration : Registration.getRegistrations()) {
            registryKeys.add(registration.getRegistryKey());
        }

        for (var registryKey : registryKeys) {
            Registry<?> registry = BuiltInRegistries.REGISTRY.get(registryKey.location());

            EventHandler.post(new RegistrationEvent(registryKey, (id, supplier) -> {
                registerEntry(registry, id, supplier);
            }));
        }
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void registerEntry(Registry<?> registry, ResourceLocation id, Supplier<?> supplier) {
        Registry.register((Registry) registry, id, supplier.get());
    }

}