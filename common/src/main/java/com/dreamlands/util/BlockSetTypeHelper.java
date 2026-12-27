/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.util;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.BlockSetType;

public class BlockSetTypeHelper {

    /**
     * Register a block set type with default sounds.
     *
     * @param name Should contain the modId. {@code "modId:name"}
     */
    public static BlockSetType register(String name) {
        return register(new ResourceLocation(name));
    }

    /**
     * Registers a block set type with default sounds.
     *
     * @param name Of {@code Main.modLoc("name")}
     */
    public static BlockSetType register(ResourceLocation name) {
        return BlockSetType.register(new BlockSetType(name.toString()));
    }

    /**
     * Register a block set type with custom sounds.
     *
     * @param name Should contain the modId. {@code "modId:name"}
     */
    public static BlockSetType register(String name, SoundType soundType, SoundEvent doorClose, SoundEvent doorOpen, SoundEvent trapdoorClose, SoundEvent trapdoorOpen, SoundEvent pressurePlateOff, SoundEvent pressurePlateOn, SoundEvent buttonOff, SoundEvent buttonOn) {
        return register(new ResourceLocation(name), soundType, doorClose, doorOpen, trapdoorClose, trapdoorOpen, pressurePlateOff, pressurePlateOn, buttonOff, buttonOn);
    }

    /**
     * Registers a block set type with custom sounds.
     *
     * @param name Of {@code Main.modLoc("name")}
     */
    public static BlockSetType register(ResourceLocation name, SoundType soundType, SoundEvent doorClose, SoundEvent doorOpen, SoundEvent trapdoorClose, SoundEvent trapdoorOpen, SoundEvent pressurePlateOff, SoundEvent pressurePlateOn, SoundEvent buttonOff, SoundEvent buttonOn) {
        return BlockSetType.register(new BlockSetType(name.toString(), true, soundType, doorClose, doorOpen, trapdoorClose, trapdoorOpen, pressurePlateOff, pressurePlateOn, buttonOff, buttonOn));
    }

}