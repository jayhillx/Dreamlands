/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.platform.event;

import net.minecraft.server.MinecraftServer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import java.util.function.BooleanSupplier;

public class TickEvent extends Event {
    public final Type type;
    public final Phase phase;

    public TickEvent(Type type, Phase phase) {
        this.type = type;
        this.phase = phase;
    }

    public enum Type {
        LEVEL, PLAYER, CLIENT, SERVER
    }

    public enum Phase {
        START, END
    }

    public static class PlayerTickEvent extends TickEvent {
        public final Player player;

        public PlayerTickEvent(Phase phase, Player player) {
            super(Type.PLAYER, phase);
            this.player = player;
        }
    }

    public static class LevelTickEvent extends TickEvent {
        public final Level level;
        private final BooleanSupplier haveTime;

        public LevelTickEvent(Phase phase, Level level, BooleanSupplier haveTime) {
            super(Type.LEVEL, phase);
            this.level = level;
            this.haveTime = haveTime;
        }

        public boolean haveTime() {
            return this.haveTime.getAsBoolean();
        }
    }

    public static class ServerTickEvent extends TickEvent {
        private final MinecraftServer server;
        private final BooleanSupplier haveTime;

        public ServerTickEvent(Phase phase, MinecraftServer server, BooleanSupplier haveTime) {
            super(Type.SERVER, phase);
            this.server = server;
            this.haveTime = haveTime;
        }

        public MinecraftServer getServer() {
            return this.server;
        }

        public boolean haveTime() {
            return this.haveTime.getAsBoolean();
        }
    }

    public static class ClientTickEvent extends TickEvent {

        public ClientTickEvent(Phase phase) {
            super(Type.CLIENT, phase);
        }
    }

}