package com.dreamlands.common.block.entity;

import com.dreamlands.common.block.*;
import com.dreamlands.core.init.DreamBlockEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.HangingSignBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import java.util.HashSet;

public class DreamHangingSignBlockEntity extends HangingSignBlockEntity {
    /**
     * Contains hanging signs that are registered as {@link DreamCeilingHangingSignBlock} or {@link DreamWallHangingSignBlock}.
     * <p>
     * All entries are then added into the sign block entity type when it's created.
     */
    public static final HashSet<Block> HANGING_SIGNS = new HashSet<>();

    public DreamHangingSignBlockEntity(BlockPos pos, BlockState state) {
        super(pos, state);
    }

    @Override
    public BlockEntityType<?> getType() {
        return DreamBlockEntityTypes.HANGING_SIGN.get();
    }

}