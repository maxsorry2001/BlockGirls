package net.gmaj7.block_girls.entity.custom;

import net.gmaj7.block_girls.entity.BGEntities;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.RangedBowAttackGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

public class FletchingTable extends AbstractFightableBlockGirl implements RangedAttackMob {

    private final RangedBowAttackGoal<FletchingTable> bowGoal = new RangedBowAttackGoal<>(this, 1.0, 5, 15.0F);

    protected FletchingTable(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        reassessWeaponGoal();
    }

    public FletchingTable(Level level, LivingEntity master){
        this(level, master, master.getX(), master.getY(), master.getZ());
    }

    public FletchingTable(Level level, LivingEntity master, double x, double y, double z){
        super(BGEntities.FLETCHING_TALE.get(), level);
        this.setOwner(master);
        this.teleportRelative(x, y, z);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 40D)
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.ATTACK_DAMAGE, 2F);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
    }

    public void reassessWeaponGoal() {
        if (this.level() != null && !this.level().isClientSide()) {
            this.goalSelector.removeGoal(this.bowGoal);
            ItemStack itemstack = this.getItemInHand(ProjectileUtil.getWeaponHoldingHand(this, item -> item instanceof net.minecraft.world.item.BowItem));
            if (!(itemstack.getItem() instanceof net.minecraft.world.item.BowItem)) {
                this.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.BOW));
            }
            this.goalSelector.addGoal(4, this.bowGoal);
        }
    }

    @Override
    public void performRangedAttack(LivingEntity target, float power) {
        ItemStack bowItem = this.getItemInHand(ProjectileUtil.getWeaponHoldingHand(this, item -> item instanceof net.minecraft.world.item.BowItem));
        ItemStack projectile = this.getProjectile(bowItem);
        AbstractArrow arrow = this.getArrow(power, bowItem);
        if (bowItem.getItem() instanceof net.minecraft.world.item.ProjectileWeaponItem weaponItem)
            arrow = weaponItem.customArrow(arrow, projectile, bowItem);
        double xd = target.getX() - this.getX();
        double yd = target.getY(0.3333333333333333) - arrow.getY();
        double zd = target.getZ() - this.getZ();
        double distanceToTarget = Math.sqrt(xd * xd + zd * zd);
        if (this.level() instanceof ServerLevel serverLevel) {
            Projectile.spawnProjectileUsingShoot(
                    arrow, serverLevel, projectile, xd, yd + distanceToTarget * 0.2F, zd, 1.6F, 14 - serverLevel.getDifficulty().getId() * 4
            );
        }

        this.playSound(SoundEvents.SKELETON_SHOOT, 1.0F, 1.0F / (this.getRandom().nextFloat() * 0.4F + 0.8F));
    }

    protected AbstractArrow getArrow(float power, @Nullable ItemStack firingWeapon) {
        return new Arrow(level(), this, new ItemStack(Items.ARROW), firingWeapon);
    }
}
