package com.lzk.nihiloutspread.dataGens;

import java.util.LinkedHashMap;

import com.lzk.nihiloutspread.NihilOutspread;
import com.lzk.nihiloutspread.blockGens.*;
import com.lzk.nihiloutspread.blocks.*;
import com.lzk.nihiloutspread.init.ModBlocks;
import com.lzk.nihiloutspread.init.ModItems;

import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.Map;

public class ProvedorEstadoBloco extends BlockStateProvider {

    public ProvedorEstadoBloco(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, NihilOutspread.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        gerarModelosDaFamilia(ModBlocks.HONEYCOMB_FAMILY, false, "hive");
        gerarModelosDaFamilia(ModBlocks.GRAPHITE_FAMILY, true, "nihil");
        gerarModelosDaFamilia(ModBlocks.SODALITE_FAMILY, true, "nihil");
        gerarModelosDaFamilia(ModBlocks.COTTONITE_FAMILY, true, "nihil");

        blocoComCamadas(ModBlocks.NILIGHT, "nilight", "nihil", false, NilightBlock.SNOWY, NilightBlock.MOSSY,
                NilightBlock.DIRTY);

        gerarModelosDaFamilia(ModBlocks.NILIGHT_FAMILY, false, "nihil");

        blocoComCamadasTopBottom(ModBlocks.NIHIL_GRASS_BLOCK, "nihil_grass_block", "nihil", true,
                NihilGrassBlock.SNOWY);

        blocoComCamadasTopBottom(ModBlocks.CHECKER_GRASS_BLOCK, "checker_grass_block", "extras", false,
                NihilGrassBlock.SNOWY);

        blocoSimples(ModBlocks.NIHIL_DIRT, "dirty", "extras");

        plantaSimples(ModBlocks.NIHIL_FERN, "nihil_fern", "nihil");

        plantaSimples(ModBlocks.NIHIL_BUSH, "nihil_bush", "nihil");

        plantaSimples(ModBlocks.NIHIL_HERB, "nihil_herb", "nihil");

        plantaSimples(ModBlocks.NIHIL_SPROUT, "nihil_sprout", "nihil");

        plantaSimples(ModBlocks.DREAD_SPROUT, "dread_sprout", "nihil");

        blocoSimples(ModBlocks.VELVET_SAND, "velvet_sand", "nihil");
        gerarModelosDaFamilia(ModBlocks.VELVESTONE_FAMILY, true, "nihil");

        gerarModelosDaFamilia(ModBlocks.ABYSSAL_MOSS_FAMILY, true, "abyss");
        blocoSimples(ModBlocks.ABYSSAL_FLORAL_MOSS_BLOCK, "abyssal_floral_moss_block", "abyss");

        tapeteSimples(ModBlocks.ABYSSAL_MOSS_CARPET, "abyssal_moss_block", "abyss");
        tapeteSimples(ModBlocks.ABYSSAL_FLORAL_MOSS_CARPET, "abyssal_floral_moss_block", "abyss");

        blocoComCamadas(ModBlocks.ABYSSAL_STONE, "abyssal_stone", "abyss", false, AbyssalStoneBlock.SNOWY);
        gerarModelosDaFamilia(ModBlocks.ABYSSAL_STONE_FAMILY, false, "abyss");

        blocoVerticalComCamadasTopBottom(ModBlocks.ABYSSAL_MOSSY_STONE,
                "mossy_abyssal_stone",
                "abyssal_stone",
                "abyssal_moss_block",
                "abyss", false,
                NihilGrassBlock.SNOWY);

        gerarModelosDaFamilia(ModBlocks.NYVERIN_FAMILY, true, "glacier");

        gerarModelosDaFamilia(ModBlocks.SPIRAL_FAMILY, true, "nihil");

        plantaSimples(ModBlocks.BLOODBARK_SAPLING, "bloodbark_sapling", "nihil");

        gerarModelosDaFamilia(ModBlocks.BLOODBARK_FAMILY, true, "nihil");

        plantaGrandeSimples(ModBlocks.BLOODSPINE, "bloodspine", "nihil");

        itemModels().withExistingParent(ModItems.MURKLET_SPAWN_EGG.getId().getPath(),
                mcLoc("item/template_spawn_egg"));

        itemModels().withExistingParent(ModItems.PIXIE_SPAWN_EGG.getId().getPath(),
                mcLoc("item/template_spawn_egg"));

        itemSimples(ModItems.NEXUS_BUCKET, "nexus_bucket");

        plantaSimples(ModBlocks.BUTTERFLY_GRASS, "butterfly_grass", "abyss");
        plantaSimples(ModBlocks.SWIRLING_GRASS, "swirling_grass", "abyss");
        plantaSimples(ModBlocks.TWISTED_GRASS, "twisted_grass", "abyss");
        plantaEspecialSimples(ModBlocks.SMALL_MILKY_SWIRL, "small_milky_swirl", "abyss");
        plantaSimples(ModBlocks.MILKY_SWIRL, "milky_swirl", "abyss");
        plantaSimples(ModBlocks.COLD_TOWER, "cold_tower", "abyss");
        plantaSimples(ModBlocks.PINK_RIBBON, "pink_ribbon", "abyss");
        plantaSimples(ModBlocks.RED_HEADS, "red_heads", "abyss");

        plantaSimples(ModBlocks.SWIRLING_VINES_PLANT, "swirling_vines_plant", "abyss");
        plantaSimples(ModBlocks.SWIRLING_VINES, "swirling_vines", "abyss");

        plantaTriplaSimples(ModBlocks.TWIG_FLOWER, "twig_flower", "nihil");
    }

