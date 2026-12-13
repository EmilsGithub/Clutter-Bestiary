package net.emilsg.clutterbestiary.entity.custom.parent;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public abstract class ParentTameableEntity extends TameableEntity {
    private static final TrackedData<Boolean> MOVING = DataTracker.registerData(ParentTameableEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
    private static final TrackedData<Boolean> IS_FLEEING = DataTracker.registerData(ParentTameableEntity.class, TrackedDataHandlerRegistry.BOOLEAN);

    protected ParentTameableEntity(EntityType<? extends TameableEntity> entityType, World world) {
        super(entityType, world);
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(MOVING, false);
        builder.add(IS_FLEEING, false);
    }

    @Nullable
    @Override
    public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
        return null;
    }

    public abstract Item getTamingItem();

    @Override
    public abstract boolean isBreedingItem(ItemStack stack);

    public boolean isFleeing() {
        return this.dataTracker.get(IS_FLEEING);
    }

    public boolean isMoving() {
        return this.dataTracker.get(MOVING);
    }

    public void setMoving(boolean moving) {
        this.dataTracker.set(MOVING, moving);
    }

    public void setIsFleeing(boolean moving) {
        this.dataTracker.set(IS_FLEEING, moving);
    }

    @Override
    public void tickMovement() {
        if (!this.getWorld().isClient) {
            Vec3d velocity = this.getVelocity();
            boolean isMoving = velocity.horizontalLengthSquared() > 1.0E-7;
            this.setMoving(isMoving);
        }
        super.tickMovement();
    }
}
