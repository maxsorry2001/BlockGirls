package net.gmaj7.block_girls.entity.custom.customGirls;

import net.gmaj7.block_girls.entity.BGEntities;
import net.gmaj7.block_girls.entity.custom.customGirls.customGoal.GirlRangedAttackGoal;
import net.gmaj7.block_girls.entity.custom.normalEtities.GirlArrow;
import net.gmaj7.block_girls.init.packets.FletchingTableAttackAnimationPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.network.PacketDistributor;

public class FletchingTable extends AbstractFightableBlockGirl implements RangedAttackMob {
    public final AnimationState attackAnimationState = new AnimationState();

    public FletchingTable(EntityType<FletchingTable> type, Level level) {
        super(type, level);
    }

    public FletchingTable(Level level, LivingEntity master){
        this(level, master, master.getX(), master.getY(), master.getZ());
    }

    public FletchingTable(Level level, LivingEntity master, double x, double y, double z){
        super(BGEntities.FLETCHING_TABLE.get(), level);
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
        this.goalSelector.addGoal(5, new GirlRangedAttackGoal(this, 1.0, 20, 12F));
    }

    @Override
    public void performRangedAttack(LivingEntity target, float power) {
        AbstractArrow arrow = this.getArrow();
        double xd = target.getX() - this.getX();
        double yd = target.getY(0.3333333333333333) - arrow.getY();
        double zd = target.getZ() - this.getZ();
        double distanceToTarget = Math.sqrt(xd * xd + zd * zd);
        if (this.level() instanceof ServerLevel serverLevel) {
            Projectile.spawnProjectileUsingShoot(
                    arrow, serverLevel, new ItemStack(Items.ARROW), xd, yd + distanceToTarget * 0.2F, zd, 1.6F, 0
            );
        }
        PacketDistributor.sendToAllPlayers(new FletchingTableAttackAnimationPacket(this.getId()));
        this.playSound(SoundEvents.ARROW_SHOOT, 1.0F, 1.0F / (this.getRandom().nextFloat() * 0.4F + 0.8F));
    }

    protected AbstractArrow getArrow() {
        return new GirlArrow(level(), this, new ItemStack(Items.ARROW), null);
    }
}
