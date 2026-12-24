package net.gmaj7.block_girls.entity.custom.normalEtities;

import net.gmaj7.block_girls.entity.BGEntities;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import org.jspecify.annotations.Nullable;

public class GirlArrow extends AbstractArrow {
    public GirlArrow(EntityType<? extends AbstractArrow> type, Level level) {
        super(type, level);
    }

    protected GirlArrow(EntityType<? extends AbstractArrow> type, double x, double y, double z, Level level, ItemStack pickupItemStack, @Nullable ItemStack firedFromWeapon) {
        super(type, x, y, z, level, pickupItemStack, firedFromWeapon);
        this.pickup = Pickup.CREATIVE_ONLY;
    }

    public GirlArrow(Level level, LivingEntity owner, ItemStack pickupItemStack, @Nullable ItemStack firedFromWeapon) {
        super(BGEntities.GIRL_ARROW.get(), owner, level, pickupItemStack, firedFromWeapon);
        this.pickup = Pickup.CREATIVE_ONLY;
    }

    @Override
    protected void onHitEntity(EntityHitResult hitResult) {
        Entity entity = hitResult.getEntity();
        if(!(entity instanceof LivingEntity)) return;
        if(!getOwner().asLivingEntity().canAttack((LivingEntity) entity)) return;
        super.onHitEntity(hitResult);
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return new ItemStack(Items.ARROW);
    }
}
