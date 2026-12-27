/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.util;

import net.minecraft.util.StringRepresentable;

import java.util.function.IntFunction;

public interface IdRepresentable extends StringRepresentable {

    /**
     * Define the id of an enum entry.
     * <p>
     * Essentially the only solution I could think of to fill in the int to have reusable methods for data serializers.
     * <p>
     * Used for providing an id needed for both IntFunction (via {@link DataSerializerHelper#createLookup(Class)})
     * and EntityDataSerializer (via {@link DataSerializerHelper#createSerializer(IntFunction)}).
     */
    int id();

}