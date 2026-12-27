package com.dreamlands.mixin.client;

import com.dreamlands.core.init.DreamEffects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.InBedChatScreen;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InBedChatScreen.class)
public abstract class InBedChatScreenMixins {
    @Shadow
    private Button leaveBedButton;

    @Inject(method = "init", at = @At("TAIL"))
    private void hideLeaveButton(CallbackInfo ci) {
        LocalPlayer player = Minecraft.getInstance().player;

        if (player != null && player.hasEffect(DreamEffects.SLEEPY.get())) {
            if (this.leaveBedButton != null) {
                this.leaveBedButton.visible = false;
                this.leaveBedButton.active = false;
            }
        }
    }

    @Inject(method = "sendWakeUp", at = @At("HEAD"), cancellable = true)
    private void doNotSendWakeUp(CallbackInfo ci) {
        LocalPlayer player = Minecraft.getInstance().player;

        if (player != null && player.hasEffect(DreamEffects.SLEEPY.get())) {
            ci.cancel();
        }
    }

}