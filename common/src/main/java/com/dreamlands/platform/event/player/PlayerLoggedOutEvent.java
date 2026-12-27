/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.platform.event.player;

import net.minecraft.world.entity.player.Player;

public class PlayerLoggedOutEvent extends PlayerEvent {

    public PlayerLoggedOutEvent(Player player) {
        super(player);
    }

}