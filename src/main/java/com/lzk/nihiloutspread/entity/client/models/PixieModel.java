package com.lzk.nihiloutspread.entity.client.models;

import com.lzk.nihiloutspread.NihilOutspread;
import com.lzk.nihiloutspread.entity.PixieEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.RenderType;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class PixieModel<T extends PixieEntity> extends HierarchicalModel<T> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			ResourceLocation.fromNamespaceAndPath(NihilOutspread.MODID, "pixie"), "main");
	private final ModelPart root;
	private final ModelPart body;
	private final ModelPart wings;
	private final ModelPart left_upper_wing;
	private final ModelPart right_upper_wing;
	private final ModelPart left_lower_wing;
	private final ModelPart right_lower_wing;

	public PixieModel(ModelPart root) {
		super(RenderType::entityCutout);
		this.root = root.getChild("root");
		this.body = this.root.getChild("body");
		this.wings = this.root.getChild("wings");
		this.left_upper_wing = this.wings.getChild("left_upper_wing");
		this.right_upper_wing = this.wings.getChild("right_upper_wing");
		this.left_lower_wing = this.wings.getChild("left_lower_wing");
		this.right_lower_wing = this.wings.getChild("right_lower_wing");
	}

	@SuppressWarnings("unused")
	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(),
				PartPose.offset(0.0F, 22.0F, 0.0F));

		PartDefinition body = root.addOrReplaceChild("body",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-2.0F, -4.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
						.texOffs(16, 0).addBox(-2.0F, -4.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-4.25F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition wings = root.addOrReplaceChild("wings", CubeListBuilder.create(),
				PartPose.offset(0.0F, -2.0F, 2.0F));

		PartDefinition left_upper_wing = wings.addOrReplaceChild("left_upper_wing",
				CubeListBuilder.create().texOffs(1, 12).mirror()
						.addBox(0.0F, -6.0F, 0.0F, 0.0F, 6.0F, 8.0F, new CubeDeformation(
								0.025F))
						.mirror(false),
				PartPose.offset(2.0F, -1.0F, 0.5F));

		PartDefinition right_upper_wing = wings.addOrReplaceChild("right_upper_wing", CubeListBuilder.create()
				.texOffs(1, 12).addBox(0.0F, -6.0F, 0.0F, 0.0F, 6.0F, 8.0F, new CubeDeformation(
						0.025F)),
				PartPose.offset(-2.0F, -1.0F, 0.5F));

		PartDefinition left_lower_wing = wings.addOrReplaceChild("left_lower_wing",
				CubeListBuilder.create().texOffs(18, 20).mirror()
						.addBox(0.0F, 0.0F, 0.0F, 0.0F, 5.0F, 7.0F, new CubeDeformation(
								0.025F))
						.mirror(false),
				PartPose.offset(2.0F, 1.0F, 0.5F));

		PartDefinition right_lower_wing = wings.addOrReplaceChild("right_lower_wing", CubeListBuilder.create()
				.texOffs(18, 20).addBox(0.0F, 0.0F, 0.0F, 0.0F, 5.0F, 7.0F, new CubeDeformation(
						0.025F)),
				PartPose.offset(-2.0F, 1.0F, 0.5F));

		return LayerDefinition.create(meshdefinition, 32, 32);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount,
			float ageInTicks, float netHeadYaw, float headPitch) {
		this.root.getAllParts().forEach(ModelPart::resetPose);

		PixieEntity pixie = (PixieEntity) entity;
		float target = pixie.clientCooldownTicks > 0 ? 45F * Mth.DEG_TO_RAD : 0.0F;
		pixie.clientCooldownTilt = Mth.lerp(0.15F, pixie.clientCooldownTilt, target);

		float flapStartTarget = pixie.clientCooldownTicks > 0 ? 0.6F : 1.2F;
		float flapEndTarget = pixie.clientCooldownTicks > 0 ? 1.2F : 0.6F;

		final float maxAngleRad = 67.5F * Mth.DEG_TO_RAD;

		final float flapSpeed = Mth.lerp(0.15F, flapStartTarget, flapEndTarget);
		;
		final float lowerDelay = 0.8F;

		float phase = ageInTicks * flapSpeed;

		float waveUpper = (Mth.sin(phase) + 1.0F) * 0.5F;
		float waveLower = (Mth.sin(phase - lowerDelay) + 1.0F) * 0.5F;

		float upperAngle = maxAngleRad * waveUpper;
		float lowerAngle = maxAngleRad * waveLower;

		this.left_upper_wing.yRot = upperAngle;
		this.right_upper_wing.yRot = -upperAngle;
		this.left_lower_wing.yRot = lowerAngle;
		this.right_lower_wing.yRot = -lowerAngle;

		this.left_upper_wing.xRot -= pixie.clientCooldownTilt;
		this.right_upper_wing.xRot -= pixie.clientCooldownTilt;
		this.left_lower_wing.xRot -= pixie.clientCooldownTilt;
		this.right_lower_wing.xRot -= pixie.clientCooldownTilt;
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay,
			int color) {
		root.render(poseStack, buffer, packedLight, packedOverlay, color);
	}

	@Override
	public ModelPart root() {
		return this.root;
	}
}