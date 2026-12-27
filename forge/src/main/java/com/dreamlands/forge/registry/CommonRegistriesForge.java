/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.forge.registry;

import com.dreamlands.Dreamlands;
import com.dreamlands.platform.event.EventHandler;
import com.dreamlands.platform.event.entity.EntityAttributeRegistryEvent;
import com.dreamlands.platform.event.entity.EntitySpawnPlacementRegistryEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Dreamlands.modId, bus = Mod.EventBusSubscriber.Bus.MOD)
public class CommonRegistriesForge {

    @SubscribeEvent
    public static void registerEntityAttributes(EntityAttributeCreationEvent event) {
        EventHandler.post(new EntityAttributeRegistryEvent((entity, builder) -> {
            event.put(entity, builder.get().build());
        }));
    }

    @SubscribeEvent
    public static void registerEntitySpawnPlacements(SpawnPlacementRegisterEvent event) {
        EventHandler.post(new EntitySpawnPlacementRegistryEvent(new EntitySpawnPlacementRegistryEvent.Registry() {
            @Override
            public <T extends Mob> void accept(EntityType<T> entity, SpawnPlacements.Type placementType, Heightmap.Types heightmap, SpawnPlacements.SpawnPredicate<T> predicate) {
                event.register(entity, placementType, heightmap, predicate, SpawnPlacementRegisterEvent.Operation.REPLACE);
            }
        }));
    }

}