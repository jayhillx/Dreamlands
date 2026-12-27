package com.dreamlands.forge.mixin.override;

import com.dreamlands.util.PlatformHooks;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.fml.loading.FMLPaths;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

import java.nio.file.Path;

@Mixin(value = PlatformHooks.class, remap = false)
public abstract class PlatformHooksMixins {

    @Overwrite
    public static boolean isClient() {
        return FMLEnvironment.dist.isClient();
    }

    @Overwrite
    public static boolean isDedicatedServer() {
        return FMLEnvironment.dist.isDedicatedServer();
    }

    @Overwrite
    public static boolean isDevEnvironment() {
        return !FMLEnvironment.production;
    }

    @Overwrite
    public static boolean isModLoaded(String modId) {
        return ModList.get().isLoaded(modId);
    }

    @Overwrite
    public static Path getModConfigPath(String fileName) {
        return getConfigPath().resolve(fileName);
    }

    @Overwrite
    public static Path getConfigPath() {
        return FMLPaths.CONFIGDIR.get();
    }

}