/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.util;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.util.ByIdMap;

import java.util.function.IntFunction;

public final class DataSerializerHelper {

    /**
     * Creates a lookup to get an enum value using its ID.
     * <p>
     * Uses {@link ByIdMap} to map each enum value to its corresponding ID.
     *
     * <pre>{@code
     *  public static final IntFunction<AnimalStates> BY_ID = DataSerializerUtils.createLookup(AnimalStates.class);
     * }</pre>
     *
     * @param enumClass The enum class to create the lookup for.
     * @param <T>       The enum type, which should implement {@link IdRepresentable}.
     * @return A function that retrieves an enum constant by its ID.
     */
    public static <T extends Enum<T> & IdRepresentable> IntFunction<T> createLookup(Class<T> enumClass) {
        T[] values = enumClass.getEnumConstants();
        return ByIdMap.continuous(IdRepresentable::id, values, ByIdMap.OutOfBoundsStrategy.ZERO);
    }

    /**
     * Creates a serializer for an enum that uses its ID to write & read it.
     *
     * <pre>{@code
     *  public static final EntityDataSerializer<AnimalStates> STREAM_CODEC = DataSerializerUtils.createSerializer(BY_ID);
     * }</pre>
     *
     * @param byId The lookup used to get an enum value from its ID.
     * @param <T>  The enum type
     * @return A serializer for the enum.
     */
    public static <T extends Enum<T> & IdRepresentable> EntityDataSerializer<T> createSerializer(IntFunction<T> byId) {
        return new EntityDataSerializer<>() {
            @Override
            public void write(FriendlyByteBuf buf, T state) {
                buf.writeVarInt(state.id());
            }

            @Override
            public T read(FriendlyByteBuf buf) {
                return byId.apply(buf.readVarInt());
            }

            @Override
            public T copy(T state) {
                return state;
            }
        };
    }

}