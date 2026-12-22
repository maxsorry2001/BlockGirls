package net.gmaj7.block_girls.entity.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.gmaj7.block_girls.BlockGirls;
import net.gmaj7.block_girls.entity.custom.FletchingTable;
import net.gmaj7.block_girls.entity.model.BGBaseGirlModel;
import net.gmaj7.block_girls.entity.model.FletchingTableClothingModel;
import net.gmaj7.block_girls.entity.render.layer.FletchingTableClothingLayer;
import net.gmaj7.block_girls.entity.renderState.BGRenderState;
import net.gmaj7.block_girls.entity.renderState.FletchintTableRenderState;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.resources.Identifier;

public class FletchingTableRender extends AbstractBGRender<FletchingTable, FletchintTableRenderState> {
    private static final Identifier TEX_LOCATION = Identifier.fromNamespaceAndPath(BlockGirls.MODID, "textures/entity/mob/fletching_table.png");

    public FletchingTableRender(EntityRendererProvider.Context context) {
        super(context,
                new BGBaseGirlModel(context.bakeLayer(BGBaseGirlModel.LAYER_LOCATION), "fletching_table"), 0.5F);
        this.addLayer(new FletchingTableClothingLayer(this,
                new FletchingTableClothingModel(context.bakeLayer(FletchingTableClothingModel.FLETCHING_TABLE_CLOTHING), "fletching_table"), getClothingTexture()));
    }

    @Override
    public FletchintTableRenderState createRenderState() {
        return new FletchintTableRenderState();
    }

    @Override
    public void extractRenderState(FletchingTable entity, FletchintTableRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.attackAnimationState.copyFrom(entity.attackAnimationState);
    }

    @Override
    public void submit(FletchintTableRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        super.submit(state, poseStack, submitNodeCollector, camera);
    }

    @Override
    public Identifier getTextureLocation(FletchintTableRenderState state) {
        return TEX_LOCATION;
    }

    @Override
    protected Identifier getClothingTexture() {
        return TEX_LOCATION;
    }
}
