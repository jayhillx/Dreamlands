/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.platform.event.player;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;

import java.util.Optional;

public class PlayerSleepInBedEvent extends PlayerEvent {
    private Player.BedSleepingProblem result = null;
    private final Optional<BlockPos> pos;

    public PlayerSleepInBedEvent(Player player, Optional<BlockPos> pos) {
        super(player);
        this.pos = pos;
    }

    public Player.BedSleepingProblem getResultStatus() {
        return this.result;
    }

    public void setResult(Player.BedSleepingProblem result) {
        this.result = result;
    }

    public BlockPos getPos() {
        return this.pos.orElse(null);
    }

    public Optional<BlockPos> getOptionalPos() {
        return this.pos;
    }

}