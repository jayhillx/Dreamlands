package com.dreamlands.client.screen;

import com.dreamlands.core.init.DreamDimensions;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

public class SleepTransitionManager {
    public static boolean active = false;
    public static ResourceKey<Level> currentLevel;
    public static ResourceKey<Level> targetLevel; /// specify the dimension being traveled to.

    public static void start(ResourceKey<Level> current, ResourceKey<Level> target) {
        active = true;
        currentLevel = current;
        targetLevel = target;
    }

    public static void clear() {
        active = false;
        currentLevel = null;
        targetLevel = null;
    }

    public static boolean isEnteringOrLeavingDream() {
        boolean toDreamland = currentLevel == Level.OVERWORLD && targetLevel == DreamDimensions.DREAMLAND;
        boolean toOverworld = currentLevel == DreamDimensions.DREAMLAND && targetLevel == Level.OVERWORLD;
        return active && (toDreamland || toOverworld);
    }

}