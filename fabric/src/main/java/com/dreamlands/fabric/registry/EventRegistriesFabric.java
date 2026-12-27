/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.fabric.registry;

import com.dreamlands.platform.event.EventHandler;
import com.dreamlands.fabric.mixin.*;
import com.dreamlands.platform.event.TickEvent.*;
import com.dreamlands.platform.event.player.*;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.entity.event.v1.EntitySleepEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerEntityWorldChangeEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

public class EventRegistriesFabric {

    public static void onLevelTick() {
        ServerTickEvents.START_WORLD_TICK.register((level) -> {
            EventHandler.post(new LevelTickEvent(Phase.START, level, () -> false));
        });

        ServerTickEvents.END_WORLD_TICK.register((level) -> {
            EventHandler.post(new LevelTickEvent(Phase.END, level, () -> false));
        });
    }

    public static void onServerTick() {
        ServerTickEvents.START_SERVER_TICK.register((server) -> {
            EventHandler.post(new ServerTickEvent(Phase.START, server, () -> false));
        });

        ServerTickEvents.END_SERVER_TICK.register((server) -> {
            EventHandler.post(new ServerTickEvent(Phase.END, server, () -> false));
        });
    }

    /**
     * handled in {@link PlayerTickMixins#onPlayerTickStart(CallbackInfo)}
     * {@link PlayerTickMixins#onPlayerTickEnd(CallbackInfo)}
     */
    public static void onPlayerTick() {
    }

    public static void onPlayerChangedDimension() {
        ServerEntityWorldChangeEvents.AFTER_PLAYER_CHANGE_WORLD.register((player, from, to) -> {
            EventHandler.post(new PlayerChangedDimensionEvent(player, from.dimension(), to.dimension()));
        });
    }

    public static void onPlayerLoggedIn() {
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            EventHandler.post(new PlayerLoggedInEvent(handler.player));
        });
    }

    public static void onPlayerLoggedOut() {
        ServerPlayConnectionEvents.DISCONNECT.register((handler, server) -> {
            EventHandler.post(new PlayerLoggedOutEvent(handler.player));
        });
    }

    public static void onPlayerRespawn() {
        ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, alive) -> {
            EventHandler.post(new PlayerRespawnEvent(newPlayer, false));
        });
    }

    public static void onPlayerClone() {
        ServerPlayerEvents.COPY_FROM.register((oldPlayer, newPlayer, alive) -> {
            EventHandler.post(new PlayerCloneEvent(oldPlayer, newPlayer, !alive));
        });
    }

    public static void onPlayerSleepInBed() {
        EntitySleepEvents.START_SLEEPING.register((entity, pos) -> {
            if (entity instanceof Player player) {
                EventHandler.post(new PlayerSleepInBedEvent(player, Optional.ofNullable(pos)));
            }
        });
    }

    public static void onPlayerWakeUp() {
        EntitySleepEvents.STOP_SLEEPING.register((entity, pos) -> {
            if (entity instanceof Player player) {
                EventHandler.post(new PlayerWakeUpEvent(player, false, false));
            }
        });
    }

    /**
     * handled in {@link LivingDamageMixin#onLivingDamage(DamageSource, float, CallbackInfo)}
     */
    public static void onLivingDamage() {
    }

    /**
     * handled in {@link LivingDeathMixin#onLivingDeath(DamageSource, CallbackInfo)}
     */
    public static void onLivingDeath() {
    }

    /**
     * handled in {@link LivingEntityEffectMixins#onEffectAdded(MobEffectInstance, Entity, CallbackInfoReturnable)}
     */
    public static void onEffectAdded() {
    }

    /**
     * handled in {@link LivingEntityEffectMixins#onEffectRemoved(MobEffectInstance, CallbackInfo)}
     */
    public static void onEffectExpired() {
    }

    /**
     * handled in {@link LivingEntityEffectMixins#onEffectRemoved(MobEffectInstance, CallbackInfo)}
     */
    public static void onEffectRemoved() {
    }

    @Environment(EnvType.CLIENT)
    public static class Client {

        public static void onClientTick() {
            ClientTickEvents.START_CLIENT_TICK.register((minecraft) -> {
                EventHandler.post(new ClientTickEvent(Phase.START));
            });

            ClientTickEvents.END_CLIENT_TICK.register((minecraft) -> {
                EventHandler.post(new ClientTickEvent(Phase.END));
            });
        }
    }

}