    private void blocoSimples(DeferredBlock<? extends Block> bloco, String Textura, String categoria) {
        if (Textura != null) {
            simpleBlock(bloco.get(),
                    models().cubeAll(bloco.getId().getPath(), textura(Textura, categoria)));
            modeloItemPadrao(bloco);
        } else {
            simpleBlock(bloco.get(),
                    models().cubeAll(bloco.getId().getPath(), textura(bloco.getId().getPath(), categoria)));
            modeloItemPadrao(bloco);
        }

    }

    private void itemSimples(DeferredItem<? extends Item> item, String Textura) {
        itemModels().singleTexture(item.getId().getPath(),
                mcLoc("item/generated"),
                "layer0",
                texturaItem(Textura));

    }

    private void tapeteSimples(DeferredBlock<? extends Block> bloco, String Textura, String categoria) {
        if (Textura != null) {
            simpleBlock(bloco.get(),
                    models().carpet(bloco.getId().getPath(), textura(Textura, categoria)));
            modeloItemPadrao(bloco);
        } else {
            simpleBlock(bloco.get(),
                    models().carpet(bloco.getId().getPath(), textura(bloco.getId().getPath(), categoria)));
            modeloItemPadrao(bloco);
        }

    }

    private void plantaSimples(DeferredBlock<? extends Block> bloco, String Textura, String categoria) {

        simpleBlock(bloco.get(),
                models().cross(bloco.getId().getPath(), textura(Textura, categoria)).renderType("cutout"));

        itemModels().singleTexture(bloco.getId().getPath(),
                mcLoc("item/generated"),
                "layer0",
                textura(Textura, categoria));
    }

    private void plantaGrandeSimples(DeferredBlock<? extends Block> bloco, String Textura, String categoria) {

        ModelFile modeloBloco = models()
                .withExistingParent(bloco.getId().getPath(), modLoc("block/extras/big_cross"))
                .texture("cross", textura(
                        Textura, categoria))
                .renderType("cutout");

        simpleBlock(bloco.get(), modeloBloco);

        itemModels().singleTexture(
                bloco.getId().getPath(),
                mcLoc("item/generated"),
                "layer0",
                texturaItem(Textura));
    }

