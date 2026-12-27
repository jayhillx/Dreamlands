package com.dreamlands.common.block.entity;

import com.dreamlands.core.init.DreamBlockEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class DreamChestBlockEntity extends ChestBlockEntity {

    protected DreamChestBlockEntity(BlockEntityType<?> entityType, BlockPos pos, BlockState state) {
        super(entityType, pos, state);
    }

    public DreamChestBlockEntity(BlockPos pos, BlockState state) {
        this(DreamBlockEntityTypes.CHEST.get(), pos, state);
    }

}