package com.dreamlands.fabric.mixin.override;

import com.dreamlands.util.PlatformHooks;
import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

import java.nio.file.Path;

@Mixin(value = PlatformHooks.class, remap = false)
public abstract class PlatformHooksMixins {

    @Overwrite
    public static boolean isClient() {
        return FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT;
    }

    @Overwrite
    public static boolean isDedicatedServer() {
        return FabricLoader.getInstance().getEnvironmentType() == EnvType.SERVER;
    }

    @Overwrite
    public static boolean isDevEnvironment() {
        return FabricLoader.getInstance().isDevelopmentEnvironment();
    }

    @Overwrite
    public static boolean isModLoaded(String modId) {
        return FabricLoader.getInstance().isModLoaded(modId);
    }

    @Overwrite
    public static Path getModConfigPath(String fileName) {
        return getConfigPath().resolve(fileName);
    }

    @Overwrite
    public static Path getConfigPath() {
        return FabricLoader.getInstance().getConfigDir();
    }
    
}