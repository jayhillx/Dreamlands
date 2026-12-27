package com.dreamlands.common.block;

import com.dreamlands.common.block.entity.DreamHangingSignBlockEntity;
import com.dreamlands.core.init.DreamBlockEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CeilingHangingSignBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.WoodType;

public class DreamCeilingHangingSignBlock extends CeilingHangingSignBlock {

    public DreamCeilingHangingSignBlock(WoodType woodType, Properties properties) {
        super(properties, woodType);
        DreamHangingSignBlockEntity.HANGING_SIGNS.add(this);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new DreamHangingSignBlockEntity(pos, state);
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        return createTickerHelper(type, DreamBlockEntityTypes.HANGING_SIGN.get(), DreamHangingSignBlockEntity::tick);
    }

}