package com.lzk.nihiloutspread.mixin;

import com.lzk.nihiloutspread.init.ModFluids;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.block.LiquidBlockRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LiquidBlockRenderer.class)
public abstract class NexusFluidUvMixin {

    @Unique
    private static final int THE_NIHIL_TILE_SIZE = 10;

    @Unique
    private static final float THE_NIHIL_TILE_SCALE = 1.0F / THE_NIHIL_TILE_SIZE;

    @Unique
    private static final ResourceLocation THE_NIHIL_STILL_TEXTURE = ResourceLocation
            .fromNamespaceAndPath("nihil_outspread", "block/nihil/nexus_fluid");

    @Unique
    private static final ResourceLocation THE_NIHIL_FLOW_TEXTURE = ResourceLocation
            .fromNamespaceAndPath("nihil_outspread", "block/nihil/nexus_fluid");

    @Unique
    private static final ThreadLocal<int[]> THE_NIHIL_ORIGIN = new ThreadLocal<>();

    @Inject(method = "tesselate", at = @At("HEAD"))
    private void the_nihil$begin(BlockAndTintGetter level, BlockPos pos, VertexConsumer output,
            BlockState blockState, FluidState fluidState, CallbackInfo ci) {
        if (the_nihil$isNexus(fluidState)) {
            THE_NIHIL_ORIGIN.set(new int[] { pos.getX(), pos.getZ() });
        } else {
            THE_NIHIL_ORIGIN.remove();
        }
    }

    @Inject(method = "tesselate", at = @At("RETURN"))
    private void the_nihil$end(BlockAndTintGetter level, BlockPos pos, VertexConsumer output,
            BlockState blockState, FluidState fluidState, CallbackInfo ci) {
        THE_NIHIL_ORIGIN.remove();
    }

    @Redirect(method = "tesselate", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;getU0()F"))
    private float the_nihil$u0(TextureAtlasSprite sprite) {
        return the_nihil$replace(sprite, 0.0F, 0.0F, sprite.getU0(), true);
    }

    @Redirect(method = "tesselate", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;getU1()F"))
    private float the_nihil$u1(TextureAtlasSprite sprite) {
        return the_nihil$replace(sprite, 1.0F, 0.0F, sprite.getU1(), true);
    }

    @Redirect(method = "tesselate", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;getV0()F"))
    private float the_nihil$v0(TextureAtlasSprite sprite) {
        return the_nihil$replace(sprite, 0.0F, 0.0F, sprite.getV0(), false);
    }

    @Redirect(method = "tesselate", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;getV1()F"))
    private float the_nihil$v1(TextureAtlasSprite sprite) {
        return the_nihil$replace(sprite, 0.0F, 1.0F, sprite.getV1(), false);
    }

    @Redirect(method = "tesselate", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;getU(F)F"))
    private float the_nihil$flowU(TextureAtlasSprite sprite, float localU) {
        return the_nihil$replace(sprite, localU, 0.0F, sprite.getU(localU), true);
    }

    @Redirect(method = "tesselate", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;getV(F)F"))
    private float the_nihil$flowV(TextureAtlasSprite sprite, float localV) {
        return the_nihil$replace(sprite, 0.0F, localV, sprite.getV(localV), false);
    }

    @Unique
    private static float the_nihil$replace(TextureAtlasSprite sprite,
            float localU, float localV,
            float original, boolean isU) {
        int[] origin = THE_NIHIL_ORIGIN.get();
        if (origin == null || !the_nihil$isNexusTexture(sprite)) {
            return original;
        }

        float local = isU ? localU : localV;
        local = Math.max(0.0F, Math.min(1.0F, local));

        int world = isU ? origin[0] : origin[1];
        int tile = Math.floorMod(world, THE_NIHIL_TILE_SIZE);

        float coord = (tile + local) * THE_NIHIL_TILE_SCALE;

        return isU ? sprite.getU(coord) : sprite.getV(coord);
    }

    @Unique
    private static boolean the_nihil$isNexus(FluidState state) {
        return state.getType() == ModFluids.NEXUS.get()
                || state.getType() == ModFluids.FLOWING_NEXUS.get();
    }

    @Unique
    private static boolean the_nihil$isNexusTexture(TextureAtlasSprite sprite) {
        ResourceLocation name = sprite.contents().name();
        return THE_NIHIL_STILL_TEXTURE.equals(name) || THE_NIHIL_FLOW_TEXTURE.equals(name);
    }
}