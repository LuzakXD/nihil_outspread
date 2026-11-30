package com.lzk.nihiloutspread.entity.ai;

import java.util.EnumSet;
import java.util.List;

import com.lzk.nihiloutspread.entity.MurkletEntity;
import com.lzk.nihiloutspread.entity.PixieEntity;
import com.lzk.nihiloutspread.init.ModTags;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public class SeekBushLikeGoal extends Goal {

    private static final int SEARCH_RADIUS = 16;
    private static final int CHEW_TICKS = 100;

    private final PixieEntity mob;
    private BlockPos targetPos;
    private MurkletEntity targetMurklet;
    private Vec3 hoverOffset = Vec3.ZERO;

    public SeekBushLikeGoal(PixieEntity mob) {
        this.mob = mob;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        if (hasVisibleMurkletNearby()) {
            return false;
        }
        if (this.mob.getRandom().nextInt(60) != 0) {
            return false;
        }
        return findBushLikeTarget();
    }

    @Override
    public void start() {
        this.mob.setChewTimer(0);
        this.mob.setTravelTimer(0);
        this.hoverOffset = Vec3.ZERO;
        moveToTarget();
    }

    private void moveToTarget() {
        this.mob.getNavigation().moveTo(
                this.targetPos.getX() + 0.5,
                this.targetPos.getY() + 0.05,
                this.targetPos.getZ() + 0.5,
                1.0);
    }

    private boolean hasVisibleMurkletNearby() {
        return !this.mob.level().getEntitiesOfClass(
                MurkletEntity.class,
                this.mob.getBoundingBox().inflate(10.0D),
                m -> m.getHideState() == MurkletEntity.HIDE_STATE_NONE
                        || m.getHideState() == MurkletEntity.HIDE_STATE_BITING)
                .isEmpty();
    }

    @Override
    public void tick() {
        if (this.mob.getCooldown() > 0) {
            return;
        }

        if (this.targetPos == null) {
            return;
        }

        if ((this.targetMurklet != null && (!this.targetMurklet.isAlive()
                || (this.targetMurklet.getHideState() != MurkletEntity.HIDE_STATE_HIDDEN
                        && this.targetMurklet.getHideState() != MurkletEntity.HIDE_STATE_PEEKING)))
                || hasVisibleMurkletNearby()) {
            this.mob.triggerCooldown(60);
            this.stop();
            return;
        }

        double baseX = this.targetPos.getX() + 0.5;
        double baseY = this.targetPos.getY() + 0.05;
        double baseZ = this.targetPos.getZ() + 0.5;

        this.mob.getLookControl().setLookAt(baseX, baseY, baseZ);

        double distSqr = this.mob.distanceToSqr(baseX, baseY, baseZ);

        if (distSqr < 2.25) {
            this.mob.getNavigation().stop();

            if (this.mob.getRandom().nextInt(10) == 0) {
                double ox = (this.mob.getRandom().nextDouble() - 0.5) * 0.24;
                double oy = this.mob.getRandom().nextDouble() * 0.15;
                double oz = (this.mob.getRandom().nextDouble() - 0.5) * 0.24;
                this.hoverOffset = new Vec3(ox, oy, oz);
            }

            this.mob.getMoveControl().setWantedPosition(
                    baseX + this.hoverOffset.x,
                    baseY + this.hoverOffset.y,
                    baseZ + this.hoverOffset.z,
                    0.85D);

            if (distSqr < 0.64) {
                this.mob.setChewTimer(this.mob.getChewTimer() + 1);
                if (this.mob.getChewTimer() >= CHEW_TICKS) {
                    this.mob.triggerCooldown(200);
                    this.stop();
                }
            }
        } else {
            this.mob.setTravelTimer(this.mob.getTravelTimer() + 1);
            if (this.mob.getTravelTimer() > 120) {
                this.mob.triggerCooldown(60);
                this.stop();
                return;
            }
            if (this.mob.getNavigation().isDone()) {
                moveToTarget();
            }
        }
    }

    @Override
    public void stop() {
        this.mob.setChewTimer(0);
        this.mob.setTravelTimer(0);
        this.targetPos = null;
        this.targetMurklet = null;
        this.hoverOffset = Vec3.ZERO;
        this.mob.getNavigation().stop();
    }

    @Override
    public boolean canContinueToUse() {
        return this.targetPos != null && this.mob.getCooldown() == 0;
    }

    private boolean findBushLikeTarget() {
        BlockPos origin = this.mob.blockPosition();
        this.targetPos = null;
        this.targetMurklet = null;

        BlockPos bestBush = null;
        double bestBushDist = Double.MAX_VALUE;

        for (BlockPos pos : BlockPos.betweenClosed(
                origin.offset(-SEARCH_RADIUS, -10, -SEARCH_RADIUS),
                origin.offset(SEARCH_RADIUS, 6, SEARCH_RADIUS))) {
            if (!this.mob.level().getBlockState(pos).is(ModTags.Blocks.NIHIL_BUSHES)) {
                continue;
            }
            double dist = origin.distSqr(pos);
            if (dist < bestBushDist) {
                bestBushDist = dist;
                bestBush = pos.immutable();
            }
        }

        List<MurkletEntity> hidden = this.mob.level().getEntitiesOfClass(
                MurkletEntity.class,
                this.mob.getBoundingBox().inflate(SEARCH_RADIUS, 10.0D, SEARCH_RADIUS),
                m -> m.getHideState() == MurkletEntity.HIDE_STATE_HIDDEN
                        || m.getHideState() == MurkletEntity.HIDE_STATE_PEEKING);

        MurkletEntity bestMurklet = null;
        double bestMurkletDist = Double.MAX_VALUE;
        for (MurkletEntity m : hidden) {
            double dist = origin.distSqr(m.blockPosition());
            if (dist < bestMurkletDist) {
                bestMurkletDist = dist;
                bestMurklet = m;
            }
        }

        if (bestMurklet != null && bestBush != null) {
            if (bestMurkletDist <= bestBushDist * 1.3) {
                this.targetMurklet = bestMurklet;
                this.targetPos = bestMurklet.blockPosition();
            } else {
                this.targetPos = bestBush;
            }
            return true;
        }

        if (bestMurklet != null) {
            this.targetMurklet = bestMurklet;
            this.targetPos = bestMurklet.blockPosition();
            return true;
        }

        if (bestBush != null) {
            this.targetPos = bestBush;
            return true;
        }

        return false;
    }
}