    private void plantaEspecialSimples(DeferredBlock<? extends Block> bloco, String Textura, String categoria) {

        ModelFile modeloBloco = models()
                .withExistingParent(bloco.getId().getPath(), modLoc("block/extras/cross_crop"))
                .texture("cross_crop", textura(
                        Textura, categoria))
                .renderType("cutout");

        simpleBlock(bloco.get(), modeloBloco);

        itemModels().singleTexture(
                bloco.getId().getPath(),
                mcLoc("item/generated"),
                "layer0",
                textura(Textura, categoria));
    }

    private void plantaTriplaSimples(DeferredBlock<? extends Block> bloco, String texturaBase, String categoria) {
        String basePath = bloco.getId().getPath();

        ModelFile bottom = models()
                .cross(basePath + "_bottom", textura(texturaBase + "_bottom", categoria))
                .renderType("cutout");
        ModelFile middle = models()
                .cross(basePath + "_middle", textura(texturaBase + "_middle", categoria))
                .renderType("cutout");

        ModelFile top = models().getExistingFile(modLoc("block/" + basePath + "_top"));

        getVariantBuilder(bloco.get()).forAllStates(state -> {
            ModelFile escolhido = switch (state.getValue(TriplePlantBlock.PART)) {
                case BOTTOM -> bottom;
                case MIDDLE -> middle;
                case TOP -> top;
            };
            return ConfiguredModel.builder().modelFile(escolhido).build();
        });

        itemModels().singleTexture(
                basePath,
                mcLoc("item/generated"),
                "layer0",
                textura(texturaBase + "_front", categoria));
    }

    private ResourceLocation textura(String nome, String categoria) {
        if (categoria != null) {
            return modLoc("block/" + categoria + "/" + nome);
        } else {
            return modLoc("block/" + nome);
        }
    }

    private ResourceLocation texturaItem(String nome) {
        return modLoc("item/" + nome);
    }

    private void modeloItemPadrao(DeferredBlock<? extends Block> bloco) {
        itemModels().withExistingParent(bloco.getId().getPath(),
                modLoc("block/" + bloco.getId().getPath()));
    }

    private void modeloItemMuro(DeferredBlock<WallBlock> muro, String nomeTextura, String categoria) {
        itemModels().withExistingParent(muro.getId().getPath(), mcLoc("block/wall_inventory"))
                .texture("wall", textura(nomeTextura, categoria));
    }

