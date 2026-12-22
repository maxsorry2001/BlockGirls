package net.gmaj7.block_girls.entity.render;

import net.gmaj7.block_girls.BlockGirls;
import net.gmaj7.block_girls.entity.custom.GrassBlock;
import net.gmaj7.block_girls.entity.model.BGBaseGirlModel;
import net.gmaj7.block_girls.entity.model.GrassBlockClothingModel;
import net.gmaj7.block_girls.entity.render.layer.GrassBlockClothingLayer;
import net.gmaj7.block_girls.entity.renderState.BGRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;

public class GrassBlockRender extends AbstractBGRender<GrassBlock, BGRenderState> {
    private static final Identifier TEX_LOCATION = Identifier.fromNamespaceAndPath(BlockGirls.MODID, "textures/entity/mob/grass_block.png");

    public GrassBlockRender(EntityRendererProvider.Context context) {
        super(context,
                new BGBaseGirlModel(context.bakeLayer(BGBaseGirlModel.LAYER_LOCATION), "grass_block"), 0.5F);
        this.addLayer(new GrassBlockClothingLayer(this,
                new GrassBlockClothingModel(context.bakeLayer(GrassBlockClothingModel.GRASS_BLOCK_CLOTHING)), getClothingTexture()));
    }

    @Override
    public BGRenderState createRenderState() {
        return new BGRenderState();
    }

    @Override
    public Identifier getTextureLocation(BGRenderState state) {
        return TEX_LOCATION;
    }

    @Override
    protected Identifier getClothingTexture() {
        return TEX_LOCATION;
    }
}
