package com.lzk.nihiloutspread.init;

import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.fluids.FluidType;

import com.lzk.nihiloutspread.NihilOutspread;
import com.lzk.nihiloutspread.fluid.NexusFluidType;

public class ModFluidTypes {
        public static final DeferredRegister<FluidType> FLUID_TYPES = DeferredRegister.create(
                        NeoForgeRegistries.FLUID_TYPES,
                        NihilOutspread.MODID);
        public static final DeferredHolder<FluidType, FluidType> NEXUS_TYPE = FLUID_TYPES.register("nexus",
                        NexusFluidType::new);
}