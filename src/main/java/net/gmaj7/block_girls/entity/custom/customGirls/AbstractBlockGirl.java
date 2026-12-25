package net.gmaj7.block_girls.entity.custom.customGirls;

import net.gmaj7.block_girls.entity.custom.customGirls.customGoal.FollowMasterGoal;
import net.gmaj7.block_girls.entity.custom.customGirls.customGoal.GirlOrderedToStayGoal;
import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.pathfinder.WalkNodeEvaluator;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jspecify.annotations.Nullable;

public abstract class AbstractBlockGirl extends PathfinderMob implements OwnableEntity {
    protected @Nullable EntityReference<LivingEntity> owner;
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState uniqueAnimationState = new AnimationState();
    protected int idleAnimationTimeOut = 0;
    protected boolean isOrderToStay;
    protected static final EntityDataAccessor<Boolean> STAY_DATA = SynchedEntityData.defineId(AbstractBlockGirl.class, EntityDataSerializers.BOOLEAN);

    protected AbstractBlockGirl(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder entityData) {
        super.defineSynchedData(entityData);
        entityData.define(STAY_DATA, false);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(1, new PanicGoal(this, 1.5));

        this.goalSelector.addGoal(2, new GirlOrderedToStayGoal(this));

        this.goalSelector.addGoal(6, new FollowMasterGoal(this, 1.0F, 10.0F, 2.0F));
        this.goalSelector.addGoal(8, new WaterAvoidingRandomStrollGoal(this, 1.0));
        this.goalSelector.addGoal(10, new LookAtPlayerGoal(this, Player.class, 10.0F));
        this.goalSelector.addGoal(10, new RandomLookAroundGoal(this));
    }

    public void setOwner(@Nullable LivingEntity entity){
        this.owner = EntityReference.of(entity);
    }

    @Override
    public void tick() {
        super.tick();
        if(level().isClientSide())
            setupAnimationStates();
    }

    protected void setupAnimationStates(){
        if(this.walkAnimation.isMoving()){
            if(idleAnimationState.isStarted()){
                this.idleAnimationState.stop();
                this.idleAnimationTimeOut = 0;
            }
            return;
        }
        if(this.idleAnimationTimeOut <= 0){
            this.idleAnimationTimeOut = 40;
            this.idleAnimationState.start(this.tickCount);
        }
        else {
            --this.idleAnimationTimeOut;
        }
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        EntityReference.store(this.owner, output, "Owner");
        output.putBoolean("is_stay", isOrderToStay);
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        this.owner = EntityReference.readWithOldOwnerConversion(input, "Owner", this.level());
        this.isOrderToStay = input.getBooleanOr("is_stay", false);
        this.entityData.set(STAY_DATA, isOrderToStay);
    }

    @Override
    public @Nullable EntityReference<LivingEntity> getOwnerReference() {
        return owner;
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        if(player.isShiftKeyDown()){
            changeOrderToStay();
            return InteractionResult.SUCCESS;
        }
        uniqueAnimationState.start(tickCount);
        this.lookAt(player, 10, 10);
        for (WrappedGoal goal : this.goalSelector.getAvailableGoals()){
            if(goal.getGoal() instanceof WaterAvoidingRandomStrollGoal)
                goal.getGoal().stop();
        }
        return InteractionResult.SUCCESS;
    }

    public boolean isOrderedToStay() {
        return isOrderToStay;
    }

    public void setOrderToStay(boolean orderToStay) {
        isOrderToStay = orderToStay;
    }

    public void changeOrderToStay(){
        isOrderToStay = !isOrderToStay;
    }

    public boolean unableToMoveToOwner() {
        LivingEntity owner = this.getOwner();
        if (owner == null) return true;
        return this.isOrderedToStay()
                || this.isPassenger()
                || (this.isLeashed() && this.getLeashHolder() == owner)
                || owner.isSpectator();
    }

    public boolean shouldTryTeleportToOwner() {
        LivingEntity owner = this.getOwner();
        return owner != null && this.distanceToSqr(owner) >= 144.0;
    }

    public void tryToTeleportToOwner() {
        LivingEntity owner = this.getOwner();
        if (owner != null) {
            this.teleportToAroundBlockPos(owner.blockPosition());
        }
    }

    private void teleportToAroundBlockPos(BlockPos targetPos) {
        for (int attempt = 0; attempt < 10; attempt++) {
            int xd = this.random.nextIntBetweenInclusive(-3, 3);
            int zd = this.random.nextIntBetweenInclusive(-3, 3);
            if (Math.abs(xd) >= 2 || Math.abs(zd) >= 2) {
                int yd = this.random.nextIntBetweenInclusive(-1, 1);
                if (this.maybeTeleportTo(targetPos.getX() + xd, targetPos.getY() + yd, targetPos.getZ() + zd)) {
                    return;
                }
            }
        }
    }

    private boolean maybeTeleportTo(int x, int y, int z) {
        if (!this.canTeleportTo(new BlockPos(x, y, z))) {
            return false;
        }
        this.snapTo(x + 0.5, y, z + 0.5, this.getYRot(), this.getXRot());
        this.navigation.stop();
        return true;
    }

    private boolean canTeleportTo(BlockPos pos) {
        PathType pathType = WalkNodeEvaluator.getPathTypeStatic(this, pos);
        if (pathType != PathType.WALKABLE) return false;
        BlockState blockStateBelow = this.level().getBlockState(pos.below());
        if (blockStateBelow.getBlock() instanceof LeavesBlock) return false;
        BlockPos delta = pos.subtract(this.blockPosition());
        return this.level().noCollision(this, this.getBoundingBox().move(delta));
    }

    public void setInStayPose(boolean flag) {
        entityData.set(STAY_DATA, flag);
    }

    public boolean getInStayPose(){
        return entityData.get(STAY_DATA);
    }
}
