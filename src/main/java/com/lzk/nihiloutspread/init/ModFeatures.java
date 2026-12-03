package com.lzk.nihiloutspread.init;

import com.lzk.nihiloutspread.NihilOutspread;

import com.lzk.nihiloutspread.worldgen.foliage.BloodbarkFoliagePlacer;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModFeatures {

    public static final DeferredRegister<Feature<?>> REGISTRY = DeferredRegister.create(Registries.FEATURE,
            NihilOutspread.MODID);

    public static final DeferredRegister<FoliagePlacerType<?>> FOLIAGE_PLACERS = DeferredRegister
            .create(Registries.FOLIAGE_PLACER_TYPE, NihilOutspread.MODID);

    public static final DeferredHolder<FoliagePlacerType<?>, FoliagePlacerType<BloodbarkFoliagePlacer>> BLOODBARK_FOLIAGE_PLACER = FOLIAGE_PLACERS
            .register("bloodbark_foliage_placer",
                    () -> new FoliagePlacerType<>(BloodbarkFoliagePlacer.CODEC));
}
