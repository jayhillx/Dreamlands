package com.dreamlands.common.entity.ai.animation.controller;

import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.LivingEntity;

public class BlinkController {
    private final AnimationState animation = new AnimationState();
    private final int minInterval;
    private final int maxInterval;
    private final int duration;
    private int cooldown = -1;
    private int animationStartTick;

    public BlinkController(int minInterval, int maxInterval, int duration) {
        this.minInterval = minInterval;
        this.maxInterval = maxInterval;
        this.duration = duration;
    }

    /**
     * Called in {@link LivingEntity#tick()}, only on client though.
     */
    public void tick(int tickCount, RandomSource random) {
        if (this.animation.isStarted()) {
            if (tickCount - this.animationStartTick >= this.duration) {
                this.animation.stop();
                this.cooldown = random.nextInt(this.maxInterval - this.minInterval + 1) + this.minInterval;
            }

            return;
        }

        if (this.cooldown < 0) {
            this.cooldown = random.nextInt(this.maxInterval - this.minInterval + 1) + this.minInterval;
        }

        if (--this.cooldown <= 0) {
            this.animation.start(tickCount);
            this.animationStartTick = tickCount;
        }
    }

    public AnimationState getAnimation() {
        return this.animation;
    }

}