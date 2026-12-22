package net.gmaj7.block_girls.entity.model;// Made with Blockbench 5.2.1
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.gmaj7.block_girls.BlockGirls;
import net.gmaj7.block_girls.entity.renderState.BGRenderState;
import net.gmaj7.block_girls.entity.renderState.FletchintTableRenderState;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.client.entity.animation.json.AnimationHolder;

public class FletchingTableClothingModel extends AbstractBgClothingModel<FletchintTableRenderState> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation FLETCHING_TABLE_CLOTHING = new ModelLayerLocation(Identifier.fromNamespaceAndPath(BlockGirls.MODID, "fletching_table_clothing"), "main");
	public static final AnimationHolder ATTACK_1 = Model.getAnimation(Identifier.fromNamespaceAndPath(BlockGirls.MODID, "fletching_table/attack_1"));

	private final KeyframeAnimation attack_1;

	private final ModelPart add;

	public FletchingTableClothingModel(ModelPart root, String uniqueSpace) {
		super(root, uniqueSpace);
		this.add = root.getChild("add");
		this.attack_1 = ATTACK_1.get().bake(root);
	}

	public static LayerDefinition createLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0.0F, -4.0F, 0.0F));

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 4.6259F, -0.4253F));

		PartDefinition cape_r1 = body.addOrReplaceChild("cape_r1", CubeListBuilder.create().texOffs(0, 62).addBox(-4.0F, -4.0F, -1.0F, 8.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, 4.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition breast_r1 = body.addOrReplaceChild("breast_r1", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.0F, 0.3741F, -0.5747F, 1.0472F, 0.0F, 0.0F));

		PartDefinition arms = partdefinition.addOrReplaceChild("arms", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition right_arm = arms.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.offset(-5.0F, 0.0F, 0.0F));

		PartDefinition right_down = right_arm.addOrReplaceChild("right_down", CubeListBuilder.create(), PartPose.offset(0.0F, 6.0F, 0.0F));

		PartDefinition right_up = right_arm.addOrReplaceChild("right_up", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition left_arm = arms.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.offset(5.0F, 0.0F, 0.0F));

		PartDefinition left_up = left_arm.addOrReplaceChild("left_up", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition left_down = left_arm.addOrReplaceChild("left_down", CubeListBuilder.create(), PartPose.offset(0.0F, 6.0F, 0.0F));

		PartDefinition legs = partdefinition.addOrReplaceChild("legs", CubeListBuilder.create(), PartPose.offset(0.0F, 11.0F, 0.0F));

		PartDefinition left_leg = legs.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.offset(-2.0F, 0.0F, 0.0F));

		PartDefinition left_leg_up = left_leg.addOrReplaceChild("left_leg_up", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition left_leg_down = left_leg.addOrReplaceChild("left_leg_down", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition right_leg = legs.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.offset(2.0F, 0.0F, 0.0F));

		PartDefinition right_leg_up = right_leg.addOrReplaceChild("right_leg_up", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition right_leg_down = right_leg.addOrReplaceChild("right_leg_down", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition add = partdefinition.addOrReplaceChild("add", CubeListBuilder.create(), PartPose.offset(0.0F, 11.0F, 1.55F));

		PartDefinition cube_r1 = add.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(10, 83).mirror().addBox(0.0F, 0.0F, -3.0F, 1.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(3.55F, 1.0F, 0.0F, 0.0F, 0.0F, -0.0873F));

		PartDefinition cube_r2 = add.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 83).addBox(-1.0F, 0.0F, -3.0F, 1.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.55F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0873F));

		PartDefinition cube_r3 = add.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 73).addBox(-2.0F, -2.0F, 0.0F, 3.0F, 9.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(8, 73).addBox(-6.0F, -2.0F, 0.0F, 3.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 2.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(FletchintTableRenderState state) {
		super.setupAnim(state);
		attack_1.apply(state.attackAnimationState, state.ageInTicks);
	}
}