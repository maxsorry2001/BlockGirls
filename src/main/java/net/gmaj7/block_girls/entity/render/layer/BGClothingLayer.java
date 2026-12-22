package net.gmaj7.block_girls.entity.render.layer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.gmaj7.block_girls.entity.model.AbstractBgClothingModel;
import net.gmaj7.block_girls.entity.model.BGBaseGirlModel;
import net.gmaj7.block_girls.entity.renderState.BGRenderState;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.Identifier;

public class BGClothingLayer<S extends BGRenderState, T extends AbstractBgClothingModel<S>> extends RenderLayer<S, BGBaseGirlModel<S>> {
    private final T clothingModel;
    private final Identifier texture;

    public BGClothingLayer(RenderLayerParent<S, BGBaseGirlModel<S>> renderer, T clothingModel, Identifier texture) {
        super(renderer);
        this.clothingModel = clothingModel;
        this.texture = texture;
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, S state, float yRot, float xRot) {
        if (state.isInvisible) {
            return;
        }

        renderColoredCutoutModel(
                this.clothingModel,
                this.texture,
                poseStack,
                submitNodeCollector,
                lightCoords,
                state,
                -1,
                1
        );
    }
}
