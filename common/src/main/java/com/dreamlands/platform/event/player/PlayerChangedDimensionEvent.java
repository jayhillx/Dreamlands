/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.platform.event.player;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class PlayerChangedDimensionEvent extends PlayerEvent {
    private final ResourceKey<Level> from;
    private final ResourceKey<Level> to;

    public PlayerChangedDimensionEvent(Player player, ResourceKey<Level> from, ResourceKey<Level> to) {
        super(player);
        this.from = from;
        this.to = to;
    }

    public ResourceKey<Level> getFrom() {
        return this.from;
    }

    public ResourceKey<Level> getTo() {
        return this.to;
    }

}