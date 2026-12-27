package com.dreamlands.common.block;

import com.dreamlands.common.block.entity.DreamTrappedChestBlockEntity;
import com.dreamlands.core.init.DreamBlockEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.stats.Stat;
import net.minecraft.stats.Stats;
import net.minecraft.util.Mth;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class DreamTrappedChestBlock extends ChestBlock implements DreamChest {
    public final ResourceLocation materialName;
    private final boolean hasHolidayVariant;

    public DreamTrappedChestBlock(ResourceLocation materialName, boolean hasHolidayVariant, Properties properties) {
        super(properties, DreamBlockEntityTypes.TRAPPED_CHEST::get);
        this.materialName = materialName;
        this.hasHolidayVariant = hasHolidayVariant;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new DreamTrappedChestBlockEntity(pos, state);
    }

    @Override
    protected Stat<ResourceLocation> getOpenChestStat() {
        return Stats.CUSTOM.get(Stats.TRIGGER_TRAPPED_CHEST);
    }

    @Override
    public boolean isSignalSource(BlockState state) {
        return true;
    }

    @Override
    public int getSignal(BlockState state, BlockGetter getter, BlockPos pos, Direction direction) {
        return Mth.clamp(ChestBlockEntity.getOpenCount(getter, pos), 0, 15);
    }

    @Override
    public int getDirectSignal(BlockState state, BlockGetter getter, BlockPos pos, Direction direction) {
        return direction == Direction.UP ? state.getSignal(getter, pos, direction) : 0;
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