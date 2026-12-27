/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.util;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

public class WoodTypeHelper {

    /**
     * @param name Should contain the modId. {@code "modId:name"}
     */
    public static WoodType register(String name, BlockSetType type) {
        return register(new ResourceLocation(name), type);
    }

    /**
     * @param name Should contain the resource location. {@code "Main.modLoc("name")}
     */
    public static WoodType register(ResourceLocation name, BlockSetType type) {
        return WoodType.register(new WoodType(name.toString(), type));
    }

}