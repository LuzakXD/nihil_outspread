package com.lzk.nihiloutspread.worldgen.tree.decorator;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.lzk.nihiloutspread.init.ModFeatures;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public class BasePlacedFeatureDecorator extends TreeDecorator {

    public static final MapCodec<BasePlacedFeatureDecorator> CODEC = RecordCodecBuilder.mapCodec(instance -> instance
            .group(
                    PlacedFeature.CODEC.fieldOf("feature").forGetter(d -> d.feature))
            .apply(instance, BasePlacedFeatureDecorator::new));

    private final Holder<PlacedFeature> feature;

    public BasePlacedFeatureDecorator(Holder<PlacedFeature> feature) {
        this.feature = feature;
    }

    @Override
    protected TreeDecoratorType<?> type() {
        return ModFeatures.PLACED_FEATURE_DECORATOR.get();
    }

    @Override
    public void place(Context context) {
        BlockPos trunkOrigin = findTrunkBase(context);
        if (trunkOrigin == null) {
            return;
        }

        if (!(context.level() instanceof WorldGenLevel worldGenLevel)) {
            return;
        }

        RandomSource random = context.random();
        PlacedFeature placedFeature = this.feature.value();

        List<BlockPos> offsets = getAroundTrunkOffsets(random);
        int placedCount = 0;
        int maxPlacements = 2;

        for (BlockPos offset : offsets) {
            BlockPos[] verticalCandidates = new BlockPos[] {
                    trunkOrigin.offset(offset),
                    trunkOrigin.offset(offset).above(),
                    trunkOrigin.offset(offset).below()
            };

            boolean placedHere = false;
            for (BlockPos candidate : verticalCandidates) {
                if (placedFeature.place(
                        worldGenLevel,
                        worldGenLevel.getLevel().getChunkSource().getGenerator(),
                        random,
                        candidate)) {
                    placedHere = true;
                    break;
                }
            }

            if (placedHere) {
                placedCount++;
                if (placedCount >= maxPlacements) {
                    break;
                }
            }
        }
    }

    private BlockPos findTrunkBase(Context context) {
        return context.logs().stream()
                .min(Comparator.comparingInt(BlockPos::getY))
                .orElseGet(() -> context.roots().stream()
                        .min(Comparator.comparingInt(BlockPos::getY))
                        .orElse(null));
    }

    private List<BlockPos> getAroundTrunkOffsets(RandomSource random) {
        List<BlockPos> offsets = new ArrayList<>(List.of(
                new BlockPos(1, 0, 0),
                new BlockPos(-1, 0, 0),
                new BlockPos(0, 0, 1),
                new BlockPos(0, 0, -1),
                new BlockPos(1, 0, 1),
                new BlockPos(1, 0, -1),
                new BlockPos(-1, 0, 1),
                new BlockPos(-1, 0, -1)));

        for (int i = offsets.size() - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            BlockPos temp = offsets.get(i);
            offsets.set(i, offsets.get(j));
            offsets.set(j, temp);
        }

        return offsets;
    }
}