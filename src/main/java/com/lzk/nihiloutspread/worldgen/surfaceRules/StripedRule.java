package com.lzk.nihiloutspread.worldgen.surfaceRules;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.KeyDispatchDataCodec;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.SurfaceRules;

public record StripedRule(
        int fromY,
        int toY,
        int bandHeight,
        int gap,
        BlockState block) implements SurfaceRules.RuleSource {

    public static final MapCodec<StripedRule> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Codec.INT.fieldOf("from_y").forGetter(StripedRule::fromY),
            Codec.INT.fieldOf("to_y").forGetter(StripedRule::toY),
            Codec.INT.fieldOf("band_height").forGetter(StripedRule::bandHeight),
            Codec.INT.fieldOf("gap").forGetter(StripedRule::gap),
            BlockState.CODEC.fieldOf("block").forGetter(StripedRule::block))
            .apply(instance, StripedRule::new));

    @Override
    public KeyDispatchDataCodec<? extends SurfaceRules.RuleSource> codec() {
        return new KeyDispatchDataCodec<>(CODEC);
    }

    @Override
    public SurfaceRules.SurfaceRule apply(SurfaceRules.Context context) {
        return (x, y, z) -> {

            if (y < fromY || y > toY) {
                return null;
            }

            int period = bandHeight + gap;
            int offset = Math.floorMod(y - fromY, period);

            if (offset < bandHeight) {
                return block;
            }

            return null;
        };
    }
}
