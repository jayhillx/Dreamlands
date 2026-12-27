package com.dreamlands.common.block.entity;

import com.dreamlands.common.block.*;
import com.dreamlands.core.init.DreamBlockEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import java.util.HashSet;

public class DreamSignBlockEntity extends SignBlockEntity {
    /**
     * Contains blocks that are registered as {@link DreamStandingSignBlock} or {@link DreamWallSignBlock}.
     * <p>
     * All entries are then added into the handing sign block entity type when it's created.
     */
    public static final HashSet<Block> SIGNS = new HashSet<>();

    public DreamSignBlockEntity(BlockPos pos, BlockState state) {
        super(pos, state);
    }

    @Override
    public BlockEntityType<?> getType() {
        return DreamBlockEntityTypes.SIGN.get();
    }

}