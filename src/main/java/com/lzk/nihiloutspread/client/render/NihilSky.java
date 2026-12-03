package com.lzk.nihiloutspread.client.render;

import com.lzk.nihiloutspread.nihil.mantle.NihilMantleClient;
import com.lzk.nihiloutspread.nihil.mantle.NihilMantleCycle;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexBuffer;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.math.Axis;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.DimensionSpecialEffects;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

public class NihilSky extends DimensionSpecialEffects {

    private static final ResourceLocation STAR_ATLAS = ResourceLocation.fromNamespaceAndPath("nihil_outspread",
            "textures/environment/nihil_stars.png");

    private static final int ATLAS_COLS = 4;
    private static final int ATLAS_ROWS = 4;
    private static final int TOTAL_STARS = 1200;
    private static final float STAR_RADIUS = 100.0F;
    private static final float SKY_RADIUS = 90.0F;
    private static final int SKY_RINGS = 12;
    private static final int SKY_SECTORS = 24;

    private static final float[] BASE_COLOR_SOUL = { 0.000F, 0.109F, 0.112F };
    private static final float[] BASE_COLOR_BLOOD = { 0.141F, 0.000F, 0.016F };
    private static final float[] BASE_COLOR_GAZE = { 0.000F, 0.000F, 0.000F };

    private static final float FOG_COLOR_LERP = 0.02F;

    private static float smoothedFogR = -1.0F;
    private static float smoothedFogG = -1.0F;
    private static float smoothedFogB = -1.0F;
    private static ResourceKey<Level> lastSkyLevel = null;

    private VertexBuffer skyBuffer;
    private VertexBuffer starBuffer;

    public NihilSky() {
        super(Float.NaN, true, SkyType.NORMAL, false, false);
        buildSky();
        buildStars();
    }

    private void buildSky() {
        Tesselator tesselator = Tesselator.getInstance();
        BufferBuilder builder = tesselator.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);

        for (int i = 0; i < SKY_RINGS; i++) {
            float v0 = i / (float) SKY_RINGS;
            float v1 = (i + 1) / (float) SKY_RINGS;

            float phi0 = (float) ((v0 - 0.5) * Math.PI);
            float phi1 = (float) ((v1 - 0.5) * Math.PI);

            float y0 = Mth.sin(phi0) * SKY_RADIUS;
            float y1 = Mth.sin(phi1) * SKY_RADIUS;
            float r0 = Mth.cos(phi0) * SKY_RADIUS;
            float r1 = Mth.cos(phi1) * SKY_RADIUS;

            for (int j = 0; j < SKY_SECTORS; j++) {
                float u0 = j / (float) SKY_SECTORS;
                float u1 = (j + 1) / (float) SKY_SECTORS;

                float theta0 = (float) (u0 * Math.PI * 2.0);
                float theta1 = (float) (u1 * Math.PI * 2.0);

                float x00 = Mth.cos(theta0) * r0;
                float z00 = Mth.sin(theta0) * r0;

                float x10 = Mth.cos(theta1) * r0;
                float z10 = Mth.sin(theta1) * r0;

                float x11 = Mth.cos(theta1) * r1;
                float z11 = Mth.sin(theta1) * r1;

                float x01 = Mth.cos(theta0) * r1;
                float z01 = Mth.sin(theta0) * r1;

                builder.addVertex(x00, y0, z00).setColor(1.0F, 1.0F, 1.0F, 1.0F);
                builder.addVertex(x10, y0, z10).setColor(1.0F, 1.0F, 1.0F, 1.0F);
                builder.addVertex(x11, y1, z11).setColor(1.0F, 1.0F, 1.0F, 1.0F);
                builder.addVertex(x01, y1, z01).setColor(1.0F, 1.0F, 1.0F, 1.0F);
            }
        }

