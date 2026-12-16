package com.lzk.nihiloutspread.init;

import com.lzk.nihiloutspread.NihilOutspread;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

public class ModTags {
        public static class Blocks {
                public static final TagKey<Block> DIRTY_BLOCKS = TagKey.create(
                                Registries.BLOCK,
                                ResourceLocation.fromNamespaceAndPath(NihilOutspread.MODID, "dirty_blocks"));

                public static final TagKey<Block> MOSSY_BLOCKS = TagKey.create(
                                Registries.BLOCK,
                                ResourceLocation.fromNamespaceAndPath(NihilOutspread.MODID, "mossy_blocks"));

                public static final TagKey<Block> CORRUPTIBLE_TO_NIHIL_GRASS = TagKey.create(
                                Registries.BLOCK,
                                ResourceLocation.fromNamespaceAndPath(NihilOutspread.MODID,
                                                "corruptible_to_nihil_grass"));

                public static final TagKey<Block> CORRUPTIBLE_TO_NIHIL_DIRT = TagKey.create(
                                Registries.BLOCK,
                                ResourceLocation.fromNamespaceAndPath(NihilOutspread.MODID,
                                                "corruptible_to_nihil_dirt"));

                public static final TagKey<Block> NIHIL_BUSHES_MAY_PLACE_ON = TagKey.create(
                                Registries.BLOCK,
                                ResourceLocation.fromNamespaceAndPath(NihilOutspread.MODID,
                                                "nihil_bushes_may_place_on"));

                public static final TagKey<Block> NIHIL_BUSHES = TagKey.create(
                                Registries.BLOCK,
                                ResourceLocation.fromNamespaceAndPath(NihilOutspread.MODID,
                                                "nihil_bushes"));

                public static final TagKey<Block> BASE_STONE_NIHIL = TagKey.create(
                                Registries.BLOCK,
                                ResourceLocation.fromNamespaceAndPath(NihilOutspread.MODID,
                                                "base_stone_nihil"));

                public static final TagKey<Block> LONGER_LEAVES = TagKey.create(
                                Registries.BLOCK,
                                ResourceLocation.fromNamespaceAndPath(NihilOutspread.MODID,
                                                "longer_leaves_distance"));

                public static final TagKey<Block> ABYSSAL_BUSHES_MAY_PLACE_ON = TagKey.create(
                                Registries.BLOCK,
                                ResourceLocation.fromNamespaceAndPath(NihilOutspread.MODID,
                                                "abyssal_bushes_may_place_on"));

                public static final TagKey<Block> ABYSSAL_BUSHES = TagKey.create(
                                Registries.BLOCK,
                                ResourceLocation.fromNamespaceAndPath(NihilOutspread.MODID,
                                                "abyssal_bushes"));

                public static final TagKey<Block> ABYSSAL_FLOWERS = TagKey.create(
                                Registries.BLOCK,
                                ResourceLocation.fromNamespaceAndPath(NihilOutspread.MODID,
                                                "abyssal_flowers"));

                public static final TagKey<Block> FLORAL_REPLACEABLES = TagKey.create(
                                Registries.BLOCK,
                                ResourceLocation.fromNamespaceAndPath(NihilOutspread.MODID,
                                                "floral_replaceables"));

        }

        public static class Biomes {

                public static final TagKey<Biome> IS_NIHIL = TagKey.create(
                                Registries.BIOME,
                                ResourceLocation.fromNamespaceAndPath(NihilOutspread.MODID,
                                                "is_nihil"));

                public static final TagKey<Biome> IS_ABYSS = TagKey.create(
                                Registries.BIOME,
                                ResourceLocation.fromNamespaceAndPath(NihilOutspread.MODID,
                                                "is_abyss"));
        }
}