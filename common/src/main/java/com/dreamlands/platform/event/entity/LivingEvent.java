/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.platform.event.entity;

import net.minecraft.world.entity.LivingEntity;

public abstract class LivingEvent extends EntityEvent {
    private final LivingEntity entity;

    public LivingEvent(LivingEntity entity) {
        super(entity);
        this.entity = entity;
    }

    @Override
    public LivingEntity getEntity() {
        return this.entity;
    }

}