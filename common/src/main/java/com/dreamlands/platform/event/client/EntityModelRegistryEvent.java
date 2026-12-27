/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.platform.event.client;

import com.dreamlands.client.entity.renderer.layer.ModelLayerProvider;
import com.dreamlands.platform.event.Event;
import net.minecraft.client.model.geom.ModelLayerLocation;

import java.util.function.BiConsumer;

public class EntityModelRegistryEvent extends Event {
    private final BiConsumer<ModelLayerLocation, ModelLayerProvider> registry;

    public EntityModelRegistryEvent(BiConsumer<ModelLayerLocation, ModelLayerProvider> registry) {
        this.registry = registry;
    }

    public void accept(ModelLayerLocation layer, ModelLayerProvider definition) {
        this.registry.accept(layer, definition);
    }

}