    private void gerarModelosVariantes(
            DeferredBlock<? extends Block> raiz,
            String nomeTexturaMeio,
            String nomeTexturaBaixo,
            String nomeTexturaCima,
            String nomeTextura,
            Variantes variantes,
            boolean lajeTexturaUnica,
            String categoria) {

        if (variantes == null)
            return;

        if (variantes.escada() != null) {
            stairsBlock(variantes.escada().get(),
                    textura(nomeTexturaMeio, categoria),
                    textura(nomeTexturaBaixo, categoria),
                    textura(nomeTexturaCima, categoria));
            modeloItemPadrao(variantes.escada());
        }

        if (variantes.laje() != null) {
            if (lajeTexturaUnica) {
                ModelFile doubleslabCustom = models().cubeBottomTop(
                        variantes.laje().getId().getPath() + "_double",
                        textura(nomeTexturaMeio + "_slab_side", categoria),
                        textura(nomeTexturaBaixo, categoria),
                        textura(nomeTexturaCima, categoria));
                slabBlock(variantes.laje().get(),
                        doubleslabCustom.getLocation(),
                        textura(nomeTexturaMeio + "_slab_side", categoria),
                        textura(nomeTexturaBaixo, categoria),
                        textura(nomeTexturaCima, categoria));
            } else {
                slabBlock(variantes.laje().get(), modLoc("block/" + raiz.getId().getPath()),
                        textura(nomeTexturaMeio, categoria),
                        textura(nomeTexturaBaixo, categoria),
                        textura(nomeTexturaCima, categoria));
            }
            modeloItemPadrao(variantes.laje());
        }

        if (variantes.muro() != null) {
            wallBlock(variantes.muro().get(), textura(nomeTexturaMeio, categoria));
            modeloItemMuro(variantes.muro(), nomeTexturaMeio, categoria);
        }

        if (variantes.cerca() != null) {
            String nomeCerca = variantes.cerca().getId().getPath();
            fenceBlock(variantes.cerca().get(), textura(nomeTexturaMeio, categoria));
            itemModels().withExistingParent(nomeCerca, mcLoc("block/fence_inventory"))
                    .texture("texture", textura(nomeTexturaMeio, categoria));
        }

        if (variantes.portao() != null) {
            fenceGateBlock(variantes.portao().get(), textura(nomeTexturaMeio, categoria));
            modeloItemPadrao(variantes.portao());
        }

        if (variantes.porta() != null) {
            doorBlockWithRenderType(
                    variantes.porta().get(),
                    textura(nomeTextura + "_door_bottom", categoria),
                    textura(nomeTextura + "_door_top", categoria),
                    "cutout");

            itemModels().singleTexture(
                    variantes.porta().getId().getPath(),
                    mcLoc("item/generated"),
                    "layer0",
                    texturaItem(nomeTextura + "_door"));
        }

        if (variantes.alcapao() != null) {
            trapdoorBlockWithRenderType(
                    variantes.alcapao().get(),
                    textura(nomeTextura + "_trapdoor", categoria),
                    true,
                    "cutout");

            itemModels().withExistingParent(
                    variantes.alcapao().getId().getPath(),
                    modLoc("block/" + variantes.alcapao().getId().getPath() + "_bottom"));
        }

        if (variantes.talhado() != null) {
            simpleBlock(variantes.talhado().get(),
                    models().cubeAll(variantes.talhado().getId().getPath(),
                            textura("chiseled_" + nomeTexturaMeio, categoria)));
            modeloItemPadrao(variantes.talhado());
        }

        if (variantes.rachado() != null) {
            simpleBlock(variantes.rachado().get(),
                    models().cubeAll(variantes.rachado().getId().getPath(),
                            textura("cracked_" + nomeTexturaMeio, categoria)));
            modeloItemPadrao(variantes.rachado());
        }

        if (variantes.pilar() != null) {
            axisBlock(variantes.pilar().get(),
                    textura(nomeTexturaMeio + "_pillar_side", categoria),
                    textura(nomeTexturaMeio + "_pillar_top", categoria));
            modeloItemPadrao(variantes.pilar());
        }

        if (variantes.descascado() != null) {
            axisBlock(variantes.descascado().get(),
                    textura("stripped_" + nomeTexturaMeio, categoria),
                    textura("stripped_" + nomeTexturaCima, categoria));
            modeloItemPadrao(variantes.descascado());
        }

        if (variantes.pressao() != null) {
            pressurePlateBlock(variantes.pressao().get(), textura(nomeTexturaMeio, categoria));
            modeloItemPadrao(variantes.pressao());
        }

        if (variantes.botao() != null) {

            buttonBlock(variantes.botao().get(), textura(nomeTexturaMeio, categoria));
            itemModels()
                    .withExistingParent(variantes.botao().getId().getPath(), mcLoc("block/button_inventory"))
                    .texture("texture", textura(nomeTexturaMeio, categoria));
        }
    }

