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

public class FletchingTableAttackAnimationPacket implements CustomPacketPayload {
    public int entityId;
    public static final CustomPacketPayload.Type<FletchingTableAttackAnimationPacket> TYPE = new CustomPacketPayload.Type<>(Identifier.fromNamespaceAndPath(BlockGirls.MODID, "cast_tick"));
    public static final StreamCodec<RegistryFriendlyByteBuf, FletchingTableAttackAnimationPacket> STREAM_CODEC = CustomPacketPayload.codec(FletchingTableAttackAnimationPacket::write, FletchingTableAttackAnimationPacket::new);

    public FletchingTableAttackAnimationPacket(int entityId){
        this.entityId = entityId;
    }

    public FletchingTableAttackAnimationPacket(FriendlyByteBuf buf){
        this.entityId = buf.readInt();
    }

    public void write(FriendlyByteBuf buf){
        buf.writeInt(entityId);
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(FletchingTableAttackAnimationPacket packet, IPayloadContext context){
        context.enqueueWork(() -> {
            if(context.player().level().isClientSide()){
                Entity entity = context.player().level().getEntity(packet.entityId);
                if(entity instanceof FletchingTable) {
                    ((FletchingTable) entity).attackAnimationState.start(entity.tickCount);
                }
            }
        });
    }
}
