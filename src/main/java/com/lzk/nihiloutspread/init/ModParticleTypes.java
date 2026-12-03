package com.lzk.nihiloutspread.init;

import com.lzk.nihiloutspread.NihilOutspread;

public class ModParticleTypes {
        public static final net.neoforged.neoforge.registries.DeferredRegister<net.minecraft.core.particles.ParticleType<?>> PARTICLE_TYPES = net.neoforged.neoforge.registries.DeferredRegister
                        .create(net.minecraft.core.registries.Registries.PARTICLE_TYPE, NihilOutspread.MODID);

        public static final net.neoforged.neoforge.registries.DeferredHolder<net.minecraft.core.particles.ParticleType<?>, net.minecraft.core.particles.SimpleParticleType> SWIRLING_PETALS = PARTICLE_TYPES
                        .register("swirling_petals", () -> new net.minecraft.core.particles.SimpleParticleType(false));
}