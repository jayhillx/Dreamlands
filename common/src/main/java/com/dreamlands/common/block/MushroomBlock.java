package com.dreamlands.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class MushroomBlock extends BushBlock implements BonemealableBlock, DirectionalBlock, StackableBlock {
    public static final BooleanProperty SHELF = BooleanProperty.create("shelf");
    private final ResourceKey<ConfiguredFeature<?, ?>> feature;

    public MushroomBlock(ResourceKey<ConfiguredFeature<?, ?>> feature, Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(AMOUNT_3, 1).setValue(SHELF, false));
        this.feature = feature;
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
        if (state.getValue(SHELF)) {
            return switch (state.getValue(FACING)) {
                case EAST -> Block.box(0.0D, 0.0D, 0.0D, 5.0D, 16.0D, 16.0D);
                case SOUTH -> Block.box(0.0D, 0.0D, 0.0D, 16.0D, 16.0D, 5.0D);
                case WEST -> Block.box(11.0D, 0.0D, 0.0D, 16.0D, 16.0D, 16.0D);
                default -> Block.box(0.0D, 0.0D, 11.0D, 16.0D, 16.0D, 16.0D);
            };
        } else {
            return Block.box(2.0D, 0.0D, 2.0D, 14.0D, 8.0D, 14.0D);
        }
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        LevelReader level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Direction face = context.getClickedFace();

        BlockState state = level.getBlockState(pos);
        if (state.is(this)) {
            return state.setValue(AMOUNT_3, Math.min(3, state.getValue(AMOUNT_3) + 1));
        }

        if (face.getAxis().isHorizontal()) {
            return this.defaultBlockState()
                    .setValue(FACING, face)
                    .setValue(AMOUNT_3, 1)
                    .setValue(SHELF, true);
        }

        return this.defaultBlockState()
                .setValue(FACING, context.getHorizontalDirection())
                .setValue(AMOUNT_3, 1)
                .setValue(SHELF, false);
    }

    @Override
    public BlockState rotate(BlockState state, Rotation rotation) {
        return DirectionalBlock.rotate(state, rotation);
    }

    @Override
    public BlockState mirror(BlockState state, Mirror mirror) {
        return DirectionalBlock.mirror(state, mirror);
    }

    @Override
    public boolean canBeReplaced(BlockState state, BlockPlaceContext context) {
        return !context.isSecondaryUseActive() && context.getItemInHand().is(this.asItem()) && state.getValue(AMOUNT_3) < 3;
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockPos belowPos = pos.below();
        BlockState belowState = level.getBlockState(belowPos);
        return belowState.is(BlockTags.MUSHROOM_GROW_BLOCK);
    }

    @Override
    protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
        return state.isSolidRender(level, pos);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, AMOUNT_3, SHELF);
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state, boolean valid) {
        return state.getValue(AMOUNT_3) == 1 && !state.getValue(SHELF);
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return (double)random.nextFloat() < 0.4F;
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        this.growMushroom(level, pos, state, random);
    }

    public boolean growMushroom(ServerLevel level, BlockPos pos, BlockState state, RandomSource random) {
        var feature = level.registryAccess().registryOrThrow(Registries.CONFIGURED_FEATURE).getHolder(this.feature);
        if (feature.isEmpty()) {
            return false;
        } else {
            level.removeBlock(pos, false);
            if (feature.get().value().place(level, level.getChunkSource().getGenerator(), random, pos)) {
                return true;
            } else {
                level.setBlock(pos, state, 3);
                return false;
            }
        }
    }

}