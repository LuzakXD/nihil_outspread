package com.lzk.nihiloutspread.init;

import com.lzk.nihiloutspread.NihilOutspread;
import com.lzk.nihiloutspread.worldgen.surfaceRules.StripedRule;
import com.mojang.serialization.MapCodec;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModSurfaceRules {

    public static final DeferredRegister<MapCodec<? extends SurfaceRules.RuleSource>> MATERIAL_RULES = DeferredRegister
            .create(BuiltInRegistries.MATERIAL_RULE, NihilOutspread.MODID);

    public static final DeferredHolder<MapCodec<? extends SurfaceRules.RuleSource>, MapCodec<StripedRule>> STRIPED = MATERIAL_RULES
            .register("striped", () -> StripedRule.CODEC);

    public static void register(IEventBus bus) {
        MATERIAL_RULES.register(bus);
    }
}