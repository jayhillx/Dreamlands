package com.dreamlands.common.entity.vehicle;

import com.dreamlands.core.init.DreamEntityTypes;
import com.dreamlands.util.BoatTypeHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.ChestBoat;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import java.util.Objects;

public class DreamChestBoat extends ChestBoat {
    public static final EntityDataAccessor<String> DATA_ID_TYPE = SynchedEntityData.defineId(DreamChestBoat.class, EntityDataSerializers.STRING);

    public DreamChestBoat(EntityType<? extends DreamChestBoat> entityType, Level level) {
        super(entityType, level);
        this.blocksBuilding = true;
    }

    public DreamChestBoat(Level level, ResourceLocation type, double x, double y, double z) {
        this(DreamEntityTypes.CHEST_BOAT.get(), level);
        this.setBoatType(type);
        this.setDeltaMovement(Vec3.ZERO);
        this.setPos(x, y, z);
        this.xo = x;
        this.yo = y;
        this.zo = z;
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_ID_TYPE, BoatTypeHelper.BoatType.DEFAULT.toString());
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putString("Type", this.entityData.get(DATA_ID_TYPE));
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Type", Tag.TAG_STRING)) {
            ResourceLocation name = ResourceLocation.tryParse(tag.getString("Type"));
            this.setBoatType(name);
        } else {
            this.setBoatType(BoatTypeHelper.BoatType.DEFAULT);
        }
    }

    public BoatTypeHelper.BoatType getBoatType() {
        return BoatTypeHelper.getType(ResourceLocation.tryParse(this.entityData.get(DATA_ID_TYPE)));
    }

    public void setBoatType(ResourceLocation type) {
        this.entityData.set(DATA_ID_TYPE, Objects.requireNonNullElse(type, BoatTypeHelper.BoatType.DEFAULT).toString());
    }

    @Override
    public Type getVariant() {
        return Type.OAK;
    }

    @Override
    public Item getDropItem() {
        return this.getBoatType().getBoat();
    }

    @Override
    public double getPassengersRidingOffset() {
        return this.getBoatType().raft() ? 0.25D : -0.1D;
    }

    @Override
    protected void checkFallDamage(double fallDistance, boolean onGround, BlockState state, BlockPos pos) {
        this.lastYd = this.getDeltaMovement().y;

        if (!this.isPassenger()) {
            if (onGround) {
                if (this.fallDistance > 3.0F) {
                    if (this.status != Status.ON_LAND) {
                        this.resetFallDistance();
                        return;
                    }

                    this.causeFallDamage(this.fallDistance, 1.0F, this.damageSources().fall());

                    if (!this.level().isClientSide() && !this.isRemoved()) {
                        this.kill();

                        if (this.level().getGameRules().getBoolean(GameRules.RULE_DOENTITYDROPS)) {
                            for (int i = 0; i < 3; ++i) {
                                this.spawnAtLocation(this.getBoatType().getPlanks());
                            }

                            for (int j = 0; j < 2; ++j) {
                                this.spawnAtLocation(Items.STICK);
                            }
                        }
                    }
                }

                this.resetFallDistance();
            } else if (!this.level().getFluidState(this.blockPosition().below()).is(FluidTags.WATER) && fallDistance < 0.0D) {
                this.fallDistance -= (float) fallDistance;
            }
        }
    }

    @Override
    public Component getName() {
        return Component.translatable("entity.minecraft.chest_boat");
    }

}