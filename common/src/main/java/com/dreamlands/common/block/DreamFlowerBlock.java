package com.dreamlands.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.SuspiciousEffectHolder;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.function.Supplier;

public class DreamFlowerBlock extends BushBlock implements SuspiciousEffectHolder {
    private static final VoxelShape SHAPE = box(5.0D, 0.0D, 5.0D, 11.0D, 10.0D, 11.0D);
    private final Supplier<? extends MobEffect> effect;
    private final int duration;

    public DreamFlowerBlock(Supplier<? extends MobEffect> effect, int duration, Properties properties) {
        super(properties);
        this.effect = effect;
        this.duration = duration;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        Vec3 offset = state.getOffset(level, pos);
        return SHAPE.move(offset.x, offset.y, offset.z);
    }

    @Override
    public MobEffect getSuspiciousEffect() {
        return this.effect.get();
    }

    @Override
    public int getEffectDuration() {
        return this.duration;
    }

}