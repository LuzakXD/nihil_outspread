package com.lzk.nihiloutspread.init;

import com.lzk.nihiloutspread.NihilOutspread;
import com.lzk.nihiloutspread.items.NexusBucket;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.fluids.capability.wrappers.FluidBucketWrapper;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
        public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(NihilOutspread.MODID);

        // Items
        public static final DeferredItem<Item> EXAMPLE_ITEM;

        public static final DeferredItem<Item> MURKLET_SPAWN_EGG;
        public static final DeferredItem<Item> PIXIE_SPAWN_EGG;

        public static final DeferredItem<Item> NEXUS_BUCKET;

        public static final DeferredItem<Item> SWIRLING_VINES;

        static {

                EXAMPLE_ITEM = ITEMS.registerSimpleItem("example_item", new Item.Properties()
                                .food(new FoodProperties.Builder().alwaysEdible().nutrition(1).saturationModifier(2f)
                                                .build()));

                MURKLET_SPAWN_EGG = ITEMS.register("murklet_spawn_egg",
                                () -> new DeferredSpawnEggItem(ModEntities.MURKLET, 0x101010, 0x3f3f4c,
                                                new Item.Properties()));

                PIXIE_SPAWN_EGG = ITEMS.register("pixie_spawn_egg",
                                () -> new DeferredSpawnEggItem(ModEntities.PIXIE, 0x121212, 0xfafafa,
                                                new Item.Properties()));

                NEXUS_BUCKET = ITEMS.register("nexus_bucket", NexusBucket::new);

                SWIRLING_VINES = ITEMS.register("swirling_vines",
                                () -> new BlockItem(ModBlocks.SWIRLING_VINES.get(), new Item.Properties()));

        }

}
