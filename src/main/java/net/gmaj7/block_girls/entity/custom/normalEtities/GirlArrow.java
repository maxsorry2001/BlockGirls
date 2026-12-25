package net.gmaj7.block_girls.entity.custom.normalEtities;

import net.gmaj7.block_girls.entity.BGEntities;
import net.gmaj7.block_girls.entity.custom.customGirls.AbstractBlockGirl;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;

public class GirlArrow extends AbstractArrow {
    private boolean isFired;
    public GirlArrow(EntityType<? extends AbstractArrow> type, Level level) {
        super(type, level);
    }

    protected GirlArrow(EntityType<? extends AbstractArrow> type, double x, double y, double z, Level level, ItemStack pickupItemStack, boolean isFired) {
        super(type, x, y, z, level, pickupItemStack, null);
        this.pickup = Pickup.CREATIVE_ONLY;
        this.isFired = isFired;
    }

    public GirlArrow(Level level, LivingEntity owner, ItemStack pickupItemStack, boolean isFired) {
        super(BGEntities.GIRL_ARROW.get(), owner, level, pickupItemStack, null);
        this.pickup = Pickup.CREATIVE_ONLY;
        this.isFired = isFired;
    }

    @Override
    protected void onHitEntity(EntityHitResult hitResult) {
        Entity entity = hitResult.getEntity();
        if(!(entity instanceof LivingEntity) || !(getOwner() instanceof AbstractBlockGirl)) return;
        if(!getOwner().asLivingEntity().canAttack((LivingEntity) entity)) return;
        if(isFired) entity.igniteForSeconds(10);
        super.onHitEntity(hitResult);
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return new ItemStack(Items.ARROW);
    }
}
