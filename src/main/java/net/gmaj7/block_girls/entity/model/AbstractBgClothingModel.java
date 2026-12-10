package net.gmaj7.block_girls.entity.model;

import net.gmaj7.block_girls.entity.renderState.BGRenderState;
import net.minecraft.client.model.geom.ModelPart;

public abstract class AbstractBgClothingModel extends BGBaseGirlModel{
    public AbstractBgClothingModel(ModelPart root, String uniqueSpace) {
        super(root, uniqueSpace);
    }

    @Override
    public void setupAnim(BGRenderState state) {
        super.setupAnim(state);
        this.animateClothiing(state);
    }

    private void animateClothiing(BGRenderState state) {
    }
}
