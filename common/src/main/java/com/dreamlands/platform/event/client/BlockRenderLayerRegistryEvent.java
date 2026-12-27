/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.platform.event.client;

import com.dreamlands.platform.event.Event;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.block.Block;

import java.util.function.BiConsumer;

public class BlockRenderLayerRegistryEvent extends Event {
    private final BiConsumer<Block, RenderType> registry;

    public BlockRenderLayerRegistryEvent(BiConsumer<Block, RenderType> registry) {
        this.registry = registry;
    }

    public void accept(Block block, RenderType layer) {
        this.registry.accept(block, layer);
    }

}