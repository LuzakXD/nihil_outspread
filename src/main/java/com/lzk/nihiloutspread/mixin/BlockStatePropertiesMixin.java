package com.lzk.nihiloutspread.mixin;

import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(BlockStateProperties.class)
public abstract class BlockStatePropertiesMixin {
    @Mutable
    @Shadow
    @Final
    public static IntegerProperty DISTANCE;

    static {
        DISTANCE = IntegerProperty.create("distance", 1, 15);
    }
}
