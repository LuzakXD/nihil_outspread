package com.lzk.nihiloutspread.blocks;

import com.lzk.nihiloutspread.init.ModBlocks;
import com.mojang.serialization.MapCodec;

import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.GrowingPlantHeadBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

public class SwirlingVinesBlock extends GrowingPlantHeadBlock {

    public static final MapCodec<SwirlingVinesBlock> CODEC = simpleCodec(SwirlingVinesBlock::new);

    protected static final VoxelShape SHAPE = Block.box(4.0D, 0.0D, 4.0D, 12.0D, 16.0D, 12.0D);

    public SwirlingVinesBlock(BlockBehaviour.Properties properties) {
        super(properties,
                Direction.DOWN,
                SHAPE,
                false,
                0.1);
    }

    @Override
    protected MapCodec<? extends GrowingPlantHeadBlock> codec() {
        return CODEC;
    }

    @Override
    protected Block getBodyBlock() {
        return ModBlocks.SWIRLING_VINES_PLANT.get();
    }

    @Override
    protected GrowingPlantHeadBlock getHeadBlock() {
        return this;
    }

    @Override
    protected boolean canGrowInto(BlockState state) {
        return state.isAir();
    }

    @Override
    protected int getBlocksToGrowWhenBonemealed(RandomSource random) {
        return 1;
    }
}