    private void gerarModelosDaFamilia(FamiliaPedra familia, boolean temBase,
            String categoria) {

        // BASE
        if (temBase) {
            simpleBlock(familia.base.get(),
                    models().cubeAll(familia.base.getId().getPath(), textura(familia.nomeCompleto, categoria)));
            modeloItemPadrao(familia.base);
        }

        gerarModelosVariantes(familia.base,
                familia.nomeCompleto,
                familia.nomeCompleto,
                familia.nomeCompleto,
                familia.nomeBase,
                familia.variantesBase, false, categoria);

        // POLIDO
        if (familia.polido != null) {
            String nomePolido = familia.polido.getId().getPath();
            simpleBlock(familia.polido.get(),
                    models().cubeAll(nomePolido, textura(nomePolido, categoria)));
            modeloItemPadrao(familia.polido);

            gerarModelosVariantes(familia.polido,
                    familia.polido.getId().getPath(),
                    familia.polido.getId().getPath(),
                    familia.polido.getId().getPath(),
                    familia.polido.getId().getPath(),
                    familia.variantesPolido,
                    true, categoria);
        }

        // TIJOLOS
        if (familia.tijolos != null) {
            String nomeTijolos = familia.tijolos.getId().getPath();
            simpleBlock(familia.tijolos.get(),
                    models().cubeAll(nomeTijolos, textura(nomeTijolos, categoria)));
            modeloItemPadrao(familia.tijolos);

            gerarModelosVariantes(familia.tijolos,
                    familia.tijolos.getId().getPath(),
                    familia.tijolos.getId().getPath(),
                    familia.tijolos.getId().getPath(),
                    familia.tijolos.getId().getPath(),
                    familia.variantesTijolos,
                    false, categoria);
        }

        // LADRILHOS
        if (familia.ladrilhos != null) {
            String nomeLadrilhos = familia.ladrilhos.getId().getPath();
            simpleBlock(familia.ladrilhos.get(),
                    models().cubeAll(nomeLadrilhos, textura(nomeLadrilhos, categoria)));
            modeloItemPadrao(familia.ladrilhos);

            gerarModelosVariantes(familia.ladrilhos,
                    familia.ladrilhos.getId().getPath(),
                    familia.ladrilhos.getId().getPath(),
                    familia.ladrilhos.getId().getPath(),
                    familia.ladrilhos.getId().getPath(),
                    familia.variantesLadrilhos,
                    false, categoria);
        }

        // PLACAS
        if (familia.placas != null) {
            String nomePlacas = familia.placas.getId().getPath();
            simpleBlock(familia.placas.get(),
                    models().cubeAll(nomePlacas, textura(nomePlacas, categoria)));
            modeloItemPadrao(familia.placas);

            gerarModelosVariantes(familia.placas,
                    familia.placas.getId().getPath(),
                    familia.placas.getId().getPath(),
                    familia.placas.getId().getPath(),
                    familia.placas.getId().getPath(),
                    familia.variantesPlacas,
                    false, categoria);
        }

        // LISO
        if (familia.liso != null) {
            String nomeLiso = familia.liso.getId().getPath();
            simpleBlock(familia.liso.get(),
                    models().cubeAll(nomeLiso, textura(nomeLiso, categoria)));
            modeloItemPadrao(familia.liso);

            gerarModelosVariantes(familia.liso,
                    familia.liso.getId().getPath(),
                    familia.liso.getId().getPath(),
                    familia.liso.getId().getPath(),
                    familia.liso.getId().getPath(),
                    familia.variantesLiso,
                    false, categoria);

        }

    }

