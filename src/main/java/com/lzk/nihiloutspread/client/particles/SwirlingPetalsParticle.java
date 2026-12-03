package com.lzk.nihiloutspread.client.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.core.particles.SimpleParticleType;

public class SwirlingPetalsParticle extends TextureSheetParticle {

    private static final float ACCELERATION_SCALE = 0.0025F;
    private static final int INITIAL_LIFETIME = 200;

    private float rotSpeed;
    private final float spinAcceleration;
    private final float windBig;
    private final boolean swirl;
    private final boolean flowAway;
    private final double xaFlowScale;
    private final double zaFlowScale;
    private final double swirlPeriod;

    public static SwirlingPetalsParticleProvider provider(SpriteSet spriteSet) {
        return new SwirlingPetalsParticleProvider(spriteSet);
    }

    public static class SwirlingPetalsParticleProvider implements ParticleProvider<SimpleParticleType> {

        private final SpriteSet spriteSet;

        public SwirlingPetalsParticleProvider(SpriteSet spriteSet) {
            this.spriteSet = spriteSet;
        }

        @Override
        public Particle createParticle(
                SimpleParticleType typeIn,
                ClientLevel worldIn,
                double x,
                double y,
                double z,
                double xSpeed,
                double ySpeed,
                double zSpeed) {
            return new SwirlingPetalsParticle(
                    worldIn,
                    x,
                    y,
                    z,
                    this.spriteSet);
        }
    }

    protected SwirlingPetalsParticle(
            ClientLevel level,
            double x,
            double y,
            double z,
            SpriteSet spriteSet) {
        super(level, x, y, z);

        this.rotSpeed = (float) Math.toRadians(
                this.random.nextBoolean() ? -30.0 : 30.0);

        this.spinAcceleration = (float) Math.toRadians(
                this.random.nextBoolean() ? -5.0 : 5.0);

        this.windBig = 20.0F;
        this.swirl = true;
        this.flowAway = false;

        this.lifetime = INITIAL_LIFETIME;

        this.gravity = 0.50F * 1.2F * ACCELERATION_SCALE;

        float size = 2.0F * (this.random.nextBoolean()
                ? 0.05F
                : 0.075F);

        this.quadSize = size;
        this.setSize(size, size);

        this.friction = 1.0F;

        this.yd = -0.021F;

        float particleRandom = this.random.nextFloat();

        this.xaFlowScale = Math.cos(
                Math.toRadians(
                        particleRandom * 60.0F))
                * this.windBig;

        this.zaFlowScale = Math.sin(
                Math.toRadians(
                        particleRandom * 60.0F))
                * this.windBig;

        this.swirlPeriod = Math.toRadians(
                1000.0F +
                        particleRandom * 3000.0F);

        this.pickSprite(spriteSet);
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_OPAQUE;
    }

    private int groundTicks = -1;

    @Override
    public void tick() {

        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;

        if (this.onGround) {
            if (this.groundTicks < 0) {
                this.groundTicks = 50;
            }

            this.xd = 0.0;
            this.yd = 0.0;
            this.zd = 0.0;

            if (this.groundTicks <= 10) {
                this.setAlpha(Math.max(0.0F, this.groundTicks / 10.0F));
            }

            if (--this.groundTicks <= 0) {
                this.remove();
            }

            return;
        }

        if (this.lifetime-- <= 0) {
            this.remove();
        }

        if (!this.removed) {

            float aliveTicks = (float) (INITIAL_LIFETIME -
                    this.lifetime);

            float relativeAge = Math.min(
                    aliveTicks /
                            (float) INITIAL_LIFETIME,
                    1.0F);

            double xa = 0.0;
            double za = 0.0;

            if (this.flowAway) {

                xa += this.xaFlowScale *
                        Math.pow(
                                relativeAge,
                                1.25F);

                za += this.zaFlowScale *
                        Math.pow(
                                relativeAge,
                                1.25F);
            }

            if (this.swirl) {

                xa += relativeAge *
                        Math.cos(
                                relativeAge *
                                        this.swirlPeriod)
                        *
                        this.windBig;

                za += relativeAge *
                        Math.sin(
                                relativeAge *
                                        this.swirlPeriod)
                        *
                        this.windBig;
            }

            this.xd += xa *
                    ACCELERATION_SCALE;

            this.zd += za *
                    ACCELERATION_SCALE;

            this.yd -= this.gravity;

            this.rotSpeed += this.spinAcceleration /
                    20.0F;

            this.oRoll = this.roll;

            this.roll += this.rotSpeed /
                    20.0F;

            this.move(
                    this.xd,
                    this.yd,
                    this.zd);

            if (!this.removed) {

                this.xd *= this.friction;
                this.yd *= this.friction;
                this.zd *= this.friction;
            }
        }
    }
}