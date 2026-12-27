package com.dreamlands.client.event;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.RenderType;

public class ScreenEvents {

    ///public void cancelSleepFade(RenderGuiOverlayEvent.Pre event) {
    ///    LocalPlayer player = Minecraft.getInstance().player;
    ///
    ///    /// cancel vanilla sleep fade and use a custom one that fully fades to black.
    ///    if (player != null && player.hasEffect(DreamEffects.SLEEPY.get())) {
    ///        if (event.getOverlay() == VanillaGuiOverlay.SLEEP_FADE.type()) {
    ///            event.setCanceled(true);
    ///
    ///            int width = event.getWindow().getWidth();
    ///            int height = event.getWindow().getHeight();
    ///            this.renderSleepFade(width, height, event.getGuiGraphics());
    ///        }
    ///    }
    ///}

    protected void renderSleepFade(int width, int height, GuiGraphics guiGraphics) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;

        if (player != null) {
            minecraft.getProfiler().push("sleep");

            int sleepTime = player.getSleepTimer();
            float opacity = (float) sleepTime / 100.0F;
            if (opacity > 1.0F) {
                opacity = 1.0F - (float) (sleepTime - 100) / 10.0F;
            }

            int color = (int) (255.0F * opacity) << 24;
            guiGraphics.fill(RenderType.guiOverlay(), 0, 0, width, height, color);
            minecraft.getProfiler().pop();
        }
    }

}