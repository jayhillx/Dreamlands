package com.dreamlands.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.logging.Level;

/**
 * todo: allow players to sleep regardless of time of day when they're in a dream.
 */
@Mixin(ServerPlayer.class)
public class ServerPlayerMixins {

    @Inject(method = "setRespawnPosition", at = @At("HEAD"), cancellable = true)
    private void setBedPosInDream(ResourceKey<Level> dimension, BlockPos pos, float angle, boolean forced, boolean sendMessage, CallbackInfo ci) {
        ///ServerPlayer player = (ServerPlayer)(Object)this;
        ///
        ///if (pos != null && player.getServer() != null && isDreaming(player)) {
        ///    getPlayerEntry(player.getServer().overworld(), player.getUUID()).flatMap(DreamlandsPlayerEntry::getDreamingPlayerData).ifPresent((dreamingData) -> {
        ///        if (!pos.equals(dreamingData.getSleepingPos())) {
        ///            dreamingData.setSleepingPos(pos);
        ///
        ///            player.sendSystemMessage(Component.translatable("message.dreamlands.set_spawn"));
        ///        }
        ///
        ///        ci.cancel();
        ///    });
        ///}
    }

}