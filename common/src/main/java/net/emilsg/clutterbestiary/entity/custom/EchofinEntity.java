package net.emilsg.clutterbestiary.entity.custom;

import net.emilsg.clutterbestiary.entity.custom.goal.EchofinConditionalActiveTargetGoal;
import net.emilsg.clutterbestiary.entity.custom.goal.EchofinWanderAroundGoal;
import net.emilsg.clutterbestiary.entity.custom.parent.ParentAnimalEntity;
import net.emilsg.clutterbestiary.entity.variants.EchofinVariant;
import net.emilsg.clutterbestiary.item.ModItems;
import net.emilsg.clutterbestiary.util.ModBlockTags;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.BlockState;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.AnimationState;
import net.minecraft.entity.Bucketable;
import net.minecraft.entity.EntityData;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ai.control.FlightMoveControl;
import net.minecraft.entity.ai.control.LookControl;
import net.minecraft.entity.ai.goal.EscapeDangerGoal;
import net.minecraft.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.entity.ai.pathing.BirdNavigation;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsage;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.*;
import net.minecraft.world.event.GameEvent;
import org.jetbrains.annotations.Nullable;

public class EchofinEntity extends ParentAnimalEntity {

    private static final TrackedData<BlockPos> HOME_POS = DataTracker.registerData(EchofinEntity.class, TrackedDataHandlerRegistry.BLOCK_POS);
    private static final TrackedData<String> VARIANT = DataTracker.registerData(EchofinEntity.class, TrackedDataHandlerRegistry.STRING);
    private static final TrackedData<Boolean> ABILITY_ACTIVE = DataTracker.registerData(EchofinEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
    public final AnimationState movingAnimState = new AnimationState();
    private int animationTimeout = 0;
    private int abilityTimer;


    public EchofinEntity(EntityType<? extends ParentAnimalEntity> entityType, World world) {
        super(entityType, world);
        this.moveControl = new FlightMoveControl(this, 20, true);
        this.lookControl = new EchofinLookControl(this);
        this.setPathfindingPenalty(PathNodeType.DANGER_FIRE, -1.0F);
        this.setPathfindingPenalty(PathNodeType.WATER, -1.0F);
        this.setPathfindingPenalty(PathNodeType.WATER_BORDER, 16.0F);
        this.setPathfindingPenalty(PathNodeType.COCOA, -1.0F);
        this.setPathfindingPenalty(PathNodeType.FENCE, -1.0F);
    }

    @Override
    public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
        setVariant(EchofinVariant.getRandom());
        this.setHomePos(this.getBlockPos());
        return super.initialize(world, difficulty, spawnReason, entityData);
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(HOME_POS, BlockPos.ORIGIN);
        builder.add(VARIANT, EchofinVariant.CHORUS.getId());
        builder.add(ABILITY_ACTIVE, false);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new EscapeDangerGoal(this, 1.25));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 3.0, true));
        this.goalSelector.add(2, new EchofinWanderAroundGoal(this));
        this.targetSelector.add(1, new EchofinConditionalActiveTargetGoal(this, PlayerEntity.class, false));
    }

    @Override
    public void readCustomDataFromNbt(NbtCompound nbt) {
        super.readCustomDataFromNbt(nbt);
        int i = nbt.getInt("HomePosX");
        int j = nbt.getInt("HomePosY");
        int k = nbt.getInt("HomePosZ");
        this.setHomePos(new BlockPos(i, j, k));
        this.dataTracker.set(VARIANT, nbt.getString("Variant"));
        this.setEntityAbilityTimer(nbt.getInt("AbilityTimer"));
    }

    public void writeCustomDataToNbt(NbtCompound nbt) {
        super.writeCustomDataToNbt(nbt);
        nbt.putInt("HomePosX", this.getHomePos().getX());
        nbt.putInt("HomePosY", this.getHomePos().getY());
        nbt.putInt("HomePosZ", this.getHomePos().getZ());
        nbt.putString("Variant", this.getTypeVariant());
        nbt.putInt("AbilityTimer", this.getAbilityTimerEntitiesTimer());
    }

    public void copyDataFromNbt(NbtCompound nbt) {
        Bucketable.copyDataFromNbt(this, nbt);
        if (nbt.contains("Variant")) {
            this.setVariant(EchofinVariant.fromId(nbt.getString("Variant")));
        }
        if (nbt.contains("AbilityTimer")) {
            this.setEntityAbilityTimer(nbt.getInt("AbilityTimer"));
        }
    }

    public void copyDataToStack(ItemStack stack) {
        Bucketable.copyDataToStack(this, stack);
        NbtComponent.set(DataComponentTypes.BUCKET_ENTITY_DATA, stack, nbt -> {
            nbt.putString("Variant", this.getTypeVariant());
            nbt.putInt("AbilityTimer", this.getAbilityTimerEntitiesTimer());
        });
    }

    public static DefaultAttributeContainer.Builder setAttributes() {
        return ParentAnimalEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 10D)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 1D)
                .add(EntityAttributes.GENERIC_FLYING_SPEED, 0.75f)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.15f)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 16.0f);
    }

    public static boolean isValidNaturalSpawn(EntityType<? extends AnimalEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
        return world.getBlockState(pos.down()).isIn(ModBlockTags.ECHOFINS_SPAWN_ON);
    }

    @Override
    public boolean canImmediatelyDespawn(double distanceSquared) {
        return true;
    }

    @Override
    public @Nullable PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
        return null;
    }

    public int getAbilityTimerEntitiesTimer() {
        return this.abilityTimer;
    }

    public BlockPos getHomePos() {
        return this.dataTracker.get(HOME_POS);
    }

    public void setHomePos(BlockPos pos) {
        this.dataTracker.set(HOME_POS, pos);
    }

    @Override
    public int getLimitPerChunk() {
        return 3;
    }

    public float getPathfindingFavor(BlockPos pos, WorldView world) {
        return world.getBlockState(pos).isAir() ? 10.0F : 0.0F;
    }

    public String getTypeVariant() {
        return this.dataTracker.get(VARIANT);
    }

    public EchofinVariant getVariant() {
        return EchofinVariant.fromId(this.getTypeVariant());
    }

    public void setVariant(EchofinVariant variant) {
        this.dataTracker.set(VARIANT, variant.getId());
    }

    @Override
    public boolean handleFallDamage(float fallDistance, float damageMultiplier, DamageSource damageSource) {
        return false;
    }

    public boolean hasAbility() {
        return this.dataTracker.get(ABILITY_ACTIVE);
    }

    @Override
    public ActionResult interactMob(PlayerEntity player, Hand hand) {
        ItemStack heldItem = player.getStackInHand(hand);

        if (heldItem.isOf(Items.BUCKET) && this.isAlive()) {
            EchofinVariant variant = this.getVariant();
            Item bucketItem = variant == EchofinVariant.CHORUS
                    ? ModItems.CHORUS_ECHOFIN_BUCKET.get()
                    : ModItems.LEVITATING_ECHOFIN_BUCKET.get();
            ItemStack bucketStack = new ItemStack(bucketItem);
            this.copyDataToStack(bucketStack);
            player.setStackInHand(hand, ItemUsage.exchangeStack(heldItem, player, bucketStack, false));
            this.playSound(SoundEvents.ITEM_BUCKET_FILL_FISH, 1.0f, 1.5f);

            World world = this.getWorld();
            if (player instanceof ServerPlayerEntity serverPlayer) {
                Criteria.FILLED_BUCKET.trigger(serverPlayer, bucketStack);
            }

            this.discard();
            return ActionResult.success(world.isClient);
        }
        return super.interactMob(player, hand);
    }

    @Override
    public boolean isBreedingItem(ItemStack stack) {
        return false;
    }

    @Override
    public boolean isExperienceDroppingDisabled() {
        return true;
    }

    @Override
    public boolean damage(DamageSource source, float amount) {
        boolean damaged = super.damage(source, amount);
        if (damaged) this.setEntityAbilityTimer(0);
        return damaged;
    }

    @Override
    public void onPlayerCollision(PlayerEntity player) {
        super.onPlayerCollision(player);

        World world = player.getWorld();

        if (world.isClient || player.isCreative()) return;

        if (shouldTeleportPlayers()) teleportPlayer(player, world);
        else if (shouldLevitatePlayers()) levitatePlayer(player);
    }

    @Override
    public void refreshPositionAndAngles(BlockPos pos, float yaw, float pitch) {
        this.setHomePos(pos);
        super.refreshPositionAndAngles(pos, yaw, pitch);
    }

    public void setEntityAbilityTimer(int timer) {
        this.abilityTimer = Math.max(0, Math.min(2400, timer));
        this.dataTracker.set(ABILITY_ACTIVE, this.abilityTimer >= 2400);
    }

    public boolean shouldLevitatePlayers() {
        return hasAbility() && this.getVariant() == EchofinVariant.LEVITATING;
    }

    @Override
    public boolean shouldSpawnSprintingParticles() {
        return false;
    }

    public boolean shouldTeleportPlayers() {
        return hasAbility() && this.getVariant() == EchofinVariant.CHORUS;
    }

    @Override
    public void tick() {
        super.tick();
        World world = this.getWorld();
        if (world instanceof ServerWorld) {
            setEntityAbilityTimer(getAbilityTimerEntitiesTimer() + random.nextInt(3));

            if (hasAbility() && random.nextInt(1000) == 0) {
                setEntityAbilityTimer(0);
            }
        }

        if (world.isClient) {
            this.setupAnimationStates();

            if (this.getVariant() == EchofinVariant.CHORUS && random.nextBoolean()) {
                this.getWorld().addParticle(ParticleTypes.PORTAL, true, this.getX() + random.nextDouble() / 4.0 * (double) (random.nextBoolean() ? 1 : -1), this.getY() + random.nextDouble() / 16.0 * (double) (random.nextBoolean() ? 1 : -1), this.getZ() + random.nextDouble() / 4.0 * (double) (random.nextBoolean() ? 1 : -1), (random.nextBoolean() ? 0.1 : -0.1), (random.nextBoolean() ? 0.1 : -0.1), (random.nextBoolean() ? 0.1 : -0.1));
            }
        }
    }

    protected EntityNavigation createNavigation(World world) {
        BirdNavigation birdNavigation = new BirdNavigation(this, world) {
            public boolean isValidPosition(BlockPos pos) {
                return !this.world.getBlockState(pos.down()).isAir();
            }

        };
        birdNavigation.setCanPathThroughDoors(false);
        birdNavigation.setCanSwim(false);
        birdNavigation.setCanEnterOpenDoors(true);
        return birdNavigation;
    }

    protected void fall(double heightDifference, boolean onGround, BlockState state, BlockPos landedPosition) {
    }

    @Nullable
    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ENTITY_SALMON_DEATH;
    }

    @Override
    protected @Nullable SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_SALMON_HURT;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
    }

    private void levitatePlayer(PlayerEntity player) {
        player.addStatusEffect(new StatusEffectInstance(StatusEffects.LEVITATION, 100, 2), this);
        if (random.nextBoolean()) this.setEntityAbilityTimer(0);
    }

    private void setupAnimationStates() {
        if (this.animationTimeout <= 0) {
            this.animationTimeout = 20;
            this.movingAnimState.start(this.age);
        } else {
            --this.animationTimeout;
        }
    }

    private void teleportPlayer(PlayerEntity player, World world) {
        for (int i = 0; i < 16; ++i) {
            double x = player.getX() + (player.getWorld().getRandom().nextDouble() - 0.5) * 512.0;
            double y = MathHelper.clamp(player.getY() + (double) (player.getWorld().getRandom().nextInt(16) - 8), world.getBottomY(), world.getBottomY() + ((ServerWorld) world).getLogicalHeight() - 1);
            double z = player.getZ() + (player.getWorld().getRandom().nextDouble() - 0.5) * 512.0;
            if (player.hasVehicle()) {
                player.stopRiding();
            }

            Vec3d vec3d = player.getPos();
            if (player.teleport(x, y, z, true)) {
                world.emitGameEvent(GameEvent.TELEPORT, vec3d, GameEvent.Emitter.of(player));
                this.setEntityAbilityTimer(0);
                break;
            }
        }
    }

    private static class EchofinLookControl extends LookControl {
        EchofinLookControl(MobEntity entity) {
            super(entity);
        }

        public void tick() {
            super.tick();
        }

        protected boolean shouldStayHorizontal() {
            return true;
        }
    }

}
