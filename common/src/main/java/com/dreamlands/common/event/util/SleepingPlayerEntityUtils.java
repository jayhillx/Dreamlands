package com.dreamlands.common.event.util;

import com.dreamlands.common.data.level.DreamlandsPlayerEntry;
import com.dreamlands.common.data.level.DreamlandsSavedData;
import com.dreamlands.common.data.level.player.DreamingPlayerData;
import com.dreamlands.common.data.level.player.SleepingPlayerData;
import com.dreamlands.common.entity.misc.SleepingPlayer;
import com.dreamlands.core.init.DreamCriteriaTriggers;
import com.dreamlands.core.init.DreamDimensions;
import com.dreamlands.core.init.DreamEntityTypes;
import com.dreamlands.network.DreamNetworking;
import com.dreamlands.network.packet.LoadingDreamPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import java.util.Optional;
import java.util.UUID;

import static com.dreamlands.common.data.level.DreamlandsSavedData.getPlayerEntry;

public class SleepingPlayerEntityUtils {

    /**
     * create a sleeping player based from the actual player when they enter a dream.
     * @param player - create the sleeping player from this player.
     */
    public static void createPlayersSleepingPlayer(ServerLevel overworld, Player player) {
        DreamlandsSavedData savedData = DreamlandsSavedData.getData(overworld);

        getPlayerEntry(overworld, player.getUUID()).ifPresent((playerEntry) -> {
            if (playerEntry.getSleepingPlayerData().isEmpty()) {
                playerEntry.saveSleepingPlayerData(SleepingPlayerData.create(player));

                /// spawn the entity after creating the saved data.
                spawnSleepingPlayer(overworld, player, playerEntry.getSleepingPlayerData().get());
            }

            if (playerEntry.getDreamingPlayerData().isEmpty()) {
                playerEntry.saveDreamingPlayerData(DreamingPlayerData.create(player));
            }

            savedData.getPlayers().put(player.getUUID(), playerEntry);
            savedData.setChanged();
        });
    }

    public static void removePlayersSleepingPlayer(ServerLevel overworld, Player player) {
        DreamlandsSavedData savedData = DreamlandsSavedData.getData(overworld);

        getPlayerEntry(overworld, player.getUUID()).ifPresent((playerEntry) -> {
            playerEntry.getSleepingPlayerData().flatMap((sleepingData) -> getSleepingPlayer(overworld, sleepingData.getSleepingPlayersId())).ifPresent((sleepingPlayer) -> {
                if (sleepingPlayer.getSleepingPos().isPresent()) {
                    player.startSleeping(sleepingPlayer.getSleepingPos().get());
                    player.stopSleeping();
                }

                sleepingPlayer.stopSleeping();
                sleepingPlayer.discard();

                playerEntry.clearSleepingPlayerData();
                savedData.setChanged();
            });
        });
    }

    public static void unloadSleepingPlayer(ServerLevel overworld, Player player) {
        getPlayerEntry(overworld, player.getUUID()).flatMap(DreamlandsPlayerEntry::getSleepingPlayerData).ifPresent((sleepingData) -> {
            getSleepingPlayer(overworld, sleepingData.getSleepingPlayersId()).ifPresent((sleepingPlayer) -> {
                sleepingPlayer.remove(Entity.RemovalReason.UNLOADED_WITH_PLAYER);
            });
        });
    }

    public static void reloadSleepingPlayer(ServerLevel overworld, Player player) {
        getPlayerEntry(overworld, player.getUUID()).flatMap(DreamlandsPlayerEntry::getSleepingPlayerData).ifPresent((sleepingData) -> {
            if (getSleepingPlayer(overworld, sleepingData.getSleepingPlayersId()).isEmpty()) {
                spawnSleepingPlayer(overworld, player, sleepingData);
            }
        });
    }

    private static void spawnSleepingPlayer(ServerLevel level, Player player, SleepingPlayerData playerData) {
        SleepingPlayer sleepingPlayer = DreamEntityTypes.SLEEPING_PLAYER.get().create(level);

        if (sleepingPlayer != null) {
            sleepingPlayer.load(playerData.getPlayerData());
            sleepingPlayer.setGameProfile(playerData.getPlayerProfile());
            sleepingPlayer.setUUID(playerData.getSleepingPlayersId());
            sleepingPlayer.setCustomName(player.getName());
            sleepingPlayer.setHealth(player.getHealth());
            sleepingPlayer.copyPosition(player);
            sleepingPlayer.copyInventory(player);

            if (player.getSleepingPos().isPresent()) {
                sleepingPlayer.startSleeping(player.getSleepingPos().get());
            }

            level.addFreshEntity(sleepingPlayer);
        }
    }

    public static Optional<SleepingPlayer> getSleepingPlayer(ServerLevel level, UUID uuid) {
        Entity entity = level.getEntity(uuid);

        return entity instanceof SleepingPlayer sleepingPlayer
                ? Optional.of(sleepingPlayer)
                : Optional.empty();
    }

    public static <T extends LivingEntity> void sendToDimension(T entity, ServerLevel destination) {
        if (entity instanceof ServerPlayer player) {
            if (destination.dimension() == DreamDimensions.DREAMLAND) {
                DreamCriteriaTriggers.ENTER_DREAM.trigger(player);
            }

            /// send packet to client to tell it when to use the dream loading screen.
            if (destination.dimension() == DreamDimensions.DREAMLAND || (destination.dimension() == Level.OVERWORLD && entity.level().dimension() == DreamDimensions.DREAMLAND)) {
                ///DreamNetworking.sendToClient(new LoadingDreamPacket(entity.level().dimension(), destination.dimension()), player);
            }

            ///player.changeDimension(destination, new BedTeleporter());
            player.stopSleepInBed(false, true);
        }
    }

}