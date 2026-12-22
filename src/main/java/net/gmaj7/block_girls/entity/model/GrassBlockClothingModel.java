package net.gmaj7.block_girls.entity.model;

import net.gmaj7.block_girls.BlockGirls;
import net.gmaj7.block_girls.entity.renderState.BGRenderState;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.Identifier;

public class GrassBlockClothingModel extends AbstractBgClothingModel<BGRenderState>{
    public GrassBlockClothingModel(ModelPart root) {
        super(root, "grass_block");
    }

    public static final ModelLayerLocation GRASS_BLOCK_CLOTHING =
            new ModelLayerLocation(
                    Identifier.fromNamespaceAndPath(BlockGirls.MODID, "grass_block_clothing"), "main");

    public static LayerDefinition createBodyLayer(){
        MeshDefinition meshDefinition = getDefaultDefinition();
        PartDefinition partDefinition = meshDefinition.getRoot();

        PartDefinition body = partDefinition.getChild("body");

        PartDefinition skirt_mix4_r1 = body.addOrReplaceChild("skirt_mix4_r1", CubeListBuilder.create().texOffs(21, 79).addBox(-0.5F, -2.5F, -0.75F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, 7.8741F, 3.6753F, 0.6109F, 0.7854F, 0.0F));

        PartDefinition skirt_mix3_r1 = body.addOrReplaceChild("skirt_mix3_r1", CubeListBuilder.create().texOffs(14, 79).addBox(-0.5F, -2.5F, -0.75F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, 7.8741F, 2.6753F, 0.6109F, -0.7854F, 0.0F));

        PartDefinition skirt_mix2_r1 = body.addOrReplaceChild("skirt_mix2_r1", CubeListBuilder.create().texOffs(7, 79).addBox(-1.5F, -2.5F, -0.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, 7.8741F, -2.3247F, -0.6109F, 0.7854F, 0.0F));

        PartDefinition skirt_mix1_r1 = body.addOrReplaceChild("skirt_mix1_r1", CubeListBuilder.create().texOffs(0, 79).addBox(-0.5F, -2.5F, -0.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, 7.8741F, -2.3247F, -0.6109F, -0.7854F, 0.0F));

        PartDefinition skirt_behind_r1 = body.addOrReplaceChild("skirt_behind_r1", CubeListBuilder.create().texOffs(19, 62).addBox(-4.0F, -2.0F, -0.5F, 8.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.3741F, 2.9253F, 0.6109F, 0.0F, 0.0F));

        PartDefinition skirt_left_r1 = body.addOrReplaceChild("skirt_left_r1", CubeListBuilder.create().texOffs(19, 69).addBox(-0.5F, -2.5F, -1.5F, 1.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, 7.8741F, -0.0747F, 0.0F, 0.0F, -0.5236F));

        PartDefinition skirt_right_r1 = body.addOrReplaceChild("skirt_right_r1", CubeListBuilder.create().texOffs(0, 69).addBox(-0.5F, -2.5F, -1.5F, 1.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5F, 7.8741F, -0.0747F, 0.0F, 0.0F, 0.5236F));

        PartDefinition skirt_front_r1 = body.addOrReplaceChild("skirt_front_r1", CubeListBuilder.create().texOffs(0, 62).addBox(-4.0F, -2.0F, -0.5F, 8.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.3741F, -2.0747F, -0.6109F, 0.0F, 0.0F));

        return LayerDefinition.create(meshDefinition, 128, 128);
    }
}
