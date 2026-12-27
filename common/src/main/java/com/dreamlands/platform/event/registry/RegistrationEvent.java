/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.platform.event.registry;

import com.dreamlands.platform.event.Event;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;

import java.util.function.BiConsumer;
import java.util.function.Supplier;

public class RegistrationEvent extends Event {
    private final ResourceKey<? extends Registry<?>> registryKey;
    private final BiConsumer<ResourceLocation, Supplier<?>> registry;

    public RegistrationEvent(ResourceKey<? extends Registry<?>> registryKey, BiConsumer<ResourceLocation, Supplier<?>> registry) {
        this.registryKey = registryKey;
        this.registry = registry;
    }

    public <T> void accept(ResourceKey<? extends Registry<T>> registryKey, ResourceLocation name, Supplier<T> entry) {
        if (this.registryKey.equals(registryKey)) {
            this.registry.accept(name, entry);
        }
    }

}