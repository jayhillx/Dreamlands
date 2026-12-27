package com.dreamlands.common.data.level.player;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.world.entity.player.Player;

/**
 * the data of the player when they're in a dream.
 */
public class DreamingPlayerData {
    private BlockPos sleepingPos;

    public DreamingPlayerData(CompoundTag tag) {
        if (tag.contains("SleepingPos")) {
            this.sleepingPos = NbtUtils.readBlockPos(tag.getCompound("SleepingPos"));
        }
    }

    public static DreamingPlayerData create(Player player) {
        DreamingPlayerData dreamingData = new DreamingPlayerData(new CompoundTag());
        return dreamingData;
    }

    public BlockPos getSleepingPos() {
        return this.sleepingPos;
    }

    public void setSleepingPos(BlockPos pos) {
        this.sleepingPos = pos;
    }

    public CompoundTag write(CompoundTag tag) {
        if (this.sleepingPos != null) {
            tag.put("SleepingPos", NbtUtils.writeBlockPos(this.sleepingPos));
        }

        return tag;
    }

}