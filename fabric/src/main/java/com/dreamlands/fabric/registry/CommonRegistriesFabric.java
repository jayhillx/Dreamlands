/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.fabric.registry;

import com.dreamlands.platform.event.EventHandler;
import com.dreamlands.platform.event.entity.EntityAttributeRegistryEvent;
import com.dreamlands.platform.event.entity.EntitySpawnPlacementRegistryEvent;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.world.entity.SpawnPlacements;

public class CommonRegistriesFabric {

    public static void registerEntityAttributes() {
        EventHandler.post(new EntityAttributeRegistryEvent((entity, builder) -> {
            FabricDefaultAttributeRegistry.register(entity, builder.get());
        }));
    }

    public static void registerEntitySpawnPlacements() {
        EventHandler.post(new EntitySpawnPlacementRegistryEvent(SpawnPlacements::register));
    }

}