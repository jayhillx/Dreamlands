/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.platform.event.client;

import com.dreamlands.platform.event.Event;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;

import java.util.function.BiConsumer;

public class ParticleTypeRegistryEvent extends Event {
    private final BiConsumer<ParticleType<?>, SpriteParticleRegistration<?>> registry;

    public ParticleTypeRegistryEvent(BiConsumer<ParticleType<?>, SpriteParticleRegistration<?>> registry) {
        this.registry = registry;
    }

    public <T extends ParticleOptions> void accept(ParticleType<T> particleType, SpriteParticleRegistration<T> registration) {
        this.registry.accept(particleType, registration);
    }

    @FunctionalInterface
    public interface SpriteParticleRegistration<T extends ParticleOptions> {
        ParticleProvider<T> create(SpriteSet spriteSet);
    }

}