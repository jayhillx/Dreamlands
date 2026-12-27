package com.dreamlands.core.init;

import com.dreamlands.Dreamlands;
import com.dreamlands.common.effect.DreamingEffect;
import com.dreamlands.common.effect.SleepyEffect;
import com.dreamlands.core.registry.Registration;
import com.dreamlands.core.registry.RegistryEntry;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;

public class DreamEffects {
    public static final Registration<MobEffect> EFFECTS = Registration.create(Registries.MOB_EFFECT, Dreamlands.modId);

    public static final RegistryEntry<MobEffect> SLEEPY = EFFECTS.register("sleepy", SleepyEffect::new);
    public static final RegistryEntry<MobEffect> DREAMING = EFFECTS.register("dreaming", DreamingEffect::new);

}