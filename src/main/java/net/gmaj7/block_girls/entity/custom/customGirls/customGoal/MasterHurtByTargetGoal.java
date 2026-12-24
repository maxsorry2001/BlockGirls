package net.gmaj7.block_girls.entity.custom.customGirls.customGoal;

import net.gmaj7.block_girls.entity.custom.customGirls.AbstractBlockGirl;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;

import java.util.EnumSet;

public class MasterHurtByTargetGoal extends TargetGoal {
    private final AbstractBlockGirl blockGirl;
    private LivingEntity ownerLastHurtBy;
    private int timestamp;

    public MasterHurtByTargetGoal(AbstractBlockGirl blockGirl) {
        super(blockGirl, false);
        this.blockGirl = blockGirl;
        this.setFlags(EnumSet.of(Goal.Flag.TARGET));
    }

    @Override
    public boolean canUse() {
        LivingEntity owner = this.blockGirl.getOwner();
        if (owner == null) {
            return false;
        } else {
            LivingEntity entity = owner.getLastHurtByMob();
            if(entity == null) return false;
            if(!this.blockGirl.canAttack(entity)) return false;
            this.ownerLastHurtBy = entity;
            int ts = owner.getLastHurtByMobTimestamp();
            return ts != this.timestamp
                    && this.canAttack(this.ownerLastHurtBy, TargetingConditions.DEFAULT);
        }
    }

    @Override
    public void start() {
        this.mob.setTarget(this.ownerLastHurtBy);
        LivingEntity owner = this.blockGirl.getOwner();
        if (owner != null) {
            this.timestamp = owner.getLastHurtByMobTimestamp();
        }

        super.start();
    }
}
