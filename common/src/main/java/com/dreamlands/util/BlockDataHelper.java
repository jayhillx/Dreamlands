/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.util;

import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ComposterBlock;
import net.minecraft.world.level.block.FireBlock;

import java.util.function.Supplier;

public class BlockDataHelper {

    /**
     * Registers the given {@link Block} to be flammable.
     *
     * @param block         The block that will be flammable.
     * @param encouragement The chance the block will catch on fire.
     * @param flammability  The rate at which the fire will destroy the block.
     */
    public static void registerFlammable(Supplier<Block> block, int encouragement, int flammability) {
        FireBlock fire = (FireBlock) Blocks.FIRE;
        fire.setFlammable(block.get(), encouragement, flammability);
    }

    /**
     * Registers the given {@link Item} to be compostable.
     *
     * @param item   The item being added to {@link ComposterBlock#COMPOSTABLES}.
     * @param chance The chance the item will add to the composters filled level.
     *               A higher value will increase the speed that the item will fill the composter.
     */
    public static void registerCompostable(Supplier<Item> item, float chance) {
        ComposterBlock.COMPOSTABLES.put(item.get(), chance);
    }

    /**
     * Adds the given blocks to {@link AxeItem#STRIPPABLES}.
     */
    public static void registerStrippable(Supplier<Block> log, Supplier<Block> stripped) {
        AxeItem.STRIPPABLES.put(log.get(), stripped.get());
    }

}