package com.lzk.nihiloutspread.dataGens;

import java.util.concurrent.CompletableFuture;

import org.jetbrains.annotations.Nullable;

import com.lzk.nihiloutspread.NihilOutspread;
import com.lzk.nihiloutspread.blockGens.*;
import com.lzk.nihiloutspread.init.ModBlocks;
import com.lzk.nihiloutspread.init.ModTags;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BiomeTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ProvedorTags {

    public class Blocos extends BlockTagsProvider {

        public Blocos(PackOutput output, CompletableFuture<Provider> lookupProvider,
                @Nullable ExistingFileHelper existingFileHelper) {
            super(output, lookupProvider, NihilOutspread.MODID, existingFileHelper);
        }

        @Override
        protected void addTags(Provider provider) {
            tagVariantes(ModBlocks.HONEYCOMB_FAMILY);
            tagVariantes(ModBlocks.GRAPHITE_FAMILY);
            tagVariantes(ModBlocks.SODALITE_FAMILY);
            tagVariantes(ModBlocks.COTTONITE_FAMILY);
            tagVariantes(ModBlocks.NILIGHT_FAMILY);
            tagVariantes(ModBlocks.VELVESTONE_FAMILY);

            tagVariantes(ModBlocks.ABYSSAL_STONE_FAMILY);

            tagVariantes(ModBlocks.ABYSSAL_MOSS_FAMILY);

            tagVariantes(ModBlocks.NYVERIN_FAMILY);
            tagVariantes(ModBlocks.SPIRAL_FAMILY);
            tagVariantes(ModBlocks.BLOODBARK_FAMILY);

            tag(ModTags.Blocks.CORRUPTIBLE_TO_NIHIL_GRASS).add(
                    ModBlocks.NIHIL_DIRT.get(),
                    Blocks.GRASS_BLOCK,
                    Blocks.PODZOL,
                    Blocks.MYCELIUM);

            tag(ModTags.Blocks.CORRUPTIBLE_TO_NIHIL_DIRT).add(
                    Blocks.DIRT,
                    Blocks.COARSE_DIRT,
                    Blocks.ROOTED_DIRT);

            tag(ModTags.Blocks.NIHIL_BUSHES_MAY_PLACE_ON).addTag(ModTags.Blocks.DIRTY_BLOCKS);

            tag(ModTags.Blocks.NIHIL_BUSHES).add(
                    ModBlocks.NIHIL_BUSH.get(),
                    ModBlocks.NIHIL_FERN.get(),
                    ModBlocks.NIHIL_HERB.get(),
                    ModBlocks.NIHIL_SPROUT.get(),
                    ModBlocks.DREAD_SPROUT.get(),
                    ModBlocks.NIHIL_PETALS.get(),
                    ModBlocks.TWIG_FLOWER.get(),
                    ModBlocks.BLOODSPINE.get());

            tag(ModTags.Blocks.BASE_STONE_NIHIL).add(
                    ModBlocks.NILIGHT.get(),
                    ModBlocks.GRAPHITE.get(),
                    ModBlocks.SODALITE.get(),
                    ModBlocks.COTTONITE.get(),
                    ModBlocks.ABYSSAL_STONE.get(),
                    ModBlocks.ABYSSAL_MOSSY_STONE.get());

            tag(BlockTags.MINEABLE_WITH_PICKAXE).addTag(ModTags.Blocks.BASE_STONE_NIHIL);

            tag(ModTags.Blocks.DIRTY_BLOCKS).add(
                    ModBlocks.NIHIL_DIRT.get(),
                    ModBlocks.NIHIL_GRASS_BLOCK.get(),
                    ModBlocks.CHECKER_GRASS_BLOCK.get());

            tag(BlockTags.MINEABLE_WITH_SHOVEL).addTag(ModTags.Blocks.DIRTY_BLOCKS);

            tag(ModTags.Blocks.MOSSY_BLOCKS).add(
                    ModBlocks.ABYSSAL_MOSS_BLOCK.get(),
                    ModBlocks.ABYSSAL_MOSS_CARPET.get(),
                    ModBlocks.ABYSSAL_FLORAL_MOSS_BLOCK.get(),
                    ModBlocks.ABYSSAL_FLORAL_MOSS_CARPET.get());

            tag(BlockTags.REPLACEABLE).addTag(ModTags.Blocks.NIHIL_BUSHES);
            tag(BlockTags.ENCHANTMENT_POWER_TRANSMITTER).addTag(ModTags.Blocks.NIHIL_BUSHES);
            tag(BlockTags.SWORD_EFFICIENT).addTag(ModTags.Blocks.NIHIL_BUSHES);
            tag(BlockTags.MINEABLE_WITH_HOE).addTag(ModTags.Blocks.NIHIL_BUSHES);

            tag(ModTags.Blocks.LONGER_LEAVES).add(
                    ModBlocks.BLOODBARK_FAMILY.folha.get(),
                    ModBlocks.SPIRAL_FAMILY.folha.get());

            tag(ModTags.Blocks.ABYSSAL_BUSHES_MAY_PLACE_ON).addTag(ModTags.Blocks.MOSSY_BLOCKS);

            tag(ModTags.Blocks.ABYSSAL_BUSHES).add(
                    ModBlocks.BUTTERFLY_GRASS.get(),
                    ModBlocks.SWIRLING_GRASS.get(),
                    ModBlocks.TWISTED_GRASS.get());

            tag(ModTags.Blocks.ABYSSAL_FLOWERS).add(
                    ModBlocks.COLD_TOWER.get(),
                    ModBlocks.PINK_RIBBON.get(),
                    ModBlocks.RED_HEADS.get(),
                    ModBlocks.MILKY_SWIRL.get(),
                    ModBlocks.SMALL_MILKY_SWIRL.get(),
                    ModBlocks.SWIRLING_VINES_PLANT.get(),
                    ModBlocks.SWIRLING_VINES.get());

            tag(BlockTags.REPLACEABLE).addTag(ModTags.Blocks.ABYSSAL_BUSHES);
            tag(BlockTags.ENCHANTMENT_POWER_TRANSMITTER).addTag(ModTags.Blocks.ABYSSAL_BUSHES);
            tag(BlockTags.SWORD_EFFICIENT).addTag(ModTags.Blocks.ABYSSAL_BUSHES);
            tag(BlockTags.MINEABLE_WITH_HOE).addTag(ModTags.Blocks.ABYSSAL_BUSHES);

            tag(BlockTags.REPLACEABLE).addTag(ModTags.Blocks.ABYSSAL_FLOWERS);
            tag(BlockTags.ENCHANTMENT_POWER_TRANSMITTER).addTag(ModTags.Blocks.ABYSSAL_FLOWERS);
            tag(BlockTags.SWORD_EFFICIENT).addTag(ModTags.Blocks.ABYSSAL_FLOWERS);
            tag(BlockTags.MINEABLE_WITH_HOE).addTag(ModTags.Blocks.ABYSSAL_FLOWERS);

            tag(BlockTags.FLOWERS).addTag(ModTags.Blocks.ABYSSAL_FLOWERS);
            tag(BlockTags.SMALL_FLOWERS).addTag(ModTags.Blocks.ABYSSAL_FLOWERS);

            tag(BlockTags.CLIMBABLE).add(ModBlocks.SWIRLING_VINES_PLANT.get());
            tag(BlockTags.CLIMBABLE).add(ModBlocks.SWIRLING_VINES.get());

            tag(ModTags.Blocks.FLORAL_REPLACEABLES).add(
                    ModBlocks.ABYSSAL_MOSS_BLOCK.get(),
                    ModBlocks.ABYSSAL_FLORAL_MOSS_BLOCK.get());

            tag(BlockTags.DIRT).add(ModBlocks.ABYSSAL_MOSS_BLOCK.get());
        }

        private void tagVariantes(FamiliaAbstrata familia) {

            boolean madeira = familia.tipoFamilia == TipoFamilia.MADEIRA;

            TagKey<Block> botaoTag = madeira ? BlockTags.WOODEN_BUTTONS : BlockTags.STONE_BUTTONS;
            TagKey<Block> pressaoTag = madeira ? BlockTags.WOODEN_PRESSURE_PLATES : BlockTags.STONE_PRESSURE_PLATES;

            if (madeira)
                tagMadeira((FamiliaMadeira) familia);

            for (Variantes v : familia.variantes()) {
                if (v.muro() != null) {
                    tag(BlockTags.WALLS).add(v.muro().get());
                }

                if (v.cerca() != null) {
                    tag(BlockTags.FENCES).add(v.cerca().get());
                    tag(BlockTags.WOODEN_FENCES).add(v.cerca().get());
                }

                if (v.portao() != null) {
                    tag(BlockTags.FENCE_GATES).add(v.portao().get());
                }

                if (v.botao() != null) {
                    tag(BlockTags.BUTTONS).add(v.botao().get());
                    tag(botaoTag).add(v.botao().get());
                }

                if (v.pressao() != null) {
                    tag(BlockTags.PRESSURE_PLATES).add(v.pressao().get());
                    tag(pressaoTag).add(v.pressao().get());
                }

                if (v.descascado() != null) {
                    tag(BlockTags.LOGS).add(v.descascado().get());
                    tag(BlockTags.LOGS_THAT_BURN).add(v.descascado().get());
                    tag(BlockTags.MINEABLE_WITH_AXE).add(v.descascado().get());
                }
            }
        }

        private void tagMadeira(FamiliaMadeira familia) {
            if (familia.tronco != null) {
                tag(BlockTags.LOGS).add(familia.tronco.get());
                tag(BlockTags.LOGS_THAT_BURN).add(familia.tronco.get());
                tag(BlockTags.MINEABLE_WITH_AXE).add(familia.tronco.get());
            }

            if (familia.madeira != null) {
                tag(BlockTags.LOGS).add(familia.madeira.get());
                tag(BlockTags.LOGS_THAT_BURN).add(familia.madeira.get());
                tag(BlockTags.MINEABLE_WITH_AXE).add(familia.madeira.get());
            }

            if (familia.folha != null) {
                tag(BlockTags.LEAVES).add(familia.folha.get());
                tag(BlockTags.SWORD_EFFICIENT).add(familia.folha.get());
                tag(BlockTags.MINEABLE_WITH_HOE).add(familia.folha.get());
            }
        }

    }

    public class Biomas extends BiomeTagsProvider {

        public Biomas(PackOutput output, CompletableFuture<Provider> lookupProvider,
                @Nullable ExistingFileHelper existingFileHelper) {
            super(output, lookupProvider, NihilOutspread.MODID, existingFileHelper);
        }

        private static ResourceLocation biome(String name) {
            return ResourceLocation.fromNamespaceAndPath(NihilOutspread.MODID, name);
        }

        @Override
        protected void addTags(Provider provider) {
            tag(ModTags.Biomes.IS_NIHIL)
                    .addOptional(biome("bloodbark_forest"))
                    .addOptional(biome("nothingness"))
                    .addOptional(biome("velvet_desert"))
                    .addOptional(biome("where_the_sun_died"))
                    .addOptional(biome("snowy_lands"));

            tag(ModTags.Biomes.IS_ABYSS)
                    .addOptional(biome("abyssal_barrens"))
                    .addOptional(biome("abyssal_depths"))
                    .addOptional(biome("abyssal_field_of_milky_swirl"))
                    .addOptional(biome("abyssal_nyverin_woods"))
                    .addOptional(biome("abyssal_snowy_depths"))
                    .addOptional(biome("abyssal_velvet_barrens"))
                    .addOptional(biome("abyssal_velvet_desert"))
                    .addOptional(biome("abyssal_velvet_oasis"));
        }
    }
}