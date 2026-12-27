package com.dreamlands.common.event;

import com.dreamlands.core.init.DreamDimensions;
import com.dreamlands.core.init.DreamEffects;
import com.dreamlands.platform.event.EventHandler;
import com.dreamlands.platform.event.TickEvent;
import com.dreamlands.platform.event.entity.EntityEffectEvent;
import com.dreamlands.platform.event.player.PlayerCloneEvent;
import com.dreamlands.platform.event.player.PlayerRespawnEvent;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import static com.dreamlands.common.event.util.SleepingPlayerEntityUtils.*;

/**
 * events for a players actively in a dream dimension.
 */
public class DreamingPlayerEvents {

    public static void registerAll() {
        EventHandler.addListener(DreamingPlayerEvents::onEffectExpiry);
        EventHandler.addListener(DreamingPlayerEvents::onEffectRemoved);
        EventHandler.addListener(DreamingPlayerEvents::onPlayerSleeping);
        EventHandler.addListener(DreamingPlayerEvents::onPlayerRespawn);
        EventHandler.addListener(DreamingPlayerEvents::onPlayerClone);
    }

    public static void onEffectExpiry(EntityEffectEvent.Expired event) {
        handleEffectRemoval(event.getEntity(), event.getEffectInstance());
    }

    public static void onEffectRemoved(EntityEffectEvent.Removed event) {
        handleEffectRemoval(event.getEntity(), event.getEffectInstance());
    }

    private static void handleEffectRemoval(LivingEntity entity, MobEffectInstance instance) {
        if (instance != null && instance.getEffect() == DreamEffects.DREAMING.get()) {
            if (entity instanceof ServerPlayer player) {
                if (player.getServer() != null && isDreaming(player)) {
                    sendToDimension(player, player.getServer().overworld());
                }
            }
        }
    }

    public static void onPlayerSleeping(TickEvent.PlayerTickEvent event) {
        Player player = event.player;
        if (player.level().isClientSide()) return;

        if (player.isSleepingLongEnough()) {
            if (player.getServer() != null && isDreaming(player)) {
                sendToDimension(player, player.getServer().overworld());
            }
        }
    }

    public static void onPlayerRespawn(PlayerRespawnEvent event) {
        Player player = event.getEntity();

        if (player.getServer() != null) {
            removePlayersSleepingPlayer(player.getServer().overworld(), player);
        }
    }

    public static void onPlayerClone(PlayerCloneEvent event) {
        if (event.getEntity() instanceof ServerPlayer newPlayer && event.getOriginal() instanceof ServerPlayer oldPlayer) {
            if (!event.isWasDeath()) return;

            if (isDreaming(oldPlayer)) {
                newPlayer.getInventory().replaceWith(oldPlayer.getInventory());
                newPlayer.containerMenu.broadcastChanges();
            }
        }
    }

    public static boolean isDreaming(Player player) {
        ResourceKey<Level> dimension = player.level().dimension();
        return dimension.equals(DreamDimensions.DREAMLAND);
    }

}