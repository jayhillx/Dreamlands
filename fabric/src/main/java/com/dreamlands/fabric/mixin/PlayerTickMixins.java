package com.dreamlands.fabric.mixin;

import com.dreamlands.platform.event.EventHandler;
import com.dreamlands.platform.event.TickEvent.*;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class PlayerTickMixins {

    @Inject(method = "tick", at = @At("HEAD"))
    private void onPlayerTickStart(CallbackInfo ci) {
        LivingEntity entity = (LivingEntity) (Object) this;

        if (entity instanceof Player player && !player.level().isClientSide()) {
            EventHandler.post(new PlayerTickEvent(Phase.START, player));
        }
    }

    @Inject(method = "tick", at = @At("RETURN"))
    private void onPlayerTickEnd(CallbackInfo ci) {
        LivingEntity entity = (LivingEntity) (Object) this;

        if (entity instanceof Player player && !player.level().isClientSide()) {
            EventHandler.post(new PlayerTickEvent(Phase.END, player));
        }
    }

}