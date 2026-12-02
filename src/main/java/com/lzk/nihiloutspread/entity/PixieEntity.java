package com.lzk.nihiloutspread.entity;

import java.util.List;

import com.lzk.nihiloutspread.entity.ai.SeekBushLikeGoal;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomFlyingGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.util.AirAndWaterRandomPos;
import net.minecraft.world.entity.ai.util.HoverRandomPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class PixieEntity extends PathfinderMob {

    private int chewTimer;
    private int travelTimer;
    private int travelCooldown;

    public static final byte EVENT_COOLDOWN_SHORT = 10;
    public static final byte EVENT_COOLDOWN_LONG = 11;

    public int clientCooldownTicks = 0;
    public float clientCooldownTilt = 0.0f;

    public void triggerCooldown(int ticks) {
        this.setCooldown(ticks);
        if (!this.level().isClientSide) {
            byte eventId = ticks >= 200 ? EVENT_COOLDOWN_LONG : EVENT_COOLDOWN_SHORT;
            this.level().broadcastEntityEvent(this, eventId);
        }
    }

    public int getChewTimer() {
        return this.chewTimer;
    }

    public void setChewTimer(int timer) {
        this.chewTimer = timer;
    }

    public int getTravelTimer() {
        return this.travelTimer;
    }

    public void setTravelTimer(int timer) {
        this.travelTimer = timer;
    }

    public int getCooldown() {
        return this.travelCooldown;
    }

    public void setCooldown(int cooldown) {
        this.travelCooldown = cooldown;
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide && this.getCooldown() > 0) {
            this.setCooldown(this.getCooldown() - 1);
        }
        if (this.level().isClientSide && this.clientCooldownTicks > 0) {
            this.clientCooldownTicks--;
        }
    }

    @Override
    public void handleEntityEvent(byte id) {
        if (this.level().isClientSide) {
            if (id == EVENT_COOLDOWN_SHORT) {
                this.clientCooldownTicks = 60;
                return;
            }
            if (id == EVENT_COOLDOWN_LONG) {
                this.clientCooldownTicks = 200;
                return;
            }
        }
        super.handleEntityEvent(id);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("p_ChewTimer", this.getChewTimer());
        tag.putInt("p_TravelTimer", this.getTravelTimer());
        tag.putInt("p_Cooldown", this.getCooldown());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.setChewTimer(tag.getInt("p_ChewTimer"));
        this.setTravelTimer(tag.getInt("p_TravelTimer"));
        this.setCooldown(tag.getInt("p_Cooldown"));
    }

    public PixieEntity(EntityType<? extends PathfinderMob> entityType, Level level) {
        super(entityType, level);
        this.moveControl = new FlyingMoveControl(this, 20, true);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 2.0D)
                .add(Attributes.FLYING_SPEED, 0.1F)
                .add(Attributes.MOVEMENT_SPEED, 0.1F)
                .add(Attributes.FOLLOW_RANGE, 12.0)
                .add(Attributes.SCALE, 0.6D);
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        FlyingPathNavigation navigation = new FlyingPathNavigation(this, level);
        navigation.setCanOpenDoors(false);
        navigation.setCanFloat(true);
        navigation.setCanPassDoors(true);
        return navigation;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new PanicGoal(this, 1.5D) {
            @Override // im too lazy to create a new class rn
            protected boolean findRandomPosition() {
                Vec3 view = this.mob.getViewVector(0.0F);
                Vec3 pos = HoverRandomPos.getPos(this.mob, 8, 7, view.x, view.z, ((float) Math.PI / 2F), 3, 1);
                if (pos == null) {
                    pos = AirAndWaterRandomPos.getPos(this.mob, 8, 4, -2, view.x, view.z, ((float) Math.PI / 2F));
                }
                if (pos != null) {
                    this.posX = pos.x;
                    this.posY = pos.y;
                    this.posZ = pos.z;
                    return true;
                }
                return false;
            }
        });

        this.goalSelector.addGoal(2, new SeekBushLikeGoal(this));

        this.goalSelector.addGoal(3, new PixieAvoidMurkletGoal(this, 12.0F, 1.0, 1.2));

        WaterAvoidingRandomFlyingGoal flyingGoal = new WaterAvoidingRandomFlyingGoal(this, 1.0D);
        flyingGoal.setInterval(15);
        this.goalSelector.addGoal(4, flyingGoal);
        this.goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));
    }

    // thank you allay
    @Override
    public void travel(Vec3 travelVector) {
        if (this.isControlledByLocalInstance()) {
            if (this.isInWater()) {
                this.moveRelative(0.02F, travelVector);
                this.move(MoverType.SELF, this.getDeltaMovement());
                this.setDeltaMovement(this.getDeltaMovement().scale(0.8F));
            } else if (this.isInLava()) {
                this.moveRelative(0.02F, travelVector);
                this.move(MoverType.SELF, this.getDeltaMovement());
                this.setDeltaMovement(this.getDeltaMovement().scale(0.5));
            } else {
                this.moveRelative(this.getSpeed(), travelVector);
                this.move(MoverType.SELF, this.getDeltaMovement());
                this.setDeltaMovement(this.getDeltaMovement().scale(0.91F));
            }
        }
        this.calculateEntityAnimation(false);
    }

    @Override
    protected void checkFallDamage(double y, boolean onGround, BlockState state, BlockPos pos) {
    }

    // thanks wolf for the idea
    class PixieAvoidMurkletGoal extends AvoidEntityGoal<MurkletEntity> {
        private final PixieEntity pixie;
        private final float maxDist;

        public PixieAvoidMurkletGoal(PixieEntity pixie, float maxDist,
                double walkSpeedModifier, double sprintSpeedModifier) {
            super(pixie, MurkletEntity.class, maxDist, walkSpeedModifier, sprintSpeedModifier);
            this.pixie = pixie;
            this.maxDist = maxDist;
        }

        @Override
        public boolean canUse() {
            List<MurkletEntity> candidates = this.pixie.level().getEntitiesOfClass(
                    MurkletEntity.class,
                    this.pixie.getBoundingBox().inflate(this.maxDist, this.maxDist, this.maxDist),
                    m -> m.isAlive() && m.isVisible());
            if (candidates.isEmpty())
                return false;

            this.toAvoid = candidates.stream()
                    .min(java.util.Comparator.comparingDouble(this.pixie::distanceToSqr))
                    .orElse(null);
            if (this.toAvoid == null)
                return false;

            @SuppressWarnings("null")
            Vec3 away = this.pixie.position().subtract(this.toAvoid.position());
            if (away.lengthSqr() < 1.0E-6) {
                away = new Vec3(
                        this.pixie.getRandom().nextDouble() - 0.5,
                        0,
                        this.pixie.getRandom().nextDouble() - 0.5);
            }
            away = away.normalize();

            Vec3 target = HoverRandomPos.getPos(
                    this.pixie, 10, 7,
                    (float) away.x, (float) away.z,
                    (float) (Math.PI / 2F), 3, 1);
            if (target == null) {
                target = AirAndWaterRandomPos.getPos(
                        this.pixie, 10, 7, 3,
                        away.x, away.z, (float) (Math.PI / 2F));
            }
            if (target == null)
                return false;

            this.path = this.pathNav.createPath(target.x, target.y, target.z, 0);
            return this.path != null;
        }
    }

}
