package net.gmaj7.block_girls.item;

import net.gmaj7.block_girls.entity.BGEntities;
import net.gmaj7.block_girls.entity.custom.AbstractBlockGirl;
import net.gmaj7.block_girls.init.Block2GirlDataLoader;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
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
        if(context.getLevel().isClientSide()) return super.useOn(context);
        var type = EntityType.byString(Block2GirlDataLoader.getBlock2girl().get(context.getLevel().getBlockState(context.getClickedPos()).getBlock().toString()));
        if(type.isEmpty()) return super.useOn(context);
        Entity entity = type.get().create(context.getLevel(), EntitySpawnReason.EVENT);
        if(!(entity instanceof AbstractBlockGirl abstractBlockGirl)) return super.useOn(context);
        BlockPos pos = context.getClickedPos();
        context.getLevel().destroyBlock(pos, false);
        abstractBlockGirl.teleportTo(pos.getX(), pos.getY(), pos.getZ());
        abstractBlockGirl.setOwner(context.getPlayer());
        context.getLevel().addFreshEntity(abstractBlockGirl);
        return InteractionResult.CONSUME;
    }
}
