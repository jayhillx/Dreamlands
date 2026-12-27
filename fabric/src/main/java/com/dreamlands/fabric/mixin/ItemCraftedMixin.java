package com.dreamlands.fabric.mixin;

import com.dreamlands.platform.event.EventHandler;
import com.dreamlands.platform.event.player.ItemCraftedEvent;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.inventory.ResultSlot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ResultSlot.class)
public abstract class ItemCraftedMixin {
    @Shadow
    private CraftingContainer craftSlots;

    @Inject(method = "onTake(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V", at = @At("TAIL"))
    private void onItemCrafted(Player player, ItemStack stack, CallbackInfo ci) {
        EventHandler.post(new ItemCraftedEvent(player, stack, this.craftSlots));
    }

}