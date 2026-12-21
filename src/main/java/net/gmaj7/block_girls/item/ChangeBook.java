package net.gmaj7.block_girls.item;

import net.gmaj7.block_girls.entity.BGEntities;
import net.gmaj7.block_girls.entity.custom.AbstractBlockGirl;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;

public class ChangeBook extends Item {
    public ChangeBook(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        EntityType<? extends AbstractBlockGirl> type = BGEntities.FLETCHING_TALE.get();
        AbstractBlockGirl entity = type.create(context.getLevel(), EntitySpawnReason.EVENT);
        if (entity != null) {
            entity.setOwner(context.getPlayer());
            BlockPos pos = context.getClickedPos();
            entity.teleportTo(pos.getX(), pos.getY() + 1, pos.getZ());
            context.getLevel().addFreshEntity(entity);
        }
        return super.useOn(context);
    }
}
