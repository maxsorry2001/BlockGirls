package net.gmaj7.block_girls.entity.render;

import net.gmaj7.block_girls.BlockGirls;
import net.gmaj7.block_girls.entity.custom.customGirls.GrassBlock;
import net.gmaj7.block_girls.entity.model.GrassBlockClothingModel;
import net.gmaj7.block_girls.entity.renderState.BGRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;

public class GrassBlockRender extends AbstractBGRender<GrassBlock, BGRenderState> {
    private static final Identifier TEX_LOCATION = Identifier.fromNamespaceAndPath(BlockGirls.MODID, "textures/entity/mob/grass_block.png");

    public GrassBlockRender(EntityRendererProvider.Context context) {
        super(context,
                new GrassBlockClothingModel(context.bakeLayer(GrassBlockClothingModel.LAYER_LOCATION)), 0.5F);
    }

    @Override
    public BGRenderState createRenderState() {
        return new BGRenderState();
    }

    @Override
    public Identifier getTextureLocation(BGRenderState state) {
        return TEX_LOCATION;
    }
}
