package com.dreamlands.common.entity.animal;

import com.dreamlands.util.DataSerializerHelper;
import com.dreamlands.util.IdRepresentable;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.util.StringRepresentable;

import java.util.function.IntFunction;

public enum FawnStates implements IdRepresentable {
    NONE(0, "none", 0),
    EATING_START(1, "eating_start", 20),
    EATING(2, "eating", 60),
    EATING_STOP(3, "eating_stop", 20);

    public static final IntFunction<FawnStates> BY_ID = DataSerializerHelper.createLookup(FawnStates.class);
    public static final EntityDataSerializer<FawnStates> STREAM_CODEC = DataSerializerHelper.createSerializer(BY_ID);

    private final int id;
    private final String name;
    private final int animationDuration;

    FawnStates(final int id, final String name, final int animationDuration) {
        this.id = id;
        this.name = name;
        this.animationDuration = animationDuration;
    }

    @Override
    public int id() {
        return this.id;
    }

    @Override
    public String getSerializedName() {
        return this.name;
    }

    public static FawnStates fromName(String name) {
        return StringRepresentable.fromEnum(FawnStates::values).byName(name, NONE);
    }

    public int animationDuration() {
        return this.animationDuration;
    }

}