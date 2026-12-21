package net.gmaj7.block_girls.init;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.Block;

public record Block2GirlData(String block, String girl) {
    public static final Codec<Block2GirlData> CODEC = RecordCodecBuilder.create(blockGirlRelationInstance ->
            blockGirlRelationInstance.group(
                    Codec.STRING.fieldOf("block").forGetter(Block2GirlData::block),
                    Codec.STRING.fieldOf("girl").forGetter(Block2GirlData::girl)
            ).apply(blockGirlRelationInstance, Block2GirlData::new));
}
