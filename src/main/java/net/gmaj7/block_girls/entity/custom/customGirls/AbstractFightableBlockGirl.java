package net.gmaj7.block_girls.entity.custom.customGirls;

import net.gmaj7.block_girls.entity.custom.customGirls.customGoal.MasterHurtByTargetGoal;
import net.gmaj7.block_girls.entity.custom.customGirls.customGoal.MasterHurtTargetGoal;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.level.Level;

public abstract class AbstractFightableBlockGirl extends AbstractBlockGirl{
    protected AbstractFightableBlockGirl(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.targetSelector.addGoal(1, new MasterHurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new MasterHurtTargetGoal(this));
        this.targetSelector.addGoal(3, new HurtByTargetGoal(this));
    }

    @Override
    public boolean canAttack(LivingEntity target) {
        LivingEntity owner = this.getOwner();
        if (owner == null) {
            return super.canAttack(target);
        }
        LivingEntity targetOwner = target instanceof OwnableEntity ownable
                ? ownable.getOwner()
                : target;
        return targetOwner != owner && super.canAttack(target);
    }
}
