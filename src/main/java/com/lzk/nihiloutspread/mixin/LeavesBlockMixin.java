package com.lzk.nihiloutspread.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.lzk.nihiloutspread.init.ModTags;

@Mixin(LeavesBlock.class)
public abstract class LeavesBlockMixin {

    private static final int MAX_DISTANCE = 15;

    private static boolean isLongerDistance(BlockState state) {
        return state.is(ModTags.Blocks.LONGER_LEAVES);
    }

    @Inject(method = "updateDistance", at = @At("RETURN"), cancellable = true)
    private static void wtn$updateDistance(BlockState state, LevelAccessor level, BlockPos pos,
            CallbackInfoReturnable<BlockState> cir) {
        if (!isLongerDistance(state))
            return;

        int newDist = MAX_DISTANCE;
        BlockPos.MutableBlockPos mutablePos = new BlockPos.MutableBlockPos();
        for (Direction direction : Direction.values()) {
            mutablePos.setWithOffset(pos, direction);
            BlockState neighbor = level.getBlockState(mutablePos);
            int neighborDist = getCustomDistance(neighbor);
            newDist = Math.min(newDist, neighborDist + 1);
            if (newDist == 1)
                break;
        }
        cir.setReturnValue(state.setValue(LeavesBlock.DISTANCE, newDist));
    }

    private static int getCustomDistance(BlockState state) {
        if (state.is(net.minecraft.tags.BlockTags.LOGS)) {
            return 0;
        }
        if (state.hasProperty(LeavesBlock.DISTANCE)) {
            return state.getValue(LeavesBlock.DISTANCE);
        }
        return MAX_DISTANCE;
    }

    @Inject(method = "isRandomlyTicking", at = @At("RETURN"), cancellable = true)
    private void wtn$isRandomlyTicking(BlockState state, CallbackInfoReturnable<Boolean> cir) {
        if (isLongerDistance(state)) {
            int distance = state.getValue(LeavesBlock.DISTANCE);
            boolean persistent = state.getValue(LeavesBlock.PERSISTENT);
            cir.setReturnValue(distance == MAX_DISTANCE && !persistent);
        }
    }

    @Inject(method = "decaying", at = @At("RETURN"), cancellable = true)
    private void wtn$decaying(BlockState state, CallbackInfoReturnable<Boolean> cir) {
        if (isLongerDistance(state)) {
            boolean persistent = state.getValue(LeavesBlock.PERSISTENT);
            int distance = state.getValue(LeavesBlock.DISTANCE);
            cir.setReturnValue(!persistent && distance == MAX_DISTANCE);
        }
    }
}