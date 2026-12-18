package net.gmaj7.block_girls.entity.render.layer;

import net.gmaj7.block_girls.entity.model.BGBaseGirlModel;
import net.gmaj7.block_girls.entity.model.FletchingTableClothingModel;
import net.gmaj7.block_girls.entity.model.GrassBlockClothingModel;
import net.gmaj7.block_girls.entity.renderState.BGRenderState;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.resources.Identifier;

public class FletchingTableClothingLayer extends BGClothingLayer<FletchingTableClothingModel>{
    public FletchingTableClothingLayer(RenderLayerParent<BGRenderState, BGBaseGirlModel> renderer, FletchingTableClothingModel clothingModel, Identifier texture) {
        super(renderer, clothingModel, texture);
    }
}
