package com.lzk.nihiloutspread.blocks;

import com.lzk.nihiloutspread.init.ModBlocks;
import com.mojang.serialization.MapCodec;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.GrowingPlantBodyBlock;
import net.minecraft.world.level.block.GrowingPlantHeadBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.phys.shapes.VoxelShape;

public class SwirlingVinesPlantBlock extends GrowingPlantBodyBlock {

    public static final MapCodec<SwirlingVinesPlantBlock> CODEC = simpleCodec(SwirlingVinesPlantBlock::new);

    protected static final VoxelShape SHAPE = Block.box(4.0D, 0.0D, 4.0D, 12.0D, 16.0D, 12.0D);

    public SwirlingVinesPlantBlock(BlockBehaviour.Properties properties) {
        super(properties,
                Direction.DOWN,
                SHAPE,
                false);
    }

    @Override
    protected MapCodec<? extends GrowingPlantBodyBlock> codec() {
        return CODEC;
    }

    @Override
    protected GrowingPlantHeadBlock getHeadBlock() {
        return (GrowingPlantHeadBlock) ModBlocks.SWIRLING_VINES.get();
    }

    @Override
    protected Block getBodyBlock() {
        return this;
    }
}