    private void gerarModelosDaFamilia(FamiliaAreia familia, boolean temBase, String categoria) {

        // BASE
        if (temBase) {
            simpleBlock(familia.base.get(),
                    models().cubeBottomTop(familia.base.getId().getPath(),
                            textura(familia.nomeCompleto, categoria),
                            textura(familia.nomeCompleto + "_bottom", categoria),
                            textura(familia.nomeCompleto + "_top", categoria)));
            modeloItemPadrao(familia.base);
        }

        gerarModelosVariantes(familia.base,
                familia.nomeCompleto,
                familia.nomeCompleto + "_bottom",
                familia.nomeCompleto + "_top",
                familia.nomeBase,
                familia.variantesBase, false, categoria);

        // PEDREGOSO
        if (familia.pedregoso != null) {
            String nomePedregoso = familia.pedregoso.getId().getPath();
            simpleBlock(familia.pedregoso.get(),
                    models().cubeBottomTop(
                            nomePedregoso,
                            textura(familia.nomeCompleto + "_bottom", categoria),
                            textura(familia.nomeCompleto + "_bottom", categoria),
                            textura(familia.nomeCompleto + "_bottom", categoria)));
            modeloItemPadrao(familia.pedregoso);

            gerarModelosVariantes(familia.pedregoso,
                    familia.nomeCompleto + "_bottom",
                    familia.nomeCompleto + "_bottom",
                    familia.nomeCompleto + "_bottom",
                    familia.nomeCompleto + "_bottom",
                    familia.variantesPedregoso,
                    false, categoria);
        }

        // MUSGOSO
        if (familia.musgoso != null) {
            String nomeMusgoso = familia.musgoso.getId().getPath();
            simpleBlock(familia.musgoso.get(),
                    models().cubeBottomTop(
                            nomeMusgoso,
                            textura(nomeMusgoso, categoria),
                            textura(familia.nomeCompleto + "_bottom", categoria),
                            textura("abyssal_dead_moss", categoria)));
            modeloItemPadrao(familia.musgoso);

            gerarModelosVariantes(familia.musgoso,
                    nomeMusgoso,
                    familia.nomeCompleto + "_bottom",
                    "abyssal_dead_moss",
                    nomeMusgoso,
                    familia.variantesMusgoso,
                    false, categoria);
        }

        // CORTADO
        if (familia.cortado != null) {
            String nomeCortado = familia.cortado.getId().getPath();
            simpleBlock(familia.cortado.get(),
                    models().cubeBottomTop(nomeCortado,
                            textura(nomeCortado, categoria),
                            textura(familia.nomeCompleto + "_top", categoria),
                            textura(familia.nomeCompleto + "_top", categoria)));
            modeloItemPadrao(familia.cortado);

            gerarModelosVariantes(familia.cortado,
                    familia.cortado.getId().getPath(),
                    familia.nomeCompleto + "_top",
                    familia.nomeCompleto + "_top",
                    familia.nomeCompleto + "_top",
                    familia.variantesCortado,
                    false, categoria);
        }

        // LISO
        if (familia.liso != null) {
            String nomeLiso = familia.liso.getId().getPath();
            String nomeTextura = familia.base.getId().getPath() + "_top";
            simpleBlock(familia.liso.get(),
                    models().cubeAll(nomeLiso, textura(nomeTextura, categoria)));
            modeloItemPadrao(familia.liso);

            gerarModelosVariantes(familia.liso,
                    nomeTextura,
                    nomeTextura,
                    nomeTextura,
                    nomeTextura,
                    familia.variantesLiso,
                    false, categoria);
        }
    }

