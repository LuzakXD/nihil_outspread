package com.lzk.nihiloutspread.blocks;

import com.lzk.nihiloutspread.init.ModBlocks;
import com.lzk.nihiloutspread.init.ModTags;
import com.mojang.serialization.MapCodec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class NihilBigBushesBlock extends BushBlock {

    public static final MapCodec<NihilBigBushesBlock> CODEC = simpleCodec(NihilBigBushesBlock::new);
    protected static final VoxelShape SHAPE = Block.box(0.0, 0.0, 0.0, 16.0, 16.0, 16.0);

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    public MapCodec<NihilBigBushesBlock> codec() {
        return CODEC;
    }

    public NihilBigBushesBlock(Properties props) {
        super(props);
    }

    // placeholder for now, will be replaced with a tag for each big bush type when
    // more are added
    @Override
    protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
        return state.is(ModTags.Blocks.NIHIL_BUSHES_MAY_PLACE_ON)
                || state.is(ModBlocks.BLOODBARK_FAMILY.folha.get())
                || state.is(ModBlocks.BLOODBARK_FAMILY.tronco.get())
                || state.is(ModBlocks.BLOODBARK_FAMILY.madeira.get())
                || state.is(ModBlocks.BLOODBARK_FAMILY.variantesTronco.descascado())
                || state.is(ModBlocks.BLOODBARK_FAMILY.variantesMadeira.descascado());
    }

    @Override
    public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos,
            Direction direction) {
        return true;
    }

    @Override
    public int getFlammability(BlockState state, BlockGetter level, BlockPos pos,
            Direction direction) {
        return 60;
    }

    @Override
    public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos,
            Direction direction) {
        return 100;
    }

}
