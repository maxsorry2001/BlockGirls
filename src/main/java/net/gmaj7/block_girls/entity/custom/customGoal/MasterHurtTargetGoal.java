package net.gmaj7.block_girls.entity.custom.customGoal;

import net.gmaj7.block_girls.entity.custom.AbstractBlockGirl;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;

import java.util.EnumSet;

public class MasterHurtTargetGoal extends TargetGoal {
    private final AbstractBlockGirl blockGirl;
    private LivingEntity ownerLastHurt;
    private int timestamp;

    public MasterHurtTargetGoal(AbstractBlockGirl blockGirl) {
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
            this.ownerLastHurt = owner.getLastHurtMob();
            int ts = owner.getLastHurtMobTimestamp();
            return ts != this.timestamp
                    && this.canAttack(this.ownerLastHurt, TargetingConditions.DEFAULT);
        }
    }

    @Override
    public void start() {
        this.mob.setTarget(this.ownerLastHurt);
        LivingEntity owner = this.blockGirl.getOwner();
        if (owner != null) {
            this.timestamp = owner.getLastHurtMobTimestamp();
        }

        super.start();
    }
}
