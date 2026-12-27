package com.dreamlands.mixin;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixins {

    /**
     * prevent the player from dropping their inventory when they die in a dream, even if keep inventory is off.
     * todo: eventually change this to drop and be stored in a grave.
     */
    @Inject(method = "dropAllDeathLoot", at = @At("HEAD"), cancellable = true)
    private void preventInventoryDropInDream(DamageSource source, CallbackInfo ci) {
        ///LivingEntity entity = (LivingEntity)(Object)this;
        ///
        ///if (entity instanceof Player player && player != null && player.getServer() != null) {
        ///    boolean hasKeepInventory = player.getServer().getGameRules().getBoolean(GameRules.RULE_KEEPINVENTORY);
        ///    if (isDreaming(player) && !hasKeepInventory) { /// is dreaming and does NOT have keep inventory on.
        ///        ci.cancel(); /// then cancel the drops from happening. (?)
        ///    }
        ///}
    }

    @ModifyVariable(method = "addEffect(Lnet/minecraft/world/effect/MobEffectInstance;Lnet/minecraft/world/entity/Entity;)Z", at = @At("HEAD"), argsOnly = true)
    private MobEffectInstance hideParticles(MobEffectInstance instance) {
        ///MobEffect effect = instance.getEffect();
        ///
        ///if (effect == DreamEffects.SLEEPY.get() || effect == DreamEffects.DREAMING.get()) {
        ///    return new MobEffectInstance(effect, instance.getDuration(), instance.getAmplifier(), instance.isAmbient(), false, instance.showIcon());
        ///}

        return instance;
    }

}