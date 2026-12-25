package net.gmaj7.block_girls.init.packets;

import net.gmaj7.block_girls.BlockGirls;
import net.gmaj7.block_girls.entity.custom.customGirls.FletchingTable;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public class FletchingTableSettingPacket implements CustomPacketPayload {
    public int entityId;
    public int button;
    public static final CustomPacketPayload.Type<FletchingTableSettingPacket> TYPE = new CustomPacketPayload.Type<>(Identifier.fromNamespaceAndPath(BlockGirls.MODID, "fletching_setting_packet"));
    public static final StreamCodec<RegistryFriendlyByteBuf, FletchingTableSettingPacket> STREAM_CODEC = CustomPacketPayload.codec(FletchingTableSettingPacket::write, FletchingTableSettingPacket::new);

    public FletchingTableSettingPacket(int entityId, int button){
        this.entityId = entityId;
        this.button = button;
    }

    public FletchingTableSettingPacket(FriendlyByteBuf buf){
        this.entityId = buf.readInt();
        this.button = buf.readInt();
    }

    public void write(FriendlyByteBuf buf){
        buf.writeInt(entityId);
        buf.writeInt(button);
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(FletchingTableSettingPacket packet, IPayloadContext context){
        context.enqueueWork(() -> {
            if(context.player().level().isClientSide()){
                Entity entity = context.player().level().getEntity(packet.entityId);
                if(entity instanceof FletchingTable) {
                    switch (packet.button){
                        case 0 -> ((FletchingTable) entity).changeFiredArrow();
                        default -> ((FletchingTable) entity).setFiredArrow(((FletchingTable) entity).getFiredArrow());
                    };
                }
            }
        });
    }
}