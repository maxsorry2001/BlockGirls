package net.gmaj7.block_girls.init;

import net.minecraft.resources.FileToIdConverter;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;

import java.util.HashMap;
import java.util.Map;

public class BlockGirlRelationDataLoader extends SimpleJsonResourceReloadListener {
    private static final FileToIdConverter CONVERTER = FileToIdConverter.json("enhancement_data");
    private static Map<Identifier, BlockGirlRelation> dataMap = new HashMap<>();
    public BlockGirlRelationDataLoader() {
        super(BlockGirlRelation.CODEC, CONVERTER);
    }

    @Override
    protected Map<Identifier, BlockGirlRelation> prepare(ResourceManager manager, ProfilerFiller profiler) {
        Map<Identifier, BlockGirlRelation> map = super.prepare(manager, profiler);
        dataMap.putAll(map);
        return map;
    }

    @Override
    protected void apply(Object preparations, ResourceManager manager, ProfilerFiller profiler) {

    }

    public static BlockGirlRelation get(Identifier identifier){
        return dataMap.get(identifier);
    }

    public static Map<Identifier, BlockGirlRelation> getDataMap() {
        return dataMap;
    }
}
