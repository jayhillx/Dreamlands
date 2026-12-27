/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.util;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class BoatTypeHelper {
    private static final Map<ResourceLocation, BoatType> BOATS = new HashMap<>();

    /**
     * Registers a new boat type.
     * <p>
     * Each type defines its planks, boat & chest boat, textures, and model layers.
     * Anything that's null will fall back to being normal oak.
     * <p>
     * Example implementation, called in setupCommon in the main class:
     *
     * <pre>{@code
     * public static void registerBoatTypes() {
     *     MystanicaBoatTypes.createBoatType(MysticsBiomes.modLoc("strawberry"), MysticBlocks.STRAWBERRY_PLANKS, MysticItems.STRAWBERRY_BOAT, MysticItems.STRAWBERRY_CHEST_BOAT, false);
     * }
     * }</pre>
     *
     * @param name      The name of the boat. (i.e. {@code mysticsbiomes:strawberry})
     * @param planks    The planks block.
     * @param boat      The boat item
     * @param chestBoat The chest boat item.
     * @param raft      Determines is this boat type is a raft.
     */
    public static synchronized void createBoatType(ResourceLocation name, Supplier<Block> planks, Supplier<Item> boat, Supplier<Item> chestBoat, boolean raft) {
        BOATS.put(name, new BoatType(name, planks, boat, chestBoat, raft));
    }

    public static Map<ResourceLocation, BoatType> getBoats() {
        return BOATS;
    }

    @Nullable
    public static BoatType getType(ResourceLocation name) {
        return BOATS.get(name);
    }

    /**
     * Traditionally this has been hardcoded into the boat entity itself, an example below.
     * This is essentially an evolved version of the below method.
     * <p>
     * Previous method in comparison:
     *
     * <pre>{@code
     * public enum Type {
     *     STRAWBERRY("strawberry", MysticBlocks.STRAWBERRY_PLANKS);
     *
     *     private final String name;
     *     private final Supplier<Block> planks;
     *
     *     Type(String name, Supplier<Block> block) {
     *         this.name = name;
     *         this.planks = block;
     *     }
     * }
     * }</pre>
     */
    public record BoatType(ResourceLocation name, Supplier<Block> planks, Supplier<Item> boat, Supplier<Item> chestBoat, boolean raft) {
        public static final ResourceLocation DEFAULT = new ResourceLocation("oak");

        public ResourceLocation getName() {
            return getOrDefault(this::name, DEFAULT);
        }

        public Item getPlanks() {
            return getOrDefault(this.planks(), Blocks.OAK_PLANKS).asItem();
        }

        public Item getBoat() {
            return getOrDefault(this.boat(), Items.OAK_BOAT);
        }

        public Item getChestBoat() {
            return getOrDefault(this.chestBoat(), Items.OAK_CHEST_BOAT);
        }

        private static <T> T getOrDefault(Supplier<T> supplier, T fallback) {
            return supplier == null ? fallback : supplier.get();
        }

        public ResourceLocation getTexture(boolean chest) {
            return this.getLocation("textures/entity/" + (chest ? "chest_boat/" : "boat/") + this.getName().getPath() + ".png");
        }

        public ModelLayerLocation getModelLayer(boolean chest) {
            return new ModelLayerLocation(this.getLocation((chest ? "chest_boat/" : "boat/") + this.getName().getPath()), "main");
        }

        private ResourceLocation getLocation(String path) {
            return new ResourceLocation(this.getName().getNamespace(), path);
        }
    }

}