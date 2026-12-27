/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.platform.event.player;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class ItemCraftedEvent extends PlayerEvent {
    @NotNull
    private final ItemStack crafting;
    private final Container craftMatrix;

    public ItemCraftedEvent(Player player, @NotNull ItemStack crafting, Container craftMatrix) {
        super(player);
        this.crafting = crafting;
        this.craftMatrix = craftMatrix;
    }

    @NotNull
    public ItemStack getCrafting() {
        return this.crafting;
    }

    public Container getInventory() {
        return this.craftMatrix;
    }
    
}