package com.dreamlands.common.data.level;

import net.minecraft.util.StringRepresentable;


public enum SleepPhase implements StringRepresentable {
    AWAKE("awake", 0),
    FALLING_ASLEEP("falling_asleep", 100),
    ASLEEP("asleep", 0),
    WAKING_UP("waking_up", 100);

    private static final EnumCodec<SleepPhase> CODEC = StringRepresentable.fromEnum(SleepPhase::values);
    private final String name;
    private final int duration;

    SleepPhase(String name, int duration) {
        this.name = name;
        this.duration = duration;
    }

    @Override
    public String getSerializedName() {
        return this.name;
    }

    public static SleepPhase fromName(String name) {
        return CODEC.byName(name, AWAKE);
    }

    public int getDuration() {
        return this.duration;
    }

}