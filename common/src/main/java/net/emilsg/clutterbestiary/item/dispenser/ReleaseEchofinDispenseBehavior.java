package net.emilsg.clutterbestiary.item.dispenser;

import com.mojang.serialization.MapCodec;
import net.emilsg.clutterbestiary.item.custom.EchofinBucketItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.DispenserBlock;

/**
 * Releases the Echofin in front of the dispenser. The bucket holds no water, so it only needs a space with no collision.
 * The bucket is only emptied once the Echofin is in the world; otherwise the next behavior (dropping it) runs.
 */
public class ReleaseEchofinDispenseBehavior implements DispenseBehavior {
    public static final ReleaseEchofinDispenseBehavior INSTANCE = new ReleaseEchofinDispenseBehavior();
    public static final MapCodec<ReleaseEchofinDispenseBehavior> MAP_CODEC = MapCodec.unit(INSTANCE);

    private ReleaseEchofinDispenseBehavior() {
    }

    @Override
    public DispenseResult execute(BlockSource source, ItemStack dispensed) {
        if (!(dispensed.getItem() instanceof EchofinBucketItem bucket)) return DispenseResult.failure();

        ServerLevel level = source.level();
        BlockPos pos = source.pos().relative(source.state().getValue(DispenserBlock.FACING));
        if (!level.getBlockState(pos).getCollisionShape(level, pos).isEmpty()) return DispenseResult.failure();
        if (!bucket.releaseEchofin(level, dispensed, null, pos)) return DispenseResult.failure();

        return DispenseBehavior.consumeWithRemainder(source, dispensed, new ItemStack(Items.BUCKET));
    }

    @Override
    public MapCodec<ReleaseEchofinDispenseBehavior> codec() {
        return MAP_CODEC;
    }
}
