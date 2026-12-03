package com.lzk.nihiloutspread.blocks;

import com.lzk.nihiloutspread.init.ModFluids;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public class NexusBlock extends LiquidBlock {
    public NexusBlock() {
        super(ModFluids.NEXUS.get(),
                BlockBehaviour.Properties.of()
                        .mapColor(MapColor.COLOR_BLACK)
                        .strength(100f)
                        .lightLevel(state -> 7)
                        .noCollission()
                        .noLootTable()
                        .liquid()
                        .pushReaction(PushReaction.DESTROY)
                        .sound(SoundType.EMPTY)
                        .replaceable());
    }

    @Override
    public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
        return 15;
    }
}
