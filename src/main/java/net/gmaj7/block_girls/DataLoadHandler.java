package net.gmaj7.block_girls;

import net.gmaj7.block_girls.init.Block2GirlDataLoader;
import net.gmaj7.block_girls.init.packets.FletchingTableAttackAnimationPacket;
import net.gmaj7.block_girls.init.packets.FletchingTableSettingPacket;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.AddServerReloadListenersEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = BlockGirls.MODID)
public class DataLoadHandler {
    @SubscribeEvent
    public static void addReloadListeners(AddServerReloadListenersEvent event){{
        event.addListener(Identifier.fromNamespaceAndPath(BlockGirls.MODID, "block2girl"), new Block2GirlDataLoader());
    }}

    @SubscribeEvent
    public static void payloadRegister(final RegisterPayloadHandlersEvent event){
        final PayloadRegistrar payloadRegistrar = event.registrar(BlockGirls.MODID).versioned("1.0.0").optional();

        payloadRegistrar.playToClient(FletchingTableAttackAnimationPacket.TYPE, FletchingTableAttackAnimationPacket.STREAM_CODEC, FletchingTableAttackAnimationPacket::handle);

        payloadRegistrar.playToServer(FletchingTableSettingPacket.TYPE, FletchingTableSettingPacket.STREAM_CODEC, FletchingTableSettingPacket::handle);
    }
}
