package com.dreamlands.fabric.mixin;

import com.dreamlands.platform.event.EventHandler;
import com.dreamlands.platform.event.entity.EntityEffectEvent;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityEffectMixins {

    @Inject(method = "addEffect(Lnet/minecraft/world/effect/MobEffectInstance;Lnet/minecraft/world/entity/Entity;)Z", at = @At("RETURN"))
    private void onEffectAdded(MobEffectInstance instance, Entity source, CallbackInfoReturnable<Boolean> cir) {
        LivingEntity entity = (LivingEntity) (Object) this;

        if (entity.level().isClientSide() || !cir.getReturnValue()) {
            return;
        }

        EventHandler.post(new EntityEffectEvent.Added(entity, null, instance, source));
    }

    @Inject(method = "onEffectRemoved", at = @At("HEAD"))
    private void onEffectRemoved(MobEffectInstance instance, CallbackInfo ci) {
        LivingEntity entity = (LivingEntity) (Object) this;

        if (entity.level().isClientSide()) {
            return;
        }

        if (instance.getDuration() <= 0) {
            EventHandler.post(new EntityEffectEvent.Expired(entity, instance));
        } else {
            EventHandler.post(new EntityEffectEvent.Removed(entity, instance));
        }
    }
    
}