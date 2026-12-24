package net.gmaj7.block_girls.entity.custom.customGirls.customGoal;

import net.gmaj7.block_girls.entity.custom.customGirls.AbstractBlockGirl;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.pathfinder.PathType;
import org.jspecify.annotations.Nullable;

import java.util.EnumSet;

public class FollowMasterGoal extends Goal {
    private final AbstractBlockGirl blockGirl;
    private @Nullable LivingEntity owner;
    private final double speedModifier;
    private final PathNavigation navigation;
    private int timeToRecalcPath;
    private final float stopDistance;
    private final float startDistance;
    private float oldWaterCost;

    public FollowMasterGoal(AbstractBlockGirl blockGirl, double speedModifier, float startDistance, float stopDistance) {
        this.blockGirl = blockGirl;
        this.speedModifier = speedModifier;
        this.navigation = blockGirl.getNavigation();
        this.startDistance = startDistance;
        this.stopDistance = stopDistance;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
        if (!(blockGirl.getNavigation() instanceof GroundPathNavigation)
                && !(blockGirl.getNavigation() instanceof FlyingPathNavigation)) {
            throw new IllegalArgumentException("Unsupported mob type for FollowMasterGoal");
        }
    }

    @Override
    public boolean canUse() {
        LivingEntity owner = this.blockGirl.getOwner();
        if (owner == null) {
            return false;
        } else if (this.blockGirl.unableToMoveToOwner()) {
            return false;
        } else if (this.blockGirl.distanceToSqr(owner) < this.startDistance * this.startDistance) {
            return false;
        } else {
            this.owner = owner;
            return true;
        }
    }

    @Override
    public boolean canContinueToUse() {
        if (this.navigation.isDone()) {
            return false;
        } else {
            return this.blockGirl.unableToMoveToOwner()
                    ? false
                    : !(this.blockGirl.distanceToSqr(this.owner) <= this.stopDistance * this.stopDistance);
        }
    }

    @Override
    public void start() {
        this.timeToRecalcPath = 0;
        this.oldWaterCost = this.blockGirl.getPathfindingMalus(PathType.WATER);
        this.blockGirl.setPathfindingMalus(PathType.WATER, 0.0F);
    }

    @Override
    public void stop() {
        this.owner = null;
        this.navigation.stop();
        this.blockGirl.setPathfindingMalus(PathType.WATER, this.oldWaterCost);
    }

    @Override
    public void tick() {
        boolean ownerFarAway = this.blockGirl.shouldTryTeleportToOwner();
        if (!ownerFarAway) {
            this.blockGirl.getLookControl().setLookAt(this.owner, 10.0F, this.blockGirl.getMaxHeadXRot());
        }

        if (--this.timeToRecalcPath <= 0) {
            this.timeToRecalcPath = this.adjustedTickDelay(10);
            if (ownerFarAway) {
                this.blockGirl.tryToTeleportToOwner();
            } else {
                this.navigation.moveTo(this.owner, this.speedModifier);
            }
        }
    }
}