    private void gerarModelosDaFamilia(FamiliaMadeira familia, boolean temBase,
            String categoria) {

        // BASE
        if (temBase) {
            simpleBlock(familia.base.get(),
                    models().cubeAll(familia.base.getId().getPath(), textura(familia.nomeCompleto, categoria)));
            modeloItemPadrao(familia.base);
        }

        gerarModelosVariantes(familia.base,
                familia.nomeCompleto,
                familia.nomeCompleto,
                familia.nomeCompleto,
                familia.nomeBase,
                familia.variantesBase, false, categoria);

        // TRONCO
        if (familia.tronco != null) {
            axisBlock(familia.tronco.get(),
                    textura(familia.nomeBase + "_log", categoria),
                    textura(familia.nomeBase + "_log_top", categoria));
            modeloItemPadrao(familia.tronco);

            gerarModelosVariantes(familia.tronco,
                    familia.nomeBase + "_log",
                    familia.nomeBase + "_log_top",
                    familia.nomeBase + "_log_top",
                    familia.nomeBase + "_log",
                    familia.variantesTronco, false, categoria);
        }

        // MADEIRA
        if (familia.madeira != null) {
            axisBlock(familia.madeira.get(),
                    textura(familia.nomeBase + "_log", categoria),
                    textura(familia.nomeBase + "_log", categoria));
            modeloItemPadrao(familia.madeira);

            gerarModelosVariantes(familia.madeira,
                    familia.nomeBase + "_log",
                    familia.nomeBase + "_log",
                    familia.nomeBase + "_log",
                    familia.nomeBase + "_log",
                    familia.variantesMadeira, false, categoria);
        }

        // MOSAICO
        if (familia.mosaico != null) {
            String nomeMosaico = familia.mosaico.getId().getPath();
            simpleBlock(familia.mosaico.get(),
                    models().cubeAll(nomeMosaico, textura(nomeMosaico, categoria)));
            modeloItemPadrao(familia.mosaico);

            gerarModelosVariantes(familia.mosaico,
                    familia.mosaico.getId().getPath(),
                    familia.mosaico.getId().getPath(),
                    familia.mosaico.getId().getPath(),
                    familia.mosaico.getId().getPath(),
                    familia.variantesMosaico,
                    false, categoria);
        }

        // FOLHA
        if (familia.folha != null) {
            String nomeFolha = familia.folha.getId().getPath();
            simpleBlock(familia.folha.get(),
                    models().leaves(nomeFolha, textura(nomeFolha, categoria)));
            modeloItemPadrao(familia.folha);
        }

    }

    private void blocoComCamadas(
            DeferredBlock<? extends Block> bloco, String material, String categoria,
            boolean temVariacao, BooleanProperty... camadas) {

        if (camadas.length == 0) {
            throw new IllegalArgumentException(
                    "Block Need at least one layer: " + bloco.getId());
        }

        String nomeBloco = bloco.getId().getPath();

        ModelFile base = models().cubeAll(nomeBloco, textura(material, categoria));
        modeloItemPadrao(bloco);

        Map<BooleanProperty, ModelFile> modelos = new LinkedHashMap<>();
        for (BooleanProperty camada : camadas) {
            String nomeCamada = camada.getName();

            modelos.put(camada, models().cubeBottomTop(
                    material + "_" + nomeCamada,
                    textura(material + "_side_" + nomeCamada, categoria),
                    textura(material, categoria),
                    textura(nomeCamada, "extras")));
        }

        getVariantBuilder(bloco.get()).forAllStates(state -> {
            ModelFile escolhido = base;
            for (var entry : modelos.entrySet()) {
                if (state.getValue(entry.getKey())) {
                    escolhido = entry.getValue();
                    break;
                }
            }

            if (temVariacao) {
                return ConfiguredModel.allYRotations(escolhido, 0, false);
            }
            return ConfiguredModel.builder().modelFile(escolhido).build();
        });
    }

    private void blocoComVarianteY(DeferredBlock<? extends Block> bloco, String textura, String categoria) {

        String nomeBloco = bloco.getId().getPath();
        ModelFile base = models().cubeAll(nomeBloco, textura(textura, categoria));
        modeloItemPadrao(bloco);

        getVariantBuilder(bloco.get()).forAllStates(state -> {
            return ConfiguredModel.allYRotations(base, 0, false);
        });
    }

