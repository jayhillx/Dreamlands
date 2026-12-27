package com.dreamlands.common.data.level;

import com.dreamlands.common.data.level.player.DreamingPlayerData;
import com.dreamlands.common.data.level.player.SleepingPlayerData;
import net.minecraft.nbt.CompoundTag;

import java.util.Optional;
import java.util.UUID;

/**
 * the root of the entire tree of dreamlands player data.
 */
public class DreamlandsPlayerEntry {
    private UUID playerId;
    private SleepingPlayerData sleepingData;
    private DreamingPlayerData dreamingData;

    public DreamlandsPlayerEntry(CompoundTag tag) {
        if (tag.contains("PlayerId")) {
            this.playerId = tag.getUUID("PlayerId");
        }

        if (tag.contains("SleepingPlayerData")) {
            this.sleepingData = new SleepingPlayerData(tag.getCompound("SleepingPlayerData"));
        }

        if (tag.contains("DreamingPlayerData")) {
            this.dreamingData = new DreamingPlayerData(tag.getCompound("DreamingPlayerData"));
        }
    }

    public UUID getPlayerId() {
        return this.playerId;
    }

    public void setPlayerId(UUID id) {
        this.playerId = id;
    }

    public Optional<SleepingPlayerData> getSleepingPlayerData() {
        return this.sleepingData != null
                ? Optional.of(this.sleepingData)
                : Optional.empty();
    }

    public void saveSleepingPlayerData(SleepingPlayerData data) {
        this.sleepingData = data;
    }

    public void clearSleepingPlayerData() {
        this.sleepingData = null;
    }

    public Optional<DreamingPlayerData> getDreamingPlayerData() {
        return this.dreamingData != null
                ? Optional.of(this.dreamingData)
                : Optional.empty();
    }

    public void saveDreamingPlayerData(DreamingPlayerData data) {
        this.dreamingData = data;
    }

    public CompoundTag write(CompoundTag tag) {
        if (this.playerId != null) {
            tag.putUUID("PlayerId", this.playerId);
        }

        if (this.sleepingData != null) {
            tag.put("SleepingPlayerData", this.sleepingData.write(new CompoundTag()));
        }

        if (this.dreamingData != null) {
            tag.put("DreamingPlayerData", this.dreamingData.write(new CompoundTag()));
        }

        return tag;
    }

}