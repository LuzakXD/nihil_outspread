package com.lzk.nihiloutspread.worldgen.foliage;

import java.util.ArrayList;
import java.util.List;

import com.lzk.nihiloutspread.init.ModBlocks;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;

public class BloodbarkFoliagePlacer extends FoliagePlacer {

    public static final MapCodec<BloodbarkFoliagePlacer> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            IntProvider.codec(0, 16).fieldOf("radius").forGetter(p -> p.radius),
            IntProvider.codec(0, 16).fieldOf("offset").forGetter(p -> p.offset),
            Codec.floatRange(0.0f, 1.0f).fieldOf("bloodspine_chance").forGetter(p -> p.bloodspineChance),
            Codec.BOOL.fieldOf("is_small").forGetter(p -> p.isSmall)).apply(instance, BloodbarkFoliagePlacer::new));

    private final boolean isSmall;
    private final float bloodspineChance;

    public BloodbarkFoliagePlacer(IntProvider radius, IntProvider offset,
            float bloodspineChance,
            boolean isSmall) {
        super(radius, offset);
        this.isSmall = isSmall;
        this.bloodspineChance = bloodspineChance;
    }

    @Override
    protected FoliagePlacerType<?> type() {
        return com.lzk.nihiloutspread.init.ModFeatures.BLOODBARK_FOLIAGE_PLACER.get();
    }

    @Override
    protected void createFoliage(LevelSimulatedReader level,
            FoliagePlacer.FoliageSetter blockSetter,
            RandomSource random,
            TreeConfiguration config,
            int maxFreeTreeHeight,
            FoliagePlacer.FoliageAttachment attachment,
            int foliageHeight,
            int radius,
            int offset) {

        BlockPos basePos = attachment.pos();

        for (int yOffset = -5; yOffset <= 3; yOffset++) {
            List<BlockPos> layerOffsets = getLayerOffsets(yOffset);

            for (BlockPos layerOffset : layerOffsets) {
                int dx = isSmall ? layerOffset.getX() / 2 : layerOffset.getX();
                int dz = isSmall ? layerOffset.getZ() / 2 : layerOffset.getZ();
                int dy = isSmall ? -(yOffset / 2) : -yOffset - 1;

                BlockPos leafPos = basePos.offset(dx, dy, dz);

                FoliagePlacer.tryPlaceLeaf(level, blockSetter, random, config, leafPos);
            }
        }

        int topDy = isSmall ? -(-5 / 2) + -2 : -(-5) - 1 + -2;
        BlockPos topCenterPos = basePos.offset(0, topDy, 0);

        if (random.nextFloat() < bloodspineChance
                && level.isStateAtPosition(topCenterPos, state -> state.isAir() || state.canBeReplaced())) {
            blockSetter.set(topCenterPos, ModBlocks.BLOODSPINE.get().defaultBlockState());
        }
    }

    private List<BlockPos> getLayerOffsets(int y) {
        List<BlockPos> list = new ArrayList<>();
        switch (y) {
            case -5 -> {
                list.add(new BlockPos(0, 0, -5));
                list.add(new BlockPos(0, 0, 5));
                list.add(new BlockPos(0, 0, -6));
                list.add(new BlockPos(0, 0, 6));
                list.add(new BlockPos(-5, 0, 0));
                list.add(new BlockPos(5, 0, 0));
                list.add(new BlockPos(-6, 0, 0));
                list.add(new BlockPos(6, 0, 0));
            }
            case -4 -> {
                list.add(new BlockPos(0, 0, -6));
                list.add(new BlockPos(0, 0, -2));
                list.add(new BlockPos(0, 0, -3));
                list.add(new BlockPos(0, 0, 2));
                list.add(new BlockPos(0, 0, 6));
                list.add(new BlockPos(0, 0, 3));
                list.add(new BlockPos(-6, 0, 0));
                list.add(new BlockPos(-2, 0, 0));
                list.add(new BlockPos(-3, 0, 0));
                list.add(new BlockPos(2, 0, 0));
                list.add(new BlockPos(6, 0, 0));
                list.add(new BlockPos(3, 0, 0));
            }
            case -3 -> {
                list.add(new BlockPos(0, 0, -6));
                list.add(new BlockPos(0, 0, -3));
                list.add(new BlockPos(0, 0, 3));
                list.add(new BlockPos(0, 0, 6));
                list.add(new BlockPos(-6, 0, 0));
                list.add(new BlockPos(-3, 0, 0));
                list.add(new BlockPos(3, 0, 0));
                list.add(new BlockPos(6, 0, 0));
            }
            case -2 -> {
                for (int z : new int[] { -6, -5, -3, -1, 0, 1, 3, 5, 6 })
                    list.add(new BlockPos(0, 0, z));
                for (int x : new int[] { -6, -5, -3, -1, 0, 1, 3, 5, 6 })
                    list.add(new BlockPos(x, 0, 0));
            }
            case -1 -> {
                for (int i = -5; i <= 5; i++) {
                    list.add(new BlockPos(i, 0, 0));
                    list.add(new BlockPos(0, 0, i));
                }
                for (int x = -1; x <= 1; x++) {
                    for (int z = -1; z <= 1; z++) {
                        list.add(new BlockPos(x, 0, z));
                    }
                }
            }
            case 0 -> {
                list.add(new BlockPos(0, 0, -2));
                list.add(new BlockPos(0, 0, 2));
                for (int x : new int[] { -2, -1, 1, 2 })
                    list.add(new BlockPos(x, 0, 0));
                for (int x = -1; x <= 1; x++) {
                    list.add(new BlockPos(x, 0, -1));
                    list.add(new BlockPos(x, 0, 1));
                }
            }
            case 1 -> {
                list.add(new BlockPos(0, 0, -1));
                list.add(new BlockPos(0, 0, 1));
                list.add(new BlockPos(-1, 0, 0));
                list.add(new BlockPos(1, 0, 0));

                list.add(new BlockPos(4, 0, 4));
                list.add(new BlockPos(-4, 0, -4));
                list.add(new BlockPos(4, 0, -4));
                list.add(new BlockPos(-4, 0, 4));
            }
            case 2 -> {
                list.add(new BlockPos(0, 0, -2));
                list.add(new BlockPos(0, 0, 2));
                for (int x : new int[] { -2, -1, 1, 2 })
                    list.add(new BlockPos(x, 0, 0));
                for (int x = -1; x <= 1; x++) {
                    list.add(new BlockPos(x, 0, -1));
                    list.add(new BlockPos(x, 0, 1));
                }

                for (int z : new int[] { -5, 5 })
                    list.add(new BlockPos(0, 0, z));
                for (int x : new int[] { -5, 5 })
                    list.add(new BlockPos(x, 0, 0));

                list.add(new BlockPos(4, 0, 4));
                list.add(new BlockPos(-4, 0, -4));
                list.add(new BlockPos(4, 0, -4));
                list.add(new BlockPos(-4, 0, 4));

                list.add(new BlockPos(3, 0, 4));
                list.add(new BlockPos(-3, 0, -4));
                list.add(new BlockPos(3, 0, -4));
                list.add(new BlockPos(-3, 0, 4));
                list.add(new BlockPos(4, 0, 3));
                list.add(new BlockPos(-4, 0, -3));
                list.add(new BlockPos(4, 0, -3));
                list.add(new BlockPos(-4, 0, 3));

            }
            case 3 -> {
                for (int z : new int[] { -5, -4, -3, -2, 2, 3, 4, 5 })
                    list.add(new BlockPos(0, 0, z));
                for (int x : new int[] { -5, -4, -3, -2, 2, 3, 4, 5 })
                    list.add(new BlockPos(x, 0, 0));

                for (int z = 1; z <= 4; z++) {
                    int minX = Math.max(1, z - 1);
                    int maxX;
                    if (z == 4) {
                        maxX = 3;
                    } else {
                        maxX = Math.min(z + 1, 4);
                    }
                    for (int x = minX; x <= maxX; x++) {
                        list.add(new BlockPos(x, 0, z));
                        list.add(new BlockPos(-x, 0, z));
                        list.add(new BlockPos(x, 0, -z));
                        list.add(new BlockPos(-x, 0, -z));
                    }
                }
            }
        }
        return list;
    }

    @Override
    public int foliageHeight(RandomSource random, int trunkHeight, TreeConfiguration config) {
        return 9;
    }

    @Override
    protected boolean shouldSkipLocation(RandomSource random, int localX, int localY, int localZ, int radius,
            boolean doubleTrunk) {
        return false;
    }
}