package net.gmaj7.block_girls.init;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.gmaj7.block_girls.entity.custom.AbstractBlockGirl;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.Block;

public record BlockGirlRelation(Block block, EntityType<?> girl) {
    public static final Codec<BlockGirlRelation> CODEC = RecordCodecBuilder.create(blockGirlRelationInstance ->
            blockGirlRelationInstance.group(
                    Block.CODEC.fieldOf("block").forGetter(BlockGirlRelation::block),
                    EntityType.CODEC.fieldOf("girl").forGetter(BlockGirlRelation::girl)
            ).apply(blockGirlRelationInstance, BlockGirlRelation::new));
}
