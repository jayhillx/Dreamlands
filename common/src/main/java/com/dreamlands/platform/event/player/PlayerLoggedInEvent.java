/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.platform.event.player;

import net.minecraft.world.entity.player.Player;

public class PlayerLoggedInEvent extends PlayerEvent {

    public PlayerLoggedInEvent(Player player) {
        super(player);
    }

}