package com.dreamlands.mixin.client;

import com.dreamlands.client.screen.SleepTransitionManager;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ReceivingLevelScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ReceivingLevelScreen.class)
public abstract class ReceivingLevelScreenMixins {

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void renderTransition(GuiGraphics graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        if (SleepTransitionManager.isEnteringOrLeavingDream()) {
            ReceivingLevelScreen screen = (ReceivingLevelScreen)(Object) this;
            graphics.fill(0, 0, screen.width, screen.height, 0xFF000000);
            ci.cancel();
        }
    }

    @Inject(method = "onClose", at = @At("TAIL"))
    private void clearTransition(CallbackInfo ci) {
        if (SleepTransitionManager.isEnteringOrLeavingDream()) {
            SleepTransitionManager.clear();
        }
    }

}