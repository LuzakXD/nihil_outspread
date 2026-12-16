package com.lzk.nihiloutspread.blocks;

import com.lzk.nihiloutspread.blocks.e.TriplePlantPart;
import com.lzk.nihiloutspread.init.ModTags;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.material.Fluids;

public class TriplePlantBlock extends BushBlock {

    public static final MapCodec<TriplePlantBlock> CODEC = simpleCodec(TriplePlantBlock::new);
    public static final EnumProperty<TriplePlantPart> PART =
            EnumProperty.create("part", TriplePlantPart.class);

    @Override
    public MapCodec<? extends TriplePlantBlock> codec() {
        return CODEC;
    }

    public TriplePlantBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(PART, TriplePlantPart.BOTTOM));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(PART);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockPos pos = context.getClickedPos();
        Level level = context.getLevel();
        if (pos.getY() < level.getMaxBuildHeight() - 2
                && level.getBlockState(pos.above()).canBeReplaced(context)
                && level.getBlockState(pos.above(2)).canBeReplaced(context)) {
            return super.getStateForPlacement(context);
        }
        return null;
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state,
                            LivingEntity placer, ItemStack stack) {
        BlockPos middlePos = pos.above();
        BlockPos topPos = pos.above(2);
        level.setBlock(middlePos,
                copyWaterloggedFrom(level, middlePos, this.defaultBlockState().setValue(PART, TriplePlantPart.MIDDLE)), 3);
        level.setBlock(topPos,
                copyWaterloggedFrom(level, topPos, this.defaultBlockState().setValue(PART, TriplePlantPart.TOP)), 3);
    }

    @Override
    protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
        return state.is(ModTags.Blocks.NIHIL_BUSHES_MAY_PLACE_ON);
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        TriplePlantPart part = state.getValue(PART);
        BlockState below = level.getBlockState(pos.below());
        BlockState above = level.getBlockState(pos.above());

        return switch (part) {
            case BOTTOM -> super.canSurvive(state, level, pos);
            case MIDDLE -> below.is(this) && below.getValue(PART) == TriplePlantPart.BOTTOM
                    && above.is(this) && above.getValue(PART) == TriplePlantPart.TOP;
            case TOP -> below.is(this) && below.getValue(PART) == TriplePlantPart.MIDDLE;
        };
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction facing, BlockState facingState,
                                     LevelAccessor level, BlockPos currentPos, BlockPos facingPos) {
        if (facing.getAxis() == Direction.Axis.Y) {
            return state.canSurvive(level, currentPos)
                    ? super.updateShape(state, facing, facingState, level, currentPos, facingPos)
                    : Blocks.AIR.defaultBlockState();
        }
        return super.updateShape(state, facing, facingState, level, currentPos, facingPos);
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (!level.isClientSide) {
            if (player.isCreative()) {
                preventDropFromOtherParts(level, pos, state, player);
            } else {
                dropResources(state, level, pos, null, player, player.getMainHandItem());
            }
        }
        return super.playerWillDestroy(level, pos, state, player);
    }

    @Override
    public void playerDestroy(Level level, Player player, BlockPos pos, BlockState state,
                              net.minecraft.world.level.block.entity.BlockEntity te, ItemStack stack) {
        super.playerDestroy(level, player, pos, Blocks.AIR.defaultBlockState(), te, stack);
    }

    protected static void preventDropFromOtherParts(Level level, BlockPos pos, BlockState state, Player player) {
        TriplePlantPart part = state.getValue(PART);
        if (part == TriplePlantPart.BOTTOM) return;

        BlockPos bottomPos = switch (part) {
            case MIDDLE -> pos.below();
            case TOP -> pos.below(2);
            case BOTTOM -> pos;
        };
        BlockState bottomState = level.getBlockState(bottomPos);
        if (bottomState.is(state.getBlock()) && bottomState.getValue(PART) == TriplePlantPart.BOTTOM) {
            BlockState fluidState = bottomState.getFluidState().is(Fluids.WATER)
                    ? Blocks.WATER.defaultBlockState()
                    : Blocks.AIR.defaultBlockState();
            level.setBlock(bottomPos, fluidState, 35);
            level.levelEvent(player, 2001, bottomPos, Block.getId(bottomState));

            BlockPos middlePos = bottomPos.above();
            BlockState middleState = level.getBlockState(middlePos);
            if (middleState.is(state.getBlock())) {
                level.setBlock(middlePos, Blocks.AIR.defaultBlockState(), 35);
            }
            BlockPos topPos = bottomPos.above(2);
            BlockState topState = level.getBlockState(topPos);
            if (topState.is(state.getBlock())) {
                level.setBlock(topPos, Blocks.AIR.defaultBlockState(), 35);
            }
        }
    }

    public static void placeAt(LevelAccessor level, BlockState state, BlockPos pos, int flags) {
        level.setBlock(pos, copyWaterloggedFrom(level, pos, state.setValue(PART, TriplePlantPart.BOTTOM)), flags);
        level.setBlock(pos.above(), copyWaterloggedFrom(level, pos.above(), state.setValue(PART, TriplePlantPart.MIDDLE)), flags);
        level.setBlock(pos.above(2), copyWaterloggedFrom(level, pos.above(2), state.setValue(PART, TriplePlantPart.TOP)), flags);
    }

    public static BlockState copyWaterloggedFrom(LevelReader level, BlockPos pos, BlockState state) {
        return state.hasProperty(net.minecraft.world.level.block.state.properties.BlockStateProperties.WATERLOGGED)
                ? state.setValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.WATERLOGGED,
                        level.isWaterAt(pos))
                : state;
    }

    @Override
    public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return true;
    }

    @Override
    public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return 60;
    }

    @Override
    public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return 100;
    }
}