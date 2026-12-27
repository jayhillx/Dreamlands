/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.common.entity.ai.action;

import com.dreamlands.common.entity.ai.animation.AnimationStateManager;
import com.dreamlands.common.entity.ai.animation.AnimationStates;
import com.dreamlands.util.DeveloperUtils;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;

/**
 * This action system is semi built like a {@link Goal}, but goals that can be called and stopped manually.
 * <p>
 * Evolved system from how I handled the sea otter's start floating -> floating -> stop floating animations, and combined with
 * the light actions system made for red panda's sneeze behavior.
 *
 * @param <A> The enum that holds the actions this manager will be using.
 * @param <T> The animations that these actions can use.
 * @param <E> The entity these actions belong to.
 */
public class ActionManager<A extends Actions<E, T>, T extends Enum<T> & AnimationStates, E extends LivingEntity> {
    private final E entity;
    private final AnimationStateManager<T, E> animationManager;
    private A currentAction;
    private A nextAction;
    private ActionPhase phase;

    public ActionManager(E entity, AnimationStateManager<T, E> animationManager) {
        this.entity = entity;
        this.animationManager = animationManager;
    }

    /**
     * @param action The provided action called to start.
     *               If the action provided is null or already active, the start will be canceled.
     */
    public void start(A action) {
        if (action == null || this.currentAction == action || this.nextAction == action || this.entity.level().isClientSide()) {
            return;
        }

        /// start the action like normal if there is no queued action.
        if (!this.isActive()) {
            DeveloperUtils.debugMessage("Starting action " + action);
            this.currentAction = action;
            DeveloperUtils.debugMessage("Switching to INITIATE phase");
            this.phase = ActionPhase.INITIATE;
            return;
        }

        /// queue the next action and then stop the current one.
        this.nextAction = action;
        if (this.phase != ActionPhase.STOP && this.phase != ActionPhase.COMPLETE) {
            this.phase = ActionPhase.STOP;
            this.playAnimation(this.currentAction.getStopAnimation(this.entity));
        }
    }

    /**
     * Called in {@link LivingEntity#aiStep()}.
     */
    public void tick() {
        if (!this.isActive() || this.entity.level().isClientSide()) {
            return;
        }

        switch (this.phase) {
            case INITIATE -> this.initiate();
            case START -> this.tickStart();
            case ACTIVE -> this.tickActive();
            case STOP -> this.tickStop();
            case COMPLETE -> this.complete();
        }
    }

    private void initiate() {
        this.currentAction.onInitiate(this.entity);
        this.phase = ActionPhase.START;
        DeveloperUtils.debugMessage("Switching to START phase");
        this.playAnimation(this.currentAction.getStartAnimation(this.entity));
    }

    /**
     * Handle what happens when this action initially starts.
     * <p>
     * If there is a start animation provided, then {@link ActionPhase#START} will only finish once the animation does,
     * otherwise the start will happen immediately before {@link ActionPhase#ACTIVE}.
     */
    private void tickStart() {
        this.currentAction.onStart(this.entity);

        T animation = this.currentAction.getActiveAnimation(this.entity);
        if (animation == null || this.animationManager.hasFinished()) {
            DeveloperUtils.debugMessage("Switching to ACTIVE phase");
            this.phase = ActionPhase.ACTIVE;
            this.playAnimation(animation);
        }
    }

    /**
     * Handle what will happen while this action is currently active.
     * <p>
     * This will start once the {@link ActionPhase#START} has finished if it needed to.
     */
    private void tickActive() {
        this.currentAction.onTick(this.entity);

        if (!this.currentAction.canContinue(this.entity)) {
            DeveloperUtils.debugMessage("Switching to STOP phase");
            this.phase = ActionPhase.STOP;
            this.playAnimation(this.currentAction.getStopAnimation(this.entity));
        }
    }

    /**
     * Handle what happens once the action can/should no longer continue.
     * <p>
     * This will start once the {@link ActionPhase#STOP} has finished if it needed to.
     * <p>
     * Setting the current action to null will allow another action to start.
     */
    private void tickStop() {
        this.currentAction.onStop(this.entity);

        T animation = this.currentAction.getStopAnimation(this.entity);
        if (animation == null || this.animationManager.hasFinished()) {
            DeveloperUtils.debugMessage("Switching to COMPLETE phase");
            this.phase = ActionPhase.COMPLETE;
        }
    }

    private void complete() {
        this.currentAction.onComplete(this.entity);
        DeveloperUtils.debugMessage("Fully completed " + this.currentAction + " action");
        this.currentAction = null;
        this.phase = null;

        if (this.nextAction != null) {
            this.currentAction = this.nextAction;
            this.nextAction = null;
            this.phase = ActionPhase.INITIATE;
        }
    }

    private void playAnimation(T animation) {
        if (animation != null) {
            this.animationManager.trySwitchAnimation(animation);
            DeveloperUtils.debugMessage("   playing animation: " + animation);
        } else {
            DeveloperUtils.debugMessage("   no need to play animation; none provided");
        }
    }

    public A getNextAction() {
        return this.nextAction;
    }

    public A getCurrentAction() {
        return this.currentAction;
    }

    public boolean isActive() {
        return this.currentAction != null;
    }

    public boolean isPerforming(A action) {
        return this.currentAction == action;
    }

    public CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        if (this.currentAction != null) {
            tag.putString("Action", ((Enum<?>)this.currentAction).name());
            tag.putString("Phase", this.phase.name());
        }

        return tag;
    }

    public void load(CompoundTag tag, Class<A> actionClass) {
        if (tag.contains("Action")) {
            for (A action : actionClass.getEnumConstants()) {
                if (((Enum<?>)action).name().equals(tag.getString("Action"))) {
                    this.currentAction = action;
                    break;
                }
            }
        }

        if (tag.contains("Phase")) {
            this.phase = ActionPhase.valueOf(tag.getString("Phase"));
        }
    }

}