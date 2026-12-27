package com.dreamlands.core.init;

import com.dreamlands.Dreamlands;
import com.dreamlands.client.particle.FallingLeafParticle;
import com.dreamlands.core.registry.Registration;
import com.dreamlands.core.registry.RegistryEntry;
import com.dreamlands.platform.event.client.ParticleTypeRegistryEvent;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;

public class DreamParticleTypes {
    public static Registration<ParticleType<?>> PARTICLES = Registration.create(Registries.PARTICLE_TYPE, Dreamlands.modId);

    public static final RegistryEntry<SimpleParticleType> ASPEN_LEAF = register("aspen_leaf");

    private static RegistryEntry<SimpleParticleType> register(String name) {
        return PARTICLES.register(name, () -> new SimpleParticleType(false));
    }

    public static void registerParticleTypes(ParticleTypeRegistryEvent registry) {
        registry.accept(ASPEN_LEAF.get(), FallingLeafParticle.LeavesProvider::new);
    }

}