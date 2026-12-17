package net.gmaj7.block_girls.entity.custom;

import net.gmaj7.block_girls.entity.custom.customGoal.MasterHurtByTargetGoal;
import net.gmaj7.block_girls.entity.custom.customGoal.MasterHurtTargetGoal;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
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
    }
}
