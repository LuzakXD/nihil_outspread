package com.lzk.nihiloutspread.fluid;

import org.joml.Vector3f;

import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Camera;

import com.mojang.blaze3d.systems.RenderSystem;
import com.lzk.nihiloutspread.init.ModFluidTypes;
import com.mojang.blaze3d.shaders.FogShape;

@EventBusSubscriber
public class NexusFluidType extends FluidType {
    public NexusFluidType() {
        super(FluidType.Properties.create()
                .fallDistanceModifier(0F)
                .canExtinguish(true)
                .supportsBoating(true)
                .canHydrate(false)
                .motionScale(-0.014D).lightLevel(7)
                .sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL)
                .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)
                .sound(SoundActions.FLUID_VAPORIZE, SoundEvents.FIRE_EXTINGUISH));
    }

    @SubscribeEvent
    public static void registerFluidTypeExtensions(RegisterClientExtensionsEvent event) {
        event.registerFluidType(new IClientFluidTypeExtensions() {
            private static final ResourceLocation STILL_TEXTURE = ResourceLocation
                    .parse("nihil_outspread:block/nexus_fluid");
            private static final ResourceLocation FLOWING_TEXTURE = ResourceLocation
                    .parse("nihil_outspread:block/nexus_fluid");
            private static final ResourceLocation RENDER_OVERLAY_TEXTURE = ResourceLocation
                    .parse("nihil_outspread:textures/nexus_fluid_overlay.png");

            @Override
            public ResourceLocation getStillTexture() {
                return STILL_TEXTURE;
            }

            @Override
            public ResourceLocation getFlowingTexture() {
                return FLOWING_TEXTURE;
            }

            @Override
            public ResourceLocation getRenderOverlayTexture(Minecraft mc) {
                return RENDER_OVERLAY_TEXTURE;
            }

            @Override
            public Vector3f modifyFogColor(Camera camera, float partialTick, ClientLevel level, int renderDistance,
                    float darkenWorldAmount, Vector3f fluidFogColor) {
                return new Vector3f(0.031372549f, 0.031372549f, 0.031372549f);
            }

            @Override
            public void modifyFogRender(Camera camera, FogRenderer.FogMode mode, float renderDistance,
                    float partialTick, float nearDistance, float farDistance, FogShape shape) {
                RenderSystem.setShaderFogShape(FogShape.SPHERE);
                RenderSystem.setShaderFogStart(0f);
                RenderSystem.setShaderFogEnd(Math.min(48f, renderDistance));
            }
        }, ModFluidTypes.NEXUS_TYPE.get());
    }
}