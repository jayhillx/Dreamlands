/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.core.registry;

import com.google.common.collect.Sets;
import com.mojang.datafixers.types.Type;
import com.dreamlands.platform.event.EventHandler;
import com.dreamlands.platform.event.EventListener;
import com.dreamlands.platform.event.registry.RegistrationEvent;
import net.minecraft.Util;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.datafix.fixes.References;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.*;
import java.util.function.Supplier;

/**
 * This is essentially my own version of forge's DeferredRegistry & RegistryEntrys.
 *
 * @param <T> The type of registration this will belong to. i.e. {@link Block}.
 */
public class Registration<T> implements EventListener<RegistrationEvent> {
    private static final List<Registration<?>> REGISTRATIONS = new ArrayList<>();
    private final ResourceKey<? extends Registry<T>> registryKey;
    protected final String modId;

    private final Map<ResourceLocation, RegistryEntry<? extends T>> entries = new LinkedHashMap<>();

    private Registration(ResourceKey<? extends Registry<T>> registryKey, String modId) {
        REGISTRATIONS.add(this);
        this.registryKey = registryKey;
        this.modId = modId;
    }

    public ResourceKey<? extends Registry<T>> getRegistryKey() {
        return this.registryKey;
    }

    /**
     * Creates a new registration for entries to be added to and register.
     * <p>
     * Example:
     *
     * <pre>{@code
     *  public static final Registration<Block> BLOCKS = Registration.create(Registries.BLOCK, Mystanica.modId);
     * }</pre>
     *
     * @param registryKey The key this registration belongs under. (i.e. {@link Registries#BLOCK})
     * @param modId The id this registration belongs to.
     * @return A new registration.
     */
    public static <T> Registration<T> create(ResourceKey<? extends Registry<T>> registryKey, String modId) {
        return new Registration<>(registryKey, modId);
    }

    public static List<Registration<?>> getRegistrations() {
        return Collections.unmodifiableList(REGISTRATIONS);
    }

    /**
     * Initializes this registration, similar to the same way forge does it with their IEventBus.
     * <p>
     * If this is not called in {@code Main.init()}, everything in this registration will not be registered.
     * <p>
     * Example:
     *
     * <pre>{@code
     *  public static void init() {
     *      MystanicaBlocks.BLOCKS.register();
     *  }
     * }</pre>
     */
    public Registration<T> register() {
        EventHandler.addListener(this);
        return this;
    }

    /**
     * This registers the entry under a provided registry, being {@link T}.
     *
     * <pre>{@code
     *  public static final RegistryEntry<Block> STRAWBERRY_PLANKS = BLOCKS.register("strawberry_planks", () -> planks(MapColor.COLOR_PINK));
     * }</pre>
     *
     * @param name The name of what the registry entry will be.
     * @param supplier A supplier of the object that will be registered.
     * @param <E> The type of object being registered. (i.e. {@link Block})
     * @return The RegistryEntry for the object being registered.
     */
    public <E extends T> RegistryEntry<E> register(String name, Supplier<? extends E> supplier) {
        ResourceLocation id = ResourceLocation.tryBuild(this.modId, name);
        if (this.entries.containsKey(id)) {
            throw new IllegalStateException("Duplicate registration: " + id);
        }

        RegistryEntry<E> entry = new RegistryEntry<>(id, supplier);
        this.entries.put(id, entry);
        return entry;
    }

    public Map<ResourceLocation, RegistryEntry<? extends T>> getEntries() {
        return Collections.unmodifiableMap(this.entries);
    }

    @Override
    public void accept(RegistrationEvent event) {
        this.entries.values().forEach((entry) -> {
            event.accept(this.registryKey, entry.getId(), entry::get);
        });
    }

    public static class Blocks extends Registration<Block> {
        protected final Items ITEMS;

        public Blocks(String modId, Items itemRegistration) {
            super(Registries.BLOCK, modId);
            this.ITEMS = itemRegistration;
        }
    }

    public static class BlockEntityTypes extends Registration<BlockEntityType<?>> {

        public BlockEntityTypes(String modId) {
            super(Registries.BLOCK_ENTITY_TYPE, modId);
        }

        /**
         * Registers a block entity type with blocks from external entries rather than being hardcoded.
         *
         * @param blocks A supplier of the blocks this block entity type will use. Of {@link List} or {@link Set}.
         */
        public <T extends BlockEntity> RegistryEntry<BlockEntityType<T>> register(String name, BlockEntityType.BlockEntitySupplier<? extends T> factory, Supplier<Set<Block>> blocks) {
            return this.register(name, () -> new BlockEntityType<>(factory, blocks.get(), type(name)));
        }

        /**
         * Registers a block entity type for all registered blocks under the given block class.
         *
         * @param blockClass The class used to determine which blocks are supported.
         */
        public <T extends BlockEntity> RegistryEntry<BlockEntityType<T>> register(String name, BlockEntityType.BlockEntitySupplier<? extends T> factory, Class<? extends Block> blockClass) {
            return this.register(name, () -> new BlockEntityType<>(factory, Sets.newHashSet(collectBlocks(blockClass)), type(name)));
        }

        /**
         * Collects all registered blocks that are instances of the specified class.
         *
         * @param blockClass The class used to filter registered blocks.
         */
        private static Block[] collectBlocks(Class<? extends Block> blockClass) {
            return BuiltInRegistries.BLOCK.stream().filter(blockClass::isInstance).toArray(Block[]::new);
        }

        private static Type<?> type(String name) {
            return Util.fetchChoiceType(References.BLOCK_ENTITY, name);
        }
    }

    public static class EntityTypes extends Registration<EntityType<?>> {

        public EntityTypes(String modId) {
            super(Registries.ENTITY_TYPE, modId);
        }

        public <T extends Entity> RegistryEntry<EntityType<T>> registerBoat(String name, EntityType.EntityFactory<T> factory) {
            return this.register(name, () -> EntityType.Builder.of(factory, MobCategory.MISC).sized(1.375F, 0.5625F).clientTrackingRange(10).build(this.modId + ":" + name));
        }
    }

    public static class Items extends Registration<Item> {

        public Items(String modId) {
            super(Registries.ITEM, modId);
        }
    }

}