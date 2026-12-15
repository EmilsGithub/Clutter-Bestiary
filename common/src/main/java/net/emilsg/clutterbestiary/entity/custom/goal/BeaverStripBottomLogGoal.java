package net.emilsg.clutterbestiary.entity.custom.goal;

import net.emilsg.clutterbestiary.entity.custom.BeaverEntity;
import net.emilsg.clutterbestiary.util.ModBlockTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.ai.goal.MoveToBlockGoal;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gamerules.GameRules;

public class BeaverStripBottomLogGoal extends MoveToBlockGoal {
    private final BeaverEntity beaverEntity;
    private Block targetBlock;
    private Block strippedTargetBlock;
    private BlockState strippedTargetState;
    private static final int MAX_TRUNK_HEIGHT = 32;

    public BeaverStripBottomLogGoal(BeaverEntity beaverEntity, double speed) {
        super(beaverEntity, speed, 8);
        this.beaverEntity = beaverEntity;
    }

    @Override
    public boolean canUse() {
        return this.mob.getRandom().nextInt(100) == 0 && this.mob.level() instanceof ServerLevel serverLevel
                && serverLevel.getGameRules().get(GameRules.MOB_GRIEFING) && super.canUse();
    }

    @Override
    public double acceptedDistance() {
        return 2.0f;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.isReachedTarget()) {
            Level world = this.mob.level();


            if (targetBlock != null && strippedTargetBlock != null && strippedTargetState != null) {
                this.mob.playSound(SoundEvents.WOOD.breakSound().orElseThrow().value(), 1.0f, this.mob.getVoicePitch());
                if (world instanceof ServerLevel serverWorld && serverWorld.setBlock(blockPos, strippedTargetState, Block.UPDATE_ALL)) {
                    this.beaverEntity.onWorldLogStripped();
                }
                this.stop();
            }
        }
    }

    @Override
    protected boolean isValidTarget(LevelReader world, BlockPos pos) {
        BlockState state = world.getBlockState(pos);
        if (!isUnstrippedLog(state) || isLog(world.getBlockState(pos.below()))) return false;
        if (!isNaturalTree(world, pos)) return false;

        Identifier blockID = BuiltInRegistries.BLOCK.getKey(state.getBlock());
        Identifier strippedID = Identifier.fromNamespaceAndPath(blockID.getNamespace(), "stripped_" + blockID.getPath());
        if (!BuiltInRegistries.BLOCK.containsKey(strippedID)) return false;

        Block strippedBlock = BuiltInRegistries.BLOCK.getValue(strippedID);
        BlockState strippedState = strippedBlock.defaultBlockState();
        // Only a real stripped log or wood, not some other block that happens to share the name.
        if (!isLog(strippedState) && !strippedState.is(ModBlockTags.STRIPPED_LOGS) && !strippedState.is(ModBlockTags.STRIPPED_WOODS)) return false;

        if (state.hasProperty(RotatedPillarBlock.AXIS) && strippedState.hasProperty(RotatedPillarBlock.AXIS)) {
            strippedState = strippedState.setValue(RotatedPillarBlock.AXIS, state.getValue(RotatedPillarBlock.AXIS));
        }

        targetBlock = state.getBlock();
        strippedTargetBlock = strippedBlock;
        strippedTargetState = strippedState;
        return true;
    }

    // Only strip trees, not player-built log walls: the trunk has to end in natural (non-persistent) leaves.
    private static boolean isNaturalTree(LevelReader world, BlockPos bottom) {
        BlockPos.MutableBlockPos top = bottom.mutable();
        for (int i = 0; i < MAX_TRUNK_HEIGHT && isLog(world.getBlockState(top.above())); i++) {
            top.move(Direction.UP);
        }

        for (BlockPos pos : BlockPos.betweenClosed(top.offset(-2, -1, -2), top.offset(2, 2, 2))) {
            BlockState state = world.getBlockState(pos);
            if (state.is(BlockTags.LEAVES) && state.hasProperty(LeavesBlock.PERSISTENT) && !state.getValue(LeavesBlock.PERSISTENT)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isLog(BlockState state) {
        return state.is(BlockTags.LOGS) || state.is(ModBlockTags.NATURAL_LOGS) || state.is(ModBlockTags.NATURAL_WOODS);
    }

    private static boolean isUnstrippedLog(BlockState state) {
        return isLog(state) && !state.is(ModBlockTags.STRIPPED_LOGS) && !state.is(ModBlockTags.STRIPPED_WOODS)
                && !BuiltInRegistries.BLOCK.getKey(state.getBlock()).getPath().contains("stripped");
    }
}
