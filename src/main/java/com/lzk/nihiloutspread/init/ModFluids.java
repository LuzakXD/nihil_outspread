package com.lzk.nihiloutspread.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.client.renderer.RenderType;

import com.lzk.nihiloutspread.NihilOutspread;
import com.lzk.nihiloutspread.fluid.NexusFluid;

import net.minecraft.client.renderer.ItemBlockRenderTypes;

public class ModFluids {
    public static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(BuiltInRegistries.FLUID,
            NihilOutspread.MODID);
    public static final DeferredHolder<Fluid, FlowingFluid> NEXUS = FLUIDS.register("nexus", NexusFluid.Source::new);
    public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_NEXUS = FLUIDS.register("flowing_nexus",
            NexusFluid.Flowing::new);

    @EventBusSubscriber(Dist.CLIENT)
    public static class FluidsClientSideHandler {
        @SubscribeEvent
        public static void clientSetup(FMLClientSetupEvent event) {
            ItemBlockRenderTypes.setRenderLayer(NEXUS.get(), RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer(FLOWING_NEXUS.get(), RenderType.translucent());
        }
    }

    @SubscribeEvent
    public static void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            ModBlocks.NEXUS.get().fluid = NEXUS.get();
            ((BucketItem) ModItems.NEXUS_BUCKET.get()).content = NEXUS.get();
        });
    }

}