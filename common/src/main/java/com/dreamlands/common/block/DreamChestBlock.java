package com.dreamlands.common.block;

import com.dreamlands.common.block.entity.DreamChestBlockEntity;
import com.dreamlands.core.init.DreamBlockEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class DreamChestBlock extends ChestBlock implements DreamChest {
    public final ResourceLocation materialName;
    private final boolean hasHolidayVariant;

    public DreamChestBlock(ResourceLocation materialName, boolean hasHolidayVariant, Properties properties) {
        super(properties, DreamBlockEntityTypes.CHEST::get);
        this.materialName = materialName;
        this.hasHolidayVariant = hasHolidayVariant;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new DreamChestBlockEntity(pos, state);
    }

    @Override
    public ResourceLocation getChestMaterialName() {
        return this.materialName;
    }

    @Override
    public boolean hasHolidayVariant() {
        return this.hasHolidayVariant;
    }

}