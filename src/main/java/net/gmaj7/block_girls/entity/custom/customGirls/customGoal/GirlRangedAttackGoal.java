package net.gmaj7.block_girls.entity.custom.customGirls.customGoal;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.RangedAttackMob;
import org.jspecify.annotations.Nullable;

import java.util.EnumSet;

public class GirlRangedAttackGoal extends Goal {
    private final Mob mob;
    private final RangedAttackMob rangedAttackMob;
    private @Nullable LivingEntity target;
    private final double speedModifier;
    private final int attackIntervalMin;
    private final int attackIntervalMax;
    private final float attackRadius;
    private final float attackRadiusSqr;
    private int attackTime = -1;
    private int seeTime;
    private int strafingTime = -1;
    private boolean strafingClockwise;
    private boolean strafingBackwards;

    public GirlRangedAttackGoal(RangedAttackMob mob, double speedModifier,
                                int attackInterval, float attackRadius) {
        this(mob, speedModifier, attackInterval, attackInterval, attackRadius);
    }

    public GirlRangedAttackGoal(RangedAttackMob mob, double speedModifier,
                                int attackIntervalMin, int attackIntervalMax, float attackRadius) {
        if (!(mob instanceof LivingEntity)) {
            throw new IllegalArgumentException("GirlRangedAttackGoal requires Mob implements RangedAttackMob");
        }
        this.rangedAttackMob = mob;
        this.mob = (Mob) mob;
        this.speedModifier = speedModifier;
        this.attackIntervalMin = attackIntervalMin;
        this.attackIntervalMax = attackIntervalMax;
        this.attackRadius = attackRadius;
        this.attackRadiusSqr = attackRadius * attackRadius;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        LivingEntity bestTarget = this.mob.getTarget();
        if (bestTarget != null && bestTarget.isAlive()) {
            this.target = bestTarget;
            return true;
        }
        return false;
    }

    @Override
    public boolean canContinueToUse() {
        if (this.canUse()) return true;
        return this.target != null && this.target.isAlive() && !this.mob.getNavigation().isDone();
    }

    @Override
    public void stop() {
        this.target = null;
        this.seeTime = 0;
        this.attackTime = -1;
        this.strafingTime = -1;
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void tick() {
        if (this.target == null) return;

        double targetDistSqr = this.mob.distanceToSqr(this.target.getX(), this.target.getY(), this.target.getZ());
        boolean hasLineOfSight = this.mob.getSensing().hasLineOfSight(this.target);

        if (hasLineOfSight) {
            this.seeTime++;
        } else {
            this.seeTime = 0;
        }

        // === 移动策略：进入范围且可见 → 停导航 + 侧移；否则 → 导航接近 ===
        if (!(targetDistSqr > this.attackRadiusSqr) && this.seeTime >= 5) {
            this.mob.getNavigation().stop();
            this.strafingTime++;
        } else {
            this.mob.getNavigation().moveTo(this.target, this.speedModifier);
            this.strafingTime = -1;
        }

        // === 侧移方向定期随机翻转 ===
        if (this.strafingTime >= 20) {
            if (this.mob.getRandom().nextFloat() < 0.3F) {
                this.strafingClockwise = !this.strafingClockwise;
            }
            if (this.mob.getRandom().nextFloat() < 0.3F) {
                this.strafingBackwards = !this.strafingBackwards;
            }
            this.strafingTime = 0;
        }

        // === 侧移执行 + 距离自适应 + 面向目标 ===
        if (this.strafingTime > -1) {
            if (targetDistSqr > this.attackRadiusSqr * 0.75F) {
                this.strafingBackwards = false;    // 太远 → 往前走
            } else if (targetDistSqr < this.attackRadiusSqr * 0.25F) {
                this.strafingBackwards = true;     // 太近 → 往后走
            }
            this.mob.getMoveControl().strafe(
                    this.strafingBackwards ? -0.5F : 0.5F,
                    this.strafingClockwise ? 0.5F : -0.5F);
            this.mob.lookAt(this.target, 30.0F, 30.0F);
        } else {
            this.mob.getLookControl().setLookAt(this.target, 30.0F, 30.0F);
        }

        // === 射击逻辑（照搬 RangedAttackGoal） ===
        if (--this.attackTime == 0) {
            if (!hasLineOfSight) return;
            float dist = (float) Math.sqrt(targetDistSqr) / this.attackRadius;
            float power = Mth.clamp(dist, 0.1F, 1.0F);
            this.rangedAttackMob.performRangedAttack(this.target, power);
            this.attackTime = Mth.floor(dist * (this.attackIntervalMax - this.attackIntervalMin)
                    + this.attackIntervalMin);
        } else if (this.attackTime < 0) {
            this.attackTime = Mth.floor(Mth.lerp(
                    Math.sqrt(targetDistSqr) / this.attackRadius,
                    this.attackIntervalMin,
                    this.attackIntervalMax));
        }
    }
}