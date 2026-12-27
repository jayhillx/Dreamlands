/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.platform.event.client;

import com.dreamlands.platform.event.Event;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;

public class EntityRendererRegistryEvent extends Event {
    private final Registry registry;

    public EntityRendererRegistryEvent(Registry registry) {
        this.registry = registry;
    }

    public <T extends Entity> void accept(EntityType<? extends T> entity, EntityRendererProvider<? super T> renderer) {
        this.registry.accept(entity, renderer);
    }

    @FunctionalInterface
    public interface Registry {
        <T extends Entity> void accept(EntityType<? extends T> entity, EntityRendererProvider<? super T> renderer);
    }

}