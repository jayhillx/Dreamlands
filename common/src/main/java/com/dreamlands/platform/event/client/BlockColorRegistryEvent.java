/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.platform.event.client;

import com.dreamlands.platform.event.Event;
import net.minecraft.client.color.block.BlockColor;
import net.minecraft.world.level.block.Block;

import java.util.function.BiConsumer;

public class BlockColorRegistryEvent extends Event {
    private final BiConsumer<BlockColor, Block[]> registry;

    public BlockColorRegistryEvent(BiConsumer<BlockColor, Block[]> registry) {
        this.registry = registry;
    }

    public void accept(BlockColor color, Block... blocks) {
        this.registry.accept(color, blocks);
    }

}