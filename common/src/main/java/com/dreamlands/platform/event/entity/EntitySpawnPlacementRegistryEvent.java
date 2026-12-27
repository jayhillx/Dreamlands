/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.platform.event.entity;

import com.dreamlands.platform.event.Event;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.levelgen.Heightmap;

public class EntitySpawnPlacementRegistryEvent extends Event {
    private final Registry registry;

    public EntitySpawnPlacementRegistryEvent(Registry registry) {
        this.registry = registry;
    }

    public <T extends Mob> void accept(EntityType<T> entity, SpawnPlacements.Type placementType, Heightmap.Types heightmap, SpawnPlacements.SpawnPredicate<T> predicate) {
        this.registry.accept(entity, placementType, heightmap, predicate);
    }

    @FunctionalInterface
    public interface Registry {
        <T extends Mob> void accept(EntityType<T> entity, SpawnPlacements.Type placementType, Heightmap.Types heightmap, SpawnPlacements.SpawnPredicate<T> predicate);
    }

}