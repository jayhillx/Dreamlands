package com.dreamlands.common.entity.animal;

import net.minecraft.Util;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;

import java.util.Arrays;

public enum CatType implements StringRepresentable {
    ORANGE("orange"),
    ORANGE_TABBY("orange_tabby"),
    BROWN("brown"),
    BLACK("black"),
    TUXEDO("tuxedo"),
    BRITISH_SHORTHAIR("british_shorthair"),
    SIAMESE("siamese"),
    CALICO("calico"),
    WHITE("white");

    public static final EnumCodec<CatType> CODEC = StringRepresentable.fromEnum(CatType::values);
    private final String type;

    CatType(String type) {
        this.type = type;
    }

    @Override
    public String getSerializedName() {
        return this.type;
    }

    public static CatType byType(String name) {
        return CODEC.byName(name, ORANGE);
    }

    public static CatType getRandomVariant(RandomSource random) {
        CatType[] types = Arrays.stream(values()).toArray(CatType[]::new);
        return Util.getRandom(types, random);
    }

}