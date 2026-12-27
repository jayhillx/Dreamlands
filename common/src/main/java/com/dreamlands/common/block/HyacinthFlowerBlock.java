package com.dreamlands.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class HyacinthFlowerBlock extends StackableFlowerBlock {

    public HyacinthFlowerBlock(Properties properties) {
        super(properties);
    }

    @Override
    public IntegerProperty getAmountProperty() {
        return StackableBlock.AMOUNT_3;
    }

    @Override
    public int getMaxAmount() {
        return 3;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        Vec3 offset = state.getOffset(level, pos);
        return Block.box(2.0D, 0.0D, 2.0D, 14.0D, 12.0D, 14.0D).move(offset.x, offset.y, offset.z);
    }

}