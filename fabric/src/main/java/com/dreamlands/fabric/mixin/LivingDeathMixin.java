package com.dreamlands.fabric.mixin;

import com.dreamlands.platform.event.EventHandler;
import com.dreamlands.platform.event.entity.LivingDeathEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({LivingEntity.class, Player.class, ServerPlayer.class})
public abstract class LivingDeathMixin {

    @Inject(method = "die(Lnet/minecraft/world/damagesource/DamageSource;)V", at = @At("HEAD"), cancellable = true)
    private void onLivingDeath(DamageSource source, CallbackInfo ci) {
        LivingEntity entity = (LivingEntity) (Object) this;

        if (entity.level().isClientSide()) {
            return;
        }

        LivingDeathEvent event = new LivingDeathEvent(entity, source);
        EventHandler.post(event);

        if (event.isCanceled()) {
            ci.cancel();
        }
    }

}