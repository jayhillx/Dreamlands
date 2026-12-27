/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.common.entity.ai.action;

public enum ActionPhase {
    INITIATE, ///
    START,    /// The start and wait for its animation.
    ACTIVE,   /// The action's ticking behavior.
    STOP,     /// The stop callback and wait for its animation.
    COMPLETE  /// Last call for finishing off the action.
}