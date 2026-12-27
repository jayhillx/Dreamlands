package com.dreamlands.common.block.entity;

import com.dreamlands.core.init.DreamBlockEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class DreamTrappedChestBlockEntity extends DreamChestBlockEntity {

    public DreamTrappedChestBlockEntity(BlockPos pos, BlockState state) {
        super(DreamBlockEntityTypes.TRAPPED_CHEST.get(), pos, state);
    }

    @Override
    protected void signalOpenCount(Level level, BlockPos pos, BlockState state, int prevOpenCount, int openCount) {
        super.signalOpenCount(level, pos, state, prevOpenCount, openCount);

        if (prevOpenCount != openCount) {
            Block block = state.getBlock();
            level.updateNeighborsAt(pos, block);
            level.updateNeighborsAt(pos.below(), block);
        }
    }

}