        skyBuffer = new VertexBuffer(VertexBuffer.Usage.STATIC);
        skyBuffer.bind();
        skyBuffer.upload(builder.buildOrThrow());
        VertexBuffer.unbind();
    }

    private void buildStars() {
        RandomSource random = RandomSource.create(10842L);

        Tesselator tesselator = Tesselator.getInstance();
        BufferBuilder builder = tesselator.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);

        int placed = 0;
        int safety = 0;

        while (placed < TOTAL_STARS && safety < TOTAL_STARS * 4) {
            safety++;

            float x = random.nextFloat() * 2.0F - 1.0F;
            float y = random.nextFloat() * 2.0F - 1.0F;
            float z = random.nextFloat() * 2.0F - 1.0F;

            float lenSq = x * x + y * y + z * z;
            if (lenSq < 0.05F || lenSq > 1.0F)
                continue;

            float len = (float) Math.sqrt(lenSq);
            x /= len;
            y /= len;
            z /= len;

            float size = 3.0F + random.nextFloat() * 0.35F;

            int cell = random.nextInt(ATLAS_COLS * ATLAS_ROWS);
            int cellX = cell % ATLAS_COLS;
            int cellY = cell / ATLAS_COLS;

            float u0 = cellX / (float) ATLAS_COLS;
            float v0 = cellY / (float) ATLAS_ROWS;
            float u1 = (cellX + 1) / (float) ATLAS_COLS;
            float v1 = (cellY + 1) / (float) ATLAS_ROWS;

            float rx, ry, rz;
            if (Math.abs(y) < 0.99F) {
                rx = z;
                ry = 0.0F;
                rz = -x;
                float rlen = (float) Math.sqrt(rx * rx + rz * rz);
                rx /= rlen;
                rz /= rlen;
            } else {
                rx = 1.0F;
                ry = 0.0F;
                rz = 0.0F;
            }

            float ux = y * rz - z * ry;
            float uy = z * rx - x * rz;
            float uz = x * ry - y * rx;

            float cx = x * STAR_RADIUS;
            float cy = y * STAR_RADIUS;
            float cz = z * STAR_RADIUS;

            addStarQuad(builder, cx, cy, cz,
                    rx, ry, rz, ux, uy, uz,
                    size, u0, v0, u1, v1);

            placed++;
        }

        starBuffer = new VertexBuffer(VertexBuffer.Usage.STATIC);
        starBuffer.bind();
        starBuffer.upload(builder.buildOrThrow());
        VertexBuffer.unbind();
    }

    private static void addStarQuad(BufferBuilder builder,
            float cx, float cy, float cz,
            float rx, float ry, float rz,
            float ux, float uy, float uz,
            float size,
            float u0, float v0, float u1, float v1) {

        float trX = cx + (rx + ux) * size;
        float trY = cy + (ry + uy) * size;
        float trZ = cz + (rz + uz) * size;

        float tlX = cx + (-rx + ux) * size;
        float tlY = cy + (-ry + uy) * size;
        float tlZ = cz + (-rz + uz) * size;

        float blX = cx + (-rx - ux) * size;
        float blY = cy + (-ry - uy) * size;
        float blZ = cz + (-rz - uz) * size;

        float brX = cx + (rx - ux) * size;
        float brY = cy + (ry - uy) * size;
        float brZ = cz + (rz - uz) * size;

        builder.addVertex(trX, trY, trZ).setUv(u1, v0);
        builder.addVertex(tlX, tlY, tlZ).setUv(u0, v0);
        builder.addVertex(blX, blY, blZ).setUv(u0, v1);
        builder.addVertex(brX, brY, brZ).setUv(u1, v1);
    }

    @Override
    public Vec3 getBrightnessDependentFogColor(Vec3 color, float sunHeight) {
        return color;
    }

    @Override
    public boolean isFoggyAt(int x, int z) {
        return false;
    }

    @Override
    public boolean renderSky(ClientLevel level, int ticks, float partialTick,
            Matrix4f modelViewMatrix, Camera camera,
            Matrix4f projectionMatrix, boolean isFoggy,
            Runnable setupFog) {

        if (lastSkyLevel != level.dimension()) {
            smoothedFogR = -1.0F;
            smoothedFogG = -1.0F;
            smoothedFogB = -1.0F;
            lastSkyLevel = level.dimension();
        }

        NihilMantleCycle.MantleWeights weights = NihilMantleClient.getWeights();

        float skyR = BASE_COLOR_SOUL[0] * weights.soul()
                + BASE_COLOR_BLOOD[0] * weights.blood()
                + BASE_COLOR_GAZE[0] * weights.gaze();
        float skyG = BASE_COLOR_SOUL[1] * weights.soul()
                + BASE_COLOR_BLOOD[1] * weights.blood()
                + BASE_COLOR_GAZE[1] * weights.gaze();
        float skyB = BASE_COLOR_SOUL[2] * weights.soul()
                + BASE_COLOR_BLOOD[2] * weights.blood()
                + BASE_COLOR_GAZE[2] * weights.gaze();

        double cameraY = camera.getPosition().y;

        if (cameraY < 32.0) {
            int fogInt = level.getBiome(
                    BlockPos.containing(camera.getPosition())).value().getFogColor();

            float darken = 0.80F;

            float targetFogR = ((fogInt >> 16) & 0xFF) / 255.0F * darken;
            float targetFogG = ((fogInt >> 8) & 0xFF) / 255.0F * darken;
            float targetFogB = (fogInt & 0xFF) / 255.0F * darken;

            if (smoothedFogR < 0.0F) {
                smoothedFogR = targetFogR;
                smoothedFogG = targetFogG;
                smoothedFogB = targetFogB;
            } else {
                float frameLerp = Mth.clamp(
                        1.0F - (float) Math.pow(1.0F - FOG_COLOR_LERP, Math.max(partialTick, 0.05F)),
                        0.0F, 1.0F);
                smoothedFogR = Mth.lerp(frameLerp, smoothedFogR, targetFogR);
                smoothedFogG = Mth.lerp(frameLerp, smoothedFogG, targetFogG);
                smoothedFogB = Mth.lerp(frameLerp, smoothedFogB, targetFogB);
            }

            float fogBlend = (float) Mth.clamp((32.0 - cameraY) / 8.0, 0.0, 1.0);

            skyR = Mth.lerp(fogBlend, skyR, smoothedFogR);
            skyG = Mth.lerp(fogBlend, skyG, smoothedFogG);
            skyB = Mth.lerp(fogBlend, skyB, smoothedFogB);
        }

        drawSkyDome(camera, projectionMatrix, skyR, skyG, skyB);
        drawStars(partialTick, camera, projectionMatrix, weights);

        RenderSystem.depthMask(true);
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();

        return true;
    }

    private void drawSkyDome(Camera camera, Matrix4f projectionMatrix,
            float skyR, float skyG, float skyB) {
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        RenderSystem.setShaderColor(skyR, skyG, skyB, 1.0F);
        RenderSystem.depthMask(false);
        RenderSystem.disableCull();

        PoseStack poseStack = new PoseStack();
        poseStack.mulPose(new Quaternionf(camera.rotation()).conjugate());

        skyBuffer.bind();
        skyBuffer.drawWithShader(poseStack.last().pose(), projectionMatrix,
                GameRenderer.getPositionColorShader());
        VertexBuffer.unbind();

        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
    }

    private void drawStars(float partialTick, Camera camera,
            Matrix4f projectionMatrix, NihilMantleCycle.MantleWeights weights) {
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderTexture(0, STAR_ATLAS);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.depthMask(false);
        RenderSystem.disableCull();

        float starAlpha = 0.10F * weights.soul()
                + 0.33F * weights.blood()
                + 1.00F * weights.gaze();

        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, starAlpha);

        float smoothTime = (NihilMantleClient.getLocalTime() + partialTick)
                % NihilMantleCycle.TOTAL_CYCLE;
        float skyAngle = (smoothTime / (float) NihilMantleCycle.TOTAL_CYCLE) * 360.0F;

        PoseStack poseStack = new PoseStack();
        poseStack.mulPose(new Quaternionf(camera.rotation()).conjugate());

        float diagonal = 45.0F;

        poseStack.mulPose(Axis.YP.rotationDegrees(-90.0F + diagonal));
        poseStack.mulPose(Axis.XP.rotationDegrees(skyAngle));
        poseStack.mulPose(Axis.ZP.rotationDegrees(90.0F));

        starBuffer.bind();
        starBuffer.drawWithShader(poseStack.last().pose(), projectionMatrix,
                GameRenderer.getPositionTexShader());
        VertexBuffer.unbind();

        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.disableBlend();
        RenderSystem.depthMask(true);
        RenderSystem.enableCull();
    }
}