package com.dreamlands.common.entity.animal;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public record CatData(CatType type) {
    public static final Codec<CatData> CODEC = RecordCodecBuilder.create((instance) -> {
        return instance.group(CatType.CODEC.fieldOf("type").orElse(CatType.ORANGE).forGetter((data) -> {
            return data.type;
        })).apply(instance, CatData::new);
    });

    public CatData(CatType type) {
        this.type = type;
    }

    public CatData setType(CatType type) {
        return new CatData(type);
    }

}