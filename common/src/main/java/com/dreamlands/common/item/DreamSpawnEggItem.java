package com.dreamlands.common.item;

import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.DispenseItemBehavior;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.gameevent.GameEvent;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

public class DreamSpawnEggItem extends SpawnEggItem {
    public static final List<DreamSpawnEggItem> SPAWN_EGGS = new ArrayList<>();
    public static final Map<EntityType<? extends Mob>, DreamSpawnEggItem> TYPE_MAP = new IdentityHashMap<>();
    private static final DispenseItemBehavior DEFAULT_DISPENSE_BEHAVIOR = (source, stack) -> {
        Direction face = source.getBlockState().getValue(DispenserBlock.FACING);
        EntityType<?> type = ((SpawnEggItem)stack.getItem()).getType(stack.getTag());

        try {
            type.spawn(source.getLevel(), stack, null, source.getPos().relative(face), MobSpawnType.DISPENSER, face != Direction.UP, false);
        } catch (Exception exception) {
            DispenseItemBehavior.LOGGER.error("Error while dispensing spawn egg from dispenser at {}", source.getPos(), exception);
            return ItemStack.EMPTY;
        }

        stack.shrink(1);
        source.getLevel().gameEvent(GameEvent.ENTITY_PLACE, source.getPos(), GameEvent.Context.of(source.getBlockState()));
        return stack;
    };
    public final EntityType<? extends Mob> entityType;

    public DreamSpawnEggItem(EntityType<? extends Mob> entityType, int backgroundColor, int dotColor, Properties properties) {
        super(entityType, backgroundColor, dotColor, properties);
        this.entityType = entityType;
        SPAWN_EGGS.add(this);
    }

    @Override
    public EntityType<?> getType(CompoundTag tag) {
        if (tag != null && tag.contains("EntityTag", 10)) {
            CompoundTag entityTag = tag.getCompound("EntityTag");
            if (entityTag.contains("id", 8)) {
                return EntityType.byString(entityTag.getString("id")).orElse(this.entityType);
            }
        }

        return this.entityType;
    }

    @Override
    public FeatureFlagSet requiredFeatures() {
        return this.entityType.requiredFeatures();
    }

    @Nullable
    public DispenseItemBehavior defaultDispenseBehavior() {
        return DEFAULT_DISPENSE_BEHAVIOR;
    }

}