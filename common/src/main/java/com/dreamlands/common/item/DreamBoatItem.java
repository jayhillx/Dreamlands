package com.dreamlands.common.item;

import com.dreamlands.common.entity.vehicle.DreamBoat;
import com.dreamlands.common.entity.vehicle.DreamChestBoat;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;

import java.util.List;
import java.util.function.Predicate;

public class DreamBoatItem extends Item {
    private static final Predicate<Entity> ENTITY_PREDICATE = EntitySelector.NO_SPECTATORS.and(Entity::isPickable);
    private final ResourceLocation type;
    private final boolean hasChest;

    public DreamBoatItem(boolean hasChest, ResourceLocation type, Properties properties) {
        super(properties);
        this.hasChest = hasChest;
        this.type = type;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemInHand = player.getItemInHand(hand);
        HitResult hitResult = getPlayerPOVHitResult(level, player, ClipContext.Fluid.ANY);

        if (hitResult.getType() == HitResult.Type.MISS) {
            return InteractionResultHolder.pass(itemInHand);
        } else {
            List<Entity> entities = level.getEntities(player, player.getBoundingBox().expandTowards(player.getViewVector(1.0F).scale(5.0D)).inflate(1.0D), ENTITY_PREDICATE);
            if (!entities.isEmpty()) {
                for (Entity entity : entities) {
                    AABB aabb = entity.getBoundingBox().inflate(entity.getPickRadius());

                    if (aabb.contains(player.getEyePosition())) {
                        return InteractionResultHolder.pass(itemInHand);
                    }
                }
            }

            if (hitResult.getType() == HitResult.Type.BLOCK) {
                double x = hitResult.getLocation().x;
                double y = hitResult.getLocation().y;
                double z = hitResult.getLocation().z;
                Boat boat = this.hasChest ? new DreamChestBoat(level, this.type, x, y, z) : new DreamBoat(level, this.type, x, y, z);
                boat.setYRot(player.getYRot());

                if (!level.noCollision(boat, boat.getBoundingBox())) {
                    return InteractionResultHolder.fail(itemInHand);
                } else {
                    if (!level.isClientSide()) {
                        level.addFreshEntity(boat);
                        level.gameEvent(player, GameEvent.ENTITY_PLACE, hitResult.getLocation());

                        if (!player.getAbilities().instabuild) {
                            itemInHand.shrink(1);
                        }
                    }

                    player.awardStat(Stats.ITEM_USED.get(this));
                    return InteractionResultHolder.sidedSuccess(itemInHand, level.isClientSide());
                }
            } else {
                return InteractionResultHolder.pass(itemInHand);
            }
        }
    }

}