package net.gmaj7.block_girls.entity.model;

import net.gmaj7.block_girls.entity.renderState.BGRenderState;
import net.minecraft.client.model.geom.ModelPart;

public abstract class AbstractBgClothingModel<T extends BGRenderState> extends BGBaseGirlModel<T>{
    public AbstractBgClothingModel(ModelPart root, String uniqueSpace) {
        super(root, uniqueSpace);
    }
}
