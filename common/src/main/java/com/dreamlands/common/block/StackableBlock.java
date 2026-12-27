package com.dreamlands.common.block;

import net.minecraft.world.level.block.state.properties.IntegerProperty;

public interface StackableBlock {
    IntegerProperty AMOUNT_2 = IntegerProperty.create("amount", 1, 2);
    IntegerProperty AMOUNT_3 = IntegerProperty.create("amount", 1, 3);

    IntegerProperty getAmountProperty();

    /**
     * @return the amount the block can stack to. the max is currently 4.
     */
    int getMaxAmount();

}