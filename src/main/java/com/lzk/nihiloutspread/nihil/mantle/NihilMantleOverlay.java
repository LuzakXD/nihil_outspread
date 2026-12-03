package com.lzk.nihiloutspread.nihil.mantle;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.Level;

@EventBusSubscriber(Dist.CLIENT)
public class NihilMantleOverlay {

    private static final float SKY_FACTOR_LERP = 0.05F;

    private static float smoothedSkyFactor = -1.0F;
    private static ResourceKey<Level> lastOverlayLevel = null;

    @SubscribeEvent
    public static void onRenderGui(RenderGuiEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null)
            return;

        if (!mc.level.dimension().location().equals(ResourceLocation.parse("nihil_outspread:the_nihil"))) {
            return;
        }

        NihilMantleCycle.MantleWeights weights = NihilMantleClient.getWeights();

        int soulColor = 0x1A006D70;
        int bloodColor = 0x1A8D0010;
        int gazeColor = 0x1A000000;

        int r = (int) (((soulColor >> 16) & 0xFF) * weights.soul() + ((bloodColor >> 16) & 0xFF) * weights.blood()
                + ((gazeColor >> 16) & 0xFF) * weights.gaze());
        int g = (int) (((soulColor >> 8) & 0xFF) * weights.soul() + ((bloodColor >> 8) & 0xFF) * weights.blood()
                + ((gazeColor >> 8) & 0xFF) * weights.gaze());
        int b = (int) ((soulColor & 0xFF) * weights.soul() + (bloodColor & 0xFF) * weights.blood()
                + (gazeColor & 0xFF) * weights.gaze());

        BlockPos playerPos = mc.player.blockPosition();
        int skyLight = mc.level.getBrightness(LightLayer.SKY, playerPos);
        float targetSkyFactor = skyLight / 15.0F;

        if (lastOverlayLevel != mc.level.dimension()) {
            smoothedSkyFactor = -1.0F;
            lastOverlayLevel = mc.level.dimension();
        }

        if (smoothedSkyFactor < 0.0F) {
            smoothedSkyFactor = targetSkyFactor;
        } else {
            smoothedSkyFactor = Mth.lerp(SKY_FACTOR_LERP, smoothedSkyFactor, targetSkyFactor);
            if (Math.abs(smoothedSkyFactor - targetSkyFactor) < 0.001F)
                smoothedSkyFactor = targetSkyFactor;
        }

        if (smoothedSkyFactor <= 0.0F)
            return;

        float skyFactor = smoothedSkyFactor * smoothedSkyFactor;
        skyFactor = skyFactor * 0.9F + 0.10F;

        int a = (int) ((((soulColor >> 24) & 0xFF) * weights.soul()
                + ((bloodColor >> 24) & 0xFF) * weights.blood()
                + ((gazeColor >> 24) & 0xFF) * weights.gaze()) * skyFactor);

        int finalColor = (a << 24) | (r << 16) | (g << 8) | b;

        GuiGraphics guiGraphics = event.getGuiGraphics();
        guiGraphics.fill(0, 0, guiGraphics.guiWidth(), guiGraphics.guiHeight(), finalColor);
    }
}