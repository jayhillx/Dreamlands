/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.common.entity.ai.action;

import com.dreamlands.common.entity.ai.animation.AnimationStates;
import net.minecraft.world.entity.Entity;

/**
 * @param <E> The entity class this state would belong to.
 */
public interface Actions<E extends Entity, T extends Enum<T> & AnimationStates> {

    default int duration() {
        return 0;
    }

    default void onInitiate(E entity) {
    }

    /**
     * Determine what happens when this state first becomes active.
     */
    default void onStart(E entity) {
    }

    /**
     * Determine what happens while this action is active.
     * <p>
     * This most likely will not be used in actions used for posture like sitting or standing.
     * <p>
     * Maybe a good time this tick will be used is during an EATING action, or SLEEPING.
     */
    default void onTick(E entity) {
    }

    default boolean canContinue(E entity) {
        return this.duration() > 0;
    }

    /**
     * Determine what will happen when the action is stopping.
     */
    default void onStop(E entity) {
    }

    /**
     * Handle the very last moment of the action, intended for post stop animation.
     * <p>
     * Example being red pandas sitting down need to start before and after they start their animations.
     * <p>
     * Entity.isSitting() is used as a check in {@link net.minecraft.world.entity.LivingEntity#travel}.
     * <p>
     * It needs to be ensured that value will be set before and after the start/stop animations, otherwise
     * they might walk around while trying to sit down.
     */
    default void onComplete(E entity) {
    }

    default T getAnimations(E entity, ActionPhase phase) {
        return null;
    }

    default T getStartAnimation(E entity) {
        return this.getAnimations(entity, ActionPhase.START);
    }

    default T getActiveAnimation(E entity) {
        return this.getAnimations(entity, ActionPhase.ACTIVE);
    }

    default T getStopAnimation(E entity) {
        return this.getAnimations(entity, ActionPhase.STOP);
    }

}