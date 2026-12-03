package com.lzk.nihiloutspread.fluid;

import net.neoforged.neoforge.fluids.BaseFlowingFluid;

import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.core.particles.ParticleTypes;

import com.lzk.nihiloutspread.init.*;

import net.minecraft.core.particles.ParticleOptions;

public abstract class NexusFluid extends BaseFlowingFluid {
    public static final BaseFlowingFluid.Properties PROPERTIES = new BaseFlowingFluid.Properties(
            () -> ModFluidTypes.NEXUS_TYPE.get(),
            () -> ModFluids.NEXUS.get(),
            () -> ModFluids.FLOWING_NEXUS.get())
            .explosionResistance(100f).tickRate(10)
            .bucket(() -> ModItems.NEXUS_BUCKET.get())
            .block(() -> (LiquidBlock) ModBlocks.NEXUS.get());

    private NexusFluid() {
        super(PROPERTIES);
    }

    @Override
    public ParticleOptions getDripParticle() {
        return ParticleTypes.ASH;
    }

    public static class Source extends NexusFluid {
        public int getAmount(FluidState state) {
            return 8;
        }

        public boolean isSource(FluidState state) {
            return true;
        }
    }

    public static class Flowing extends NexusFluid {
        protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
            super.createFluidStateDefinition(builder);
            builder.add(LEVEL);
        }

        public int getAmount(FluidState state) {
            return state.getValue(LEVEL);
        }

        public boolean isSource(FluidState state) {
            return false;
        }
    }
}