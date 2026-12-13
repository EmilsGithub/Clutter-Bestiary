package net.emilsg.clutterbestiary.item.dispenser;

import com.mojang.serialization.MapCodec;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.emilsg.clutterbestiary.ClutterBestiary;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;

import java.util.List;

public final class ModDispenseBehaviors {
    private static final DeferredRegister<MapCodec<? extends DispenseBehavior>> TYPES = DeferredRegister.create(ClutterBestiary.MOD_ID, Registries.DISPENSE_BEHAVIOR_TYPE);

    public static final RegistrySupplier<MapCodec<ReleaseEchofinDispenseBehavior>> RELEASE_ECHOFIN = TYPES.register("release_echofin", () -> ReleaseEchofinDispenseBehavior.MAP_CODEC);

    public static final ResourceKey<List<DispenseBehavior>> ECHOFIN_BUCKET = ResourceKey.create(Registries.DISPENSE_BEHAVIOR, Identifier.fromNamespaceAndPath(ClutterBestiary.MOD_ID, "echofin_bucket"));

    public static void register() {
        TYPES.register();
    }
}
