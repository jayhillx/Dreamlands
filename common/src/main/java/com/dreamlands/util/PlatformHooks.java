/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.util;

import java.nio.file.Path;

public final class PlatformHooks {

    public static boolean isClient() {
        return false;
    }

    public static boolean isDedicatedServer() {
        return false;
    }

    public static boolean isDevEnvironment() {
        return false;
    }

    public static boolean isModLoaded(String modId) {
        return false;
    }

    public static Path getModConfigPath(String fileName) {
        throw new UnsupportedOperationException();
    }

    public static Path getConfigPath() {
        throw new UnsupportedOperationException();
    }

}