/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.util;

/**
 * Temp utils used for dev purposes like debug messages and such.
 */
public class DeveloperUtils {

    public static void debugMessage(Object message) {
        if (PlatformHooks.isDevEnvironment()) {
            System.out.println(message);
        }
    }

}