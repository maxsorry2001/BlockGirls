package net.gmaj7.block_girls.entity.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.gmaj7.block_girls.BlockGirls;
import net.gmaj7.block_girls.entity.custom.customGirls.FletchingTable;
import net.gmaj7.block_girls.entity.model.FletchingTableClothingModel;
import net.gmaj7.block_girls.entity.renderState.FletchintTableRenderState;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.resources.Identifier;

public class FletchingTableRender extends AbstractBGRender<FletchingTable, FletchintTableRenderState> {
    private static final Identifier TEX_LOCATION = Identifier.fromNamespaceAndPath(BlockGirls.MODID, "textures/entity/mob/fletching_table.png");

    public FletchingTableRender(EntityRendererProvider.Context context) {
        super(context,
                new FletchingTableClothingModel(context.bakeLayer(FletchingTableClothingModel.FLETCHING_TABLE_CLOTHING)), 0.5F);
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
}
