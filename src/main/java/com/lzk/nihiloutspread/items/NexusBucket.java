package com.lzk.nihiloutspread.items;

import com.lzk.nihiloutspread.init.ModFluids;

import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

public class NexusBucket extends BucketItem {
    public NexusBucket() {
        super(ModFluids.NEXUS.get(), new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1));
    }
}
