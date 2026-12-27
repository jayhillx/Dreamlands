package com.dreamlands.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DeathScreen.class)
public abstract class DeathScreenMixins {

    @Inject(method = "init", at = @At("TAIL"))
    private void dreamInit(CallbackInfo ci) {
        DeathScreen screen = (DeathScreen)(Object)this;
        Player player = Minecraft.getInstance().player;

        if (player == null) return;/// || !isDreaming(player)) return;

        for (Object renderable : screen.renderables) {
            if (renderable instanceof Button button) {
                if (button.getMessage().getString().equals(Component.translatable("deathScreen.respawn").getString())) {
                    button.setMessage(Component.translatable("deathScreen.respawn.wake_up"));
                }
            }
        }
    }

}