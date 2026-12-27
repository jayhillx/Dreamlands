package com.dreamlands.common.item;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class MarshmallowOnStickItem extends Item {
    private static final String COOK_TIME = "CookTime";
    private static final String FIRE_TIME = "FireTime";
    private static final String STATE = "State";

    public MarshmallowOnStickItem(Properties properties) {
        super(properties);
    }

    @Override
    public Component getName(ItemStack stack) {
        return Component.translatable(this.getDescriptionId(stack));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        player.startUsingItem(hand);
        return InteractionResultHolder.consume(stack);
    }

    /**
     * marshmallow will become toasted based on the time it's spent held over a campfire, and how close it is to the center of that block.
     * it will become on fire if it's held over too long, and not taken away fast enough.
     * if it's been on fire for more than 40 ticks (2s) then the marshmallow will become burnt.
     * it will remain on fire if it's not moved in time, meaning the marshmallow can fully burn off the stick.
     */
    public enum MarshmallowState {
        RAW,
        TOASTED,
        ON_FIRE,
        BURNT,
        BURNED_OFF;
    }

}