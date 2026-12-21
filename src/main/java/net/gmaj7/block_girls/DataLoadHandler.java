package net.gmaj7.block_girls;

import net.gmaj7.block_girls.init.Block2GirlDataLoader;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.AddServerReloadListenersEvent;

@EventBusSubscriber(modid = BlockGirls.MODID)
public class DataLoadHandler {
    @SubscribeEvent
    public static void addReloadListeners(AddServerReloadListenersEvent event){{
        event.addListener(Identifier.fromNamespaceAndPath(BlockGirls.MODID, "block2girl"), new Block2GirlDataLoader());
    }}
}
