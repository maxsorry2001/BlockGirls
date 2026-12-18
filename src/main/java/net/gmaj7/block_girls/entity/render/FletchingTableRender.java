package net.gmaj7.block_girls.entity.render;

import net.gmaj7.block_girls.BlockGirls;
import net.gmaj7.block_girls.entity.custom.FletchingTable;
import net.gmaj7.block_girls.entity.custom.GrassBlock;
import net.gmaj7.block_girls.entity.model.BGBaseGirlModel;
import net.gmaj7.block_girls.entity.model.FletchingTableClothingModel;
import net.gmaj7.block_girls.entity.model.GrassBlockClothingModel;
import net.gmaj7.block_girls.entity.render.layer.GrassBlockClothingLayer;
import net.gmaj7.block_girls.entity.renderState.BGRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;

public class FletchingTableRender extends AbstractBGRender<FletchingTable> {
    private static final Identifier TEX_LOCATION = Identifier.fromNamespaceAndPath(BlockGirls.MODID, "textures/entity/mob/fletching_table.png");

    public FletchingTableRender(EntityRendererProvider.Context context) {
        super(context,
                new BGBaseGirlModel(context.bakeLayer(BGBaseGirlModel.LAYER_LOCATION), "fletching_table"),0.5F);
        this.addLayer(new GrassBlockClothingLayer(this,
                new GrassBlockClothingModel(context.bakeLayer(FletchingTableClothingModel.FLETCHING_TABLE_CLOTHING), "fletching_table"), getClothingTexture()));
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
