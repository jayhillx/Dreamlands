package com.dreamlands.common.block;

import com.dreamlands.common.block.entity.DreamSignBlockEntity;
import com.dreamlands.core.init.DreamBlockEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.StandingSignBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.WoodType;

public class DreamStandingSignBlock extends StandingSignBlock {

    public DreamStandingSignBlock(WoodType woodType, Properties properties) {
        super(properties, woodType);
        DreamSignBlockEntity.SIGNS.add(this);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new DreamSignBlockEntity(pos, state);
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        return createTickerHelper(type, DreamBlockEntityTypes.SIGN.get(), DreamSignBlockEntity::tick);
    }

}