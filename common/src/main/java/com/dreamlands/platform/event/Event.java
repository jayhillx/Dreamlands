/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.platform.event;

/**
 * TODO: Modify this api setup so events can be CANCELLED on twitter.
 */
public abstract class Event {
    private boolean canceled;

    public boolean isCancelable() {
        return false;
    }

    public final boolean isCanceled() {
        return this.canceled;
    }

    public final void setCanceled(boolean canceled) {
        if (!this.isCancelable()) {
            throw new UnsupportedOperationException("Tried to cancel an uncancelable event: " + this.getClass().getName());
        }

        this.canceled = canceled;
    }

}