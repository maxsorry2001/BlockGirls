package net.gmaj7.block_girls.entity.render;

import net.gmaj7.block_girls.entity.custom.normalEtities.GirlArrow;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.ArrowRenderState;
import net.minecraft.resources.Identifier;

public class GirlArrowRender extends ArrowRenderer<GirlArrow, ArrowRenderState> {
    public GirlArrowRender(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    protected Identifier getTextureLocation(ArrowRenderState state) {
        return Identifier.withDefaultNamespace("textures/entity/projectiles/arrow.png");
    }

    @Override
    public ArrowRenderState createRenderState() {
        return new ArrowRenderState();
    }
}
