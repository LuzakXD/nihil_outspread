package com.lzk.nihiloutspread.world.dimension;

import net.neoforged.neoforge.client.event.ViewportEvent;
import net.neoforged.neoforge.client.event.RegisterDimensionSpecialEffectsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;

import com.lzk.nihiloutspread.client.render.*;

public class TheNihilDimension {
	@EventBusSubscriber(Dist.CLIENT)
	public static class TheNihilSpecialEffectsHandler {
		private static final ResourceLocation NIHIL_DIM_ID = ResourceLocation.parse("nihil_outspread:the_nihil");

		private static final double FOG_START_Y = 32.0;
		private static final double FOG_FULL_Y = -16.0;

		private static final TagKey<Biome> BIOME_LESS_FOGGY = TagKey.create(Registries.BIOME,
				ResourceLocation.parse("nihil_outspread:is_less_foggy"));
		private static final TagKey<Biome> BIOME_MORE_FOGGY = TagKey.create(Registries.BIOME,
				ResourceLocation.parse("nihil_outspread:is_more_foggy"));

		private static final float BIOME_LESS_ADD = -0.5F;
		private static final float BIOME_MORE_ADD = 0.4F;

		private static final float BIOME_LESS_OVERFLOW = -0.6F;
		private static final float BIOME_MORE_OVERFLOW = 0.6F;

		private static final float HEIGHT_LERP_SPEED = 0.06F;
		private static final float BIOME_LERP_SPEED = 0.04F;

		private static float smoothedHeightT = 0.0F;
		private static float smoothedBiomeAdd = 0.0F;
		private static float smoothedBiomeOverflow = 0.0F;
		private static ResourceKey<Level> lastLevel = null;

		@SubscribeEvent
		public static void registerDimensionSpecialEffects(RegisterDimensionSpecialEffectsEvent event) {
			event.register(NIHIL_DIM_ID, new NihilSky());
		}

		@SubscribeEvent
		public static void onRenderFog(ViewportEvent.RenderFog event) {
			Minecraft mc = Minecraft.getInstance();
			if (mc.player == null || mc.level == null)
				return;

			if (lastLevel != mc.level.dimension()) {
				smoothedHeightT = 0.0F;
				smoothedBiomeAdd = 0.0F;
				smoothedBiomeOverflow = 0.0F;
				lastLevel = mc.level.dimension();
			}

			if (!mc.level.dimension().location().equals(NIHIL_DIM_ID)) {
				smoothedHeightT = 0.0F;
				smoothedBiomeAdd = 0.0F;
				smoothedBiomeOverflow = 0.0F;
				return;
			}

			double cameraY = event.getCamera().getPosition().y;
			float targetHeightT = (float) Mth.clamp(
					(FOG_START_Y - cameraY) / (FOG_START_Y - FOG_FULL_Y),
					0.0, 1.0);

			smoothedHeightT = Mth.lerp(HEIGHT_LERP_SPEED, smoothedHeightT, targetHeightT);
			if (Math.abs(smoothedHeightT - targetHeightT) < 0.001F)
				smoothedHeightT = targetHeightT;

			Holder<Biome> biome = mc.level.getBiome(mc.player.blockPosition());
			float targetBiomeAdd = 0.0F;
			float targetBiomeOverflow = 0.0F;

			if (biome.is(BIOME_MORE_FOGGY)) {
				targetBiomeAdd = BIOME_MORE_ADD;
				targetBiomeOverflow = BIOME_MORE_OVERFLOW;
			} else if (biome.is(BIOME_LESS_FOGGY)) {
				targetBiomeAdd = BIOME_LESS_ADD;
				targetBiomeOverflow = BIOME_LESS_OVERFLOW;
			}

			smoothedBiomeAdd = Mth.lerp(BIOME_LERP_SPEED, smoothedBiomeAdd, targetBiomeAdd);
			if (Math.abs(smoothedBiomeAdd - targetBiomeAdd) < 0.001F)
				smoothedBiomeAdd = targetBiomeAdd;

			smoothedBiomeOverflow = Mth.lerp(BIOME_LERP_SPEED, smoothedBiomeOverflow, targetBiomeOverflow);
			if (Math.abs(smoothedBiomeOverflow - targetBiomeOverflow) < 0.001F)
				smoothedBiomeOverflow = targetBiomeOverflow;

			float rawT = smoothedHeightT + smoothedBiomeAdd;
			float t = Mth.clamp(rawT, 0.0F, 1.0F);

			if (t <= 0.0F && smoothedBiomeOverflow >= 0.0F) {
				return;
			}

			int renderDistanceChunks = mc.options.getEffectiveRenderDistance();
			float renderDistanceBlocks = renderDistanceChunks * 16.0F;

			float vanillaNear = renderDistanceBlocks * 0.75F;
			float vanillaFar = renderDistanceBlocks;

			float fogNear = renderDistanceBlocks * 0.05F;
			float fogFar = Math.min(renderDistanceBlocks, 192.0F) * 0.5F;

			float overflow = Mth.clamp(smoothedBiomeOverflow, -1.0F, 1.0F);

			if (overflow > 0.0F) {
				fogFar *= (1.0F - overflow * 0.6F);
				fogNear *= (1.0F - overflow * 0.6F);
			} else if (overflow < 0.0F) {
				fogFar = Mth.lerp(-overflow, fogFar, vanillaFar);
				fogNear = Mth.lerp(-overflow, fogNear, vanillaNear);
			}

			float nearPlane = Mth.lerp(t, vanillaNear, fogNear);
			float farPlane = Mth.lerp(t, vanillaFar, fogFar);

			event.setNearPlaneDistance(nearPlane);
			event.setFarPlaneDistance(farPlane);
			event.setCanceled(true);
		}
	}
}