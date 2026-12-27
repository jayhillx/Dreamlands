/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.platform.event.player;

import net.minecraft.world.entity.player.Player;

public class PlayerCloneEvent extends PlayerEvent {
    private final Player original;
    private final boolean wasDeath;

    public PlayerCloneEvent(Player original, Player replacement, boolean wasDeath) {
        super(replacement);
        this.original = original;
        this.wasDeath = wasDeath;
    }

    public Player getOriginal() {
        return this.original;
    }

    public boolean isWasDeath() {
        return this.wasDeath;
    }

}