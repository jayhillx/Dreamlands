/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.forge.registry;

import com.dreamlands.Dreamlands;
import com.dreamlands.platform.event.*;
import com.dreamlands.platform.event.TickEvent.*;
import com.dreamlands.platform.event.entity.*;
import com.dreamlands.platform.event.player.*;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.MobEffectEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Dreamlands.modId, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class EventRegistriesForge {

    @SubscribeEvent
    public static void onLevelTick(TickEvent.LevelTickEvent event) {
        EventHandler.post(new LevelTickEvent(event.phase == TickEvent.Phase.START ? Phase.START : Phase.END, event.level, event::haveTime));
    }

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        EventHandler.post(new ServerTickEvent(event.phase == TickEvent.Phase.START ? Phase.START : Phase.END, event.getServer(), event::haveTime));
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        EventHandler.post(new PlayerTickEvent(event.phase == TickEvent.Phase.START ? Phase.START : Phase.END, event.player));
    }

    @SubscribeEvent
    public static void onPlayerChangedDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        EventHandler.post(new PlayerChangedDimensionEvent(event.getEntity(), event.getFrom(), event.getTo()));
    }

    @SubscribeEvent
    public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        EventHandler.post(new PlayerLoggedInEvent(event.getEntity()));
    }

    @SubscribeEvent
    public static void onPlayerLoggedOut(PlayerEvent.PlayerLoggedOutEvent event) {
        EventHandler.post(new PlayerLoggedOutEvent(event.getEntity()));
    }

    @SubscribeEvent
    public static void onPlayerRespawn(PlayerEvent.PlayerRespawnEvent event) {
        EventHandler.post(new PlayerRespawnEvent(event.getEntity(), event.isEndConquered()));
    }

    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event) {
        EventHandler.post(new PlayerCloneEvent(event.getOriginal(), event.getEntity(), event.isWasDeath()));
    }

    @SubscribeEvent
    public static void onPlayerSleepInBed(net.minecraftforge.event.entity.player.PlayerSleepInBedEvent event) {
        EventHandler.post(new PlayerSleepInBedEvent(event.getEntity(), event.getOptionalPos()));
    }

    @SubscribeEvent
    public static void onPlayerWakeUp(net.minecraftforge.event.entity.player.PlayerWakeUpEvent event) {
        EventHandler.post(new PlayerWakeUpEvent(event.getEntity(), event.wakeImmediately(), event.updateLevel()));
    }

    @SubscribeEvent
    public static void onLivingDamage(net.minecraftforge.event.entity.living.LivingDamageEvent event) {
        LivingDamageEvent commonEvent = new LivingDamageEvent(event.getEntity(), event.getSource(), event.getAmount());
        EventHandler.post(commonEvent);

        if (commonEvent.isCanceled()) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onLivingDeath(net.minecraftforge.event.entity.living.LivingDeathEvent event) {
        LivingDeathEvent commonEvent = new LivingDeathEvent(event.getEntity(), event.getSource());
        EventHandler.post(commonEvent);

        if (commonEvent.isCanceled()) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onEffectAdded(MobEffectEvent.Added event) {
        EventHandler.post(new EntityEffectEvent.Added(event.getEntity(), event.getOldEffectInstance(), event.getEffectInstance(), event.getEffectSource()));
    }

    @SubscribeEvent
    public static void onEffectExpired(MobEffectEvent.Expired event) {
        EventHandler.post(new EntityEffectEvent.Expired(event.getEntity(), event.getEffectInstance()));
    }

    @SubscribeEvent
    public static void onEffectRemoved(MobEffectEvent.Remove event) {
        EventHandler.post(new EntityEffectEvent.Removed(event.getEntity(), event.getEffectInstance()));
    }

    @Mod.EventBusSubscriber(modid = Dreamlands.modId, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
    public static class Client {

        @SubscribeEvent
        public static void onClientTick(TickEvent.ClientTickEvent event) {
            EventHandler.post(new ClientTickEvent(event.phase == TickEvent.Phase.START ? Phase.START : Phase.END));
        }
    }

}