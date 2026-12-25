package net.gmaj7.block_girls.entity.custom.customGirls.customGoal;

import net.gmaj7.block_girls.entity.custom.customGirls.AbstractBlockGirl;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;

import java.util.EnumSet;

public class GirlOrderedToStayGoal extends Goal {
    private final AbstractBlockGirl girl;

    public GirlOrderedToStayGoal(AbstractBlockGirl girl) {
        this.girl = girl;
        this.setFlags(EnumSet.of(Goal.Flag.JUMP, Goal.Flag.MOVE));
    }

    @Override
    public boolean canContinueToUse() {
        return this.girl.isOrderedToStay();
    }

    @Override
    public boolean canUse() {
        boolean orderedToSit = this.girl.isOrderedToStay();
        if (!orderedToSit) {
            return false;
        } else if (this.girl.isInWater()) {
            return false;
        } else if (!this.girl.onGround()) {
            return false;
        } else {
            LivingEntity owner = this.girl.getOwner();
            if (owner == null || owner.level() != this.girl.level()) {
                return true;
            } else {
                return this.girl.distanceToSqr(owner) < 144.0 && owner.getLastHurtByMob() != null ? false : orderedToSit;
            }
        }
    }

    @Override
    public void start() {
        this.girl.getNavigation().stop();
        this.girl.setInStayPose(true);
    }

    @Override
    public void stop() {
        this.girl.setInStayPose(false);
    }
}