/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.platform.event.player;

import net.minecraft.world.entity.player.Player;

public class PlayerRespawnEvent extends PlayerEvent {
    private final boolean endConquered;

    public PlayerRespawnEvent(Player player, boolean endConquered) {
        super(player);
        this.endConquered = endConquered;
    }

    public boolean isEndConquered() {
        return this.endConquered;
    }

}