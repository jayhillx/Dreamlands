/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.common.entity.ai.animation;

import com.dreamlands.util.IdRepresentable;

public interface AnimationStates extends IdRepresentable {

    /**
     * How long the animation lasts before it transitions into the next state.
     * This value is based on the animations duration this state is linked to.
     * <p>
     * Duration of 0 will make the state persistent until changed manually.
     */
    int animationDuration();

    AnimationType getAnimationType();

}