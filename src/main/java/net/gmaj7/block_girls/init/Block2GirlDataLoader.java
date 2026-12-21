package net.gmaj7.block_girls.init;

import net.minecraft.resources.FileToIdConverter;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Block2GirlDataLoader extends SimpleJsonResourceReloadListener {
    private static final FileToIdConverter CONVERTER = FileToIdConverter.json("block2girl");
    private static Map<Identifier, Block2GirlData> dataMap = new HashMap<>();
    private static Map<String, String> block2girl = new HashMap<>();
    public Block2GirlDataLoader() {
        super(Block2GirlData.CODEC, CONVERTER);
    }

    @Override
    protected Map<Identifier, Block2GirlData> prepare(ResourceManager manager, ProfilerFiller profiler) {
        Map<Identifier, Block2GirlData> map = super.prepare(manager, profiler);
        dataMap.putAll(map);
        for (Block2GirlData data : map.values())
            block2girl.put(data.block(), data.girl());
        return map;
    }

    @Override
    protected void apply(Object preparations, ResourceManager manager, ProfilerFiller profiler) {

    }

    public static Block2GirlData get(Identifier identifier){
        return dataMap.get(identifier);
    }

    public static Map<Identifier, Block2GirlData> getDataMap() {
        return dataMap;
    }

    public static Map<String, String> getBlock2girl(){
        return block2girl;
    }
}
