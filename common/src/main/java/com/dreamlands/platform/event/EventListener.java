/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.platform.event;

import java.io.Serializable;

@FunctionalInterface
public interface EventListener<T extends Event> extends Serializable {
    void accept(T event);
}