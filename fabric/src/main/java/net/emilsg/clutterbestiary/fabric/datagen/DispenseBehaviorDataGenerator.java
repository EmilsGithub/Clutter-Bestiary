package net.emilsg.clutterbestiary.fabric.datagen;

import net.emilsg.clutterbestiary.item.dispenser.ModDispenseBehaviors;
import net.emilsg.clutterbestiary.item.dispenser.ReleaseEchofinDispenseBehavior;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.dispenser.DropItemDispenseBehavior;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class DispenseBehaviorDataGenerator extends FabricDynamicRegistryProvider {

    public DispenseBehaviorDataGenerator(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(HolderLookup.Provider registries, Entries entries) {
        // A bucket whose Echofin can't be released is ejected whole.
        entries.add(ModDispenseBehaviors.ECHOFIN_BUCKET, List.of(ReleaseEchofinDispenseBehavior.INSTANCE, DropItemDispenseBehavior.INSTANCE));
    }

    @Override
    public String getName() {
        return "Dispense Behaviors";
    }
}
