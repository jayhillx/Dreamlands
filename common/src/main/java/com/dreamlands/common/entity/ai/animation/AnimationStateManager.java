/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.common.entity.ai.animation;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

/**
 * The system for managing starting & stopping animations.
 * <p>
 * Enum values tied to actual animations, all to be able to play animations in certain
 * orders/chaining animations once one has finished.
 *
 * @param <T> uses the given state of an entity.
 */
public class AnimationStateManager<T extends Enum<T> & AnimationStates, E extends Entity> {
    protected final E entity;
    protected final EntityDataAccessor<T> accessor;
    protected final EnumMap<T, AnimationState> animations;
    protected final Class<T> animationClass;
    protected long inAnimationTicks;

    public AnimationStateManager(E entity, EntityDataAccessor<T> accessor, Class<T> animations) {
        this.entity = entity;
        this.accessor = accessor;
        this.animations = new EnumMap<>(animations);
        this.animationClass = animations;

        for (T state : animations.getEnumConstants()) {
            this.animations.put(state, new AnimationState());
        }
    }

    public T getCurrentAnimation() {
        return this.entity.getEntityData().get(this.accessor);
    }

    public boolean isTransition() {
        return this.getCurrentAnimation().getAnimationType() == AnimationType.TRANSITION;
    }

    public boolean isInProgress() {
        int duration = this.getCurrentAnimation().animationDuration();
        return duration > 0 && this.inAnimationTicks < duration;
    }

    /**
     * @return whether the current animation has completed its duration.
     * Animations with no duration never finish automatically.
     */
    public boolean hasFinished() {
        int duration = this.getCurrentAnimation().animationDuration();
        return duration > 0 && this.inAnimationTicks > duration;
    }

    /**
     * Called when the synchronized animation state changes, via {@link Entity#onSyncedDataUpdated(EntityDataAccessor)}
     */
    public void onSyncedDataUpdated(EntityDataAccessor<?> accessor) {
        if (this.accessor.equals(accessor)) {
            this.inAnimationTicks = 0L;

            if (this.entity.level().isClientSide()) {
                this.updateAnimations(this.getCurrentAnimation());
            }
        }
    }

    /**
     * Called in {@link Entity#tick()}.
     */
    public void tick() {
        T animation = this.getCurrentAnimation();

        if (this.entity.level().isClientSide()) {
            this.updateAnimations(animation);
            return;
        }

        this.inAnimationTicks++;
    }

    public void trySwitchAnimation(T animation) {
        if (this.getCurrentAnimation() != animation) {
            this.switchAnimation(animation);
        }
    }

    public void switchAnimation(T animation) {
        T previousAnimation = this.getCurrentAnimation();

        if (previousAnimation == animation || this.entity.level().isClientSide()) {
            return;
        }

        this.entity.getEntityData().set(this.accessor, animation);
        this.inAnimationTicks = 0L;
    }

    /**
     * Manage the actual animations that are tied to these animation states.
     */
    private void updateAnimations(T state) {
        for (Map.Entry<T, AnimationState> entry : this.animations.entrySet()) {
            AnimationState animation = entry.getValue();

            if (entry.getKey() == state) {
                if (!animation.isStarted()) {
                    animation.start(this.entity.tickCount);
                }
            } else {
                animation.stop();
            }
        }
    }

    public AnimationState getAnimation(T state) {
        return this.animations.get(state);
    }

    public boolean hasActiveAnimation() {
        return this.getCurrentAnimation() != null;
    }

    public CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        if (this.getCurrentAnimation() != null) {
            tag.putInt("Animation", this.getCurrentAnimation().id());
            tag.putLong("Ticks", this.inAnimationTicks);
        }

        return tag;
    }

    public void load(CompoundTag tag) {
        if (tag.contains("Animation")) {
            T animation = Arrays.stream(this.animationClass.getEnumConstants())
                    .filter(state -> state.id() == tag.getInt("Animation"))
                    .findFirst()
                    .orElse(null);

            if (animation != null) {
                this.entity.getEntityData().set(this.accessor, animation);
                this.inAnimationTicks = tag.getLong("Ticks");
            }
        }
    }

}