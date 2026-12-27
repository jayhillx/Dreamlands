package com.dreamlands.common.event;

import com.dreamlands.common.data.level.DreamlandsPlayerEntry;
import com.dreamlands.common.entity.misc.SleepingPlayer;
import com.dreamlands.core.init.DreamCriteriaTriggers;
import com.dreamlands.core.init.DreamDimensions;
import com.dreamlands.core.init.DreamEffects;
import com.dreamlands.platform.event.EventHandler;
import com.dreamlands.platform.event.TickEvent;
import com.dreamlands.platform.event.entity.LivingDamageEvent;
import com.dreamlands.platform.event.entity.LivingDeathEvent;
import com.dreamlands.platform.event.player.PlayerChangedDimensionEvent;
import com.dreamlands.platform.event.player.PlayerLoggedInEvent;
import com.dreamlands.platform.event.player.PlayerLoggedOutEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import static com.dreamlands.common.data.level.DreamlandsSavedData.getPlayerEntry;
import static com.dreamlands.common.event.util.SleepingPlayerEntityUtils.*;

/**
 * events for handling the sleeping player entity.
 */
public class SleepingPlayerEntityEvents {

    public static void registerAll() {
        EventHandler.addListener(SleepingPlayerEntityEvents::onPlayerSleepInBed);
        EventHandler.addListener(SleepingPlayerEntityEvents::onPlayerChangedDimension);
        EventHandler.addListener(SleepingPlayerEntityEvents::onSleepingPlayerHurt);
        EventHandler.addListener(SleepingPlayerEntityEvents::onSleepingPlayerDeath);
        EventHandler.addListener(SleepingPlayerEntityEvents::onPlayerLoggedOut);
        EventHandler.addListener(SleepingPlayerEntityEvents::onPlayerLoggedIn);
    }

    public static void onPlayerSleepInBed(TickEvent.PlayerTickEvent event) {
        Player player = event.player;
        if (player.level().isClientSide()) return;

        if (player.isSleepingLongEnough() && player.hasEffect(DreamEffects.SLEEPY.get())) {
            if (player.getServer() != null && player.level().dimension() == Level.OVERWORLD) {
                ServerLevel dreamland = player.getServer().getLevel(DreamDimensions.DREAMLAND);

                if (dreamland != null) {
                    sendToDimension(player, dreamland);
                }
            }
        }
    }

    public static void onPlayerChangedDimension(PlayerChangedDimensionEvent event) {
        Player player = event.getEntity();
        if (player.isCreative() || player.isSpectator()) return; /// ignore if player is in creative or a spectator.

        if (player.getServer() != null) {
            ServerLevel overworld = player.getServer().overworld();
            boolean toDreamland = event.getFrom() == Level.OVERWORLD && event.getTo() == DreamDimensions.DREAMLAND;
            boolean toOverworld = event.getFrom() == DreamDimensions.DREAMLAND && event.getTo() == Level.OVERWORLD;

            if (toDreamland) {
                createPlayersSleepingPlayer(overworld, player);
                player.removeEffect(DreamEffects.SLEEPY.get());

                getPlayerEntry(overworld, player.getUUID()).flatMap(DreamlandsPlayerEntry::getDreamingPlayerData).ifPresent((dreamingData) -> {
                    int duration = 12000;

                    if (dreamingData.getSleepingPos() != null) {
                        duration = -1;
                    }

                    player.forceAddEffect(new MobEffectInstance(DreamEffects.DREAMING.get(), duration, 0, false, false, false), player);
                });
            }

            if (toOverworld) {
                removePlayersSleepingPlayer(overworld, player);
                player.removeEffect(DreamEffects.DREAMING.get());
            }
        }
    }

    public static void onSleepingPlayerHurt(LivingDamageEvent event) {
        if (event.getEntity() instanceof SleepingPlayer sleepingPlayer) {
            sleepingPlayer.getActualPlayer().ifPresent((player) -> {
                if (player.getServer() != null) {
                    player.hurt(event.getSource(), event.getAmount());

                    if (player.level().dimension() == Level.OVERWORLD) {
                        return;
                    }

                    /// eventually add some feature so they will be stuck in the dream while they die.
                    if (player.level().getRandom().nextFloat() < 0.5F || event.getSource().is(DamageTypes.EXPLOSION)) {
                        DreamCriteriaTriggers.WOKEN_UP_FROM_SLEEP.trigger((ServerPlayer)player);
                        sendToDimension(player, player.getServer().overworld()); /// 50% chance of waking the player up from the dream.
                    }
                }
            });
        }
    }

    public static void onSleepingPlayerDeath(LivingDeathEvent event) {
        if (event.getEntity() instanceof SleepingPlayer sleepingPlayer) {
            sleepingPlayer.getActualPlayer().ifPresent((player) -> {
                ///player.getPersistentData().putBoolean("DiedWhileSleeping", true);
                player.die(event.getSource());
                player.setHealth(0.0F);
            });
        }
    }

    public static void onPlayerLoggedOut(PlayerLoggedOutEvent event) {
        Player player = event.getEntity();

        if (player.getServer() != null) {
            unloadSleepingPlayer(player.getServer().overworld(), player);
        }
    }

    public static void onPlayerLoggedIn(PlayerLoggedInEvent event) {
        Player player = event.getEntity();

        if (player.getServer() != null) {
            reloadSleepingPlayer(player.getServer().overworld(), player);
        }
    }

}