    private void blocoVerticalComCamadasTopBottom(
            DeferredBlock<? extends Block> bloco,
            String material,
            String material_bottom,
            String material_top,
            String categoria,
            boolean temVariacao, BooleanProperty... camadas) {

        if (camadas.length == 0) {
            throw new IllegalArgumentException("Block Need at least one layer: " + bloco.getId());
        }

        String nomeBloco = bloco.getId().getPath();
        boolean temDirecao = bloco.get().defaultBlockState().hasProperty(BlockStateProperties.VERTICAL_DIRECTION);

        String sideUp = material + (temDirecao ? "_side_up" : "_side");

        ModelFile baseUP = models().cubeBottomTop(nomeBloco,
                textura(sideUp, categoria),
                textura(material_bottom, categoria),
                textura(material_top, categoria));

        Map<BooleanProperty, ModelFile> modelosUP = new LinkedHashMap<>();
        for (BooleanProperty camada : camadas) {
            String sufixo = camada.getName();
            String side = material + (temDirecao ? "_side_up_" : "_side_") + sufixo;

            modelosUP.put(camada, models().cubeBottomTop(
                    material + "_" + sufixo,
                    textura(side, categoria),
                    textura(material_bottom, categoria),
                    textura(sufixo, "extras")));
        }

        ModelFile baseDOWN = null;
        Map<BooleanProperty, ModelFile> modelosDOWN = new LinkedHashMap<>();

        if (temDirecao) {
            baseDOWN = models().cubeBottomTop(nomeBloco + "_down",
                    textura(material + "_side_down", categoria),
                    textura(material_top, categoria),
                    textura(material_bottom, categoria));

            for (BooleanProperty camada : camadas) {
                String sufixo = camada.getName();

                modelosDOWN.put(camada, models().cubeBottomTop(
                        material + "_down_" + sufixo,
                        textura(material + "_side_down_" + sufixo, categoria),
                        textura(material_top, categoria),
                        textura(sufixo, "extras")));
            }
        }

        modeloItemPadrao(bloco);

        final ModelFile finalBaseDOWN = baseDOWN;
        final Map<BooleanProperty, ModelFile> finalModelosDOWN = modelosDOWN;

        getVariantBuilder(bloco.get()).forAllStates(state -> {
            boolean isDown = temDirecao
                    && state.getValue(BlockStateProperties.VERTICAL_DIRECTION) == Direction.DOWN;

            ModelFile escolhido = isDown ? finalBaseDOWN : baseUP;
            Map<BooleanProperty, ModelFile> mapa = isDown ? finalModelosDOWN : modelosUP;

            for (var entry : mapa.entrySet()) {
                if (state.getValue(entry.getKey())) {
                    escolhido = entry.getValue();
                    break;
                }
            }

            if (temVariacao) {
                return ConfiguredModel.allYRotations(escolhido, 0, false);
            }
            return ConfiguredModel.builder().modelFile(escolhido).build();
        });
    }

    private void blocoComCamadasTopBottom(
            DeferredBlock<? extends Block> bloco, String material, String categoria,
            boolean temVariacao, BooleanProperty... camadas) {

        if (camadas.length == 0) {
            throw new IllegalArgumentException("Block Need at least one layer: " + bloco.getId());
        }

        String nomeBloco = bloco.getId().getPath();

        ModelFile base = models().cubeBottomTop(nomeBloco,
                textura(material + "_side", categoria),
                textura(material + "_bottom", categoria),
                textura(material + "_top", categoria));

        modeloItemPadrao(bloco);

        Map<BooleanProperty, ModelFile> modelos = new LinkedHashMap<>();
        for (BooleanProperty camada : camadas) {
            String nomeCamada = camada.getName();

            modelos.put(camada, models().cubeBottomTop(
                    material + "_" + nomeCamada,
                    textura(material + "_side_" + nomeCamada, categoria),
                    textura(material + "_bottom", categoria),
                    textura(nomeCamada, "extras")));
        }

        getVariantBuilder(bloco.get()).forAllStates(state -> {
            ModelFile escolhido = base;
            for (var entry : modelos.entrySet()) {
                if (state.getValue(entry.getKey())) {
                    escolhido = entry.getValue();
                    break;
                }
            }

            if (temVariacao) {
                return ConfiguredModel.allYRotations(escolhido, 0, false);
            }
            return ConfiguredModel.builder().modelFile(escolhido).build();
        });
    }
}