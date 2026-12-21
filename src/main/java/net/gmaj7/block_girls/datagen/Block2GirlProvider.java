package net.gmaj7.block_girls.datagen;

import com.mojang.serialization.Codec;
import net.gmaj7.block_girls.BlockGirls;
import net.gmaj7.block_girls.entity.BGEntities;
import net.gmaj7.block_girls.init.Block2GirlData;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.data.JsonCodecProvider;

import java.util.concurrent.CompletableFuture;

public class Block2GirlProvider extends JsonCodecProvider<Block2GirlData> {

    /**
     * @param output
     * @param lookupProvider

     */
    public Block2GirlProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, PackOutput.Target.DATA_PACK, "block2girl", Block2GirlData.CODEC, lookupProvider, BlockGirls.MODID);
    }

    @Override
    protected void gather() {
        register(Blocks.FLETCHING_TABLE, BGEntities.FLETCHING_TALE.get());
    }

    private void register(Block block, EntityType<?> entityType){
        Identifier identifier = Identifier.fromNamespaceAndPath(BlockGirls.MODID, BuiltInRegistries.BLOCK.getKey(block).getPath());
        Block2GirlData data = new Block2GirlData(block.toString(), EntityType.getKey(entityType).toString());
        unconditional(identifier, data);
    }
}
