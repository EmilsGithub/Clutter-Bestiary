package net.emilsg.clutterbestiary.fabric.datagen;

import net.emilsg.clutterbestiary.block.ModBlocks;
import net.emilsg.clutterbestiary.block.custom.CrocodileEggBlock;
import net.emilsg.clutterbestiary.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.condition.BlockStatePropertyLootCondition;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.function.CopyComponentsLootFunction;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.predicate.StatePredicate;
import net.minecraft.registry.RegistryWrapper;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class LootTableDataGenerator extends FabricBlockLootTableProvider {

    public LootTableDataGenerator(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        this.addDrop(ModBlocks.BUTTERFLY_COCOON.get());
        this.addDrop(ModBlocks.KIWI_BIRD_EGG.get());
        this.addDrop(ModBlocks.EMPEROR_PENGUIN_EGG.get());
        this.addDrop(ModBlocks.CROCODILE_EGG.get(), block -> LootTable.builder().pool(LootPool.builder()
                .conditionally(this.createSilkTouchCondition())
                .rolls(ConstantLootNumberProvider.create(1.0F))
                .with(ItemEntry.builder(block).apply(List.of(2, 3), eggs -> SetCountLootFunction.builder(ConstantLootNumberProvider.create(eggs))
                        .conditionally(BlockStatePropertyLootCondition.builder(block).properties(StatePredicate.Builder.create().exactMatch(CrocodileEggBlock.EGGS, eggs)))))));
        this.addDrop(ModBlocks.BUTTERFLY_IN_A_BOTTLE.get(), block -> LootTable.builder().pool(this.addSurvivesExplosionCondition(block, LootPool.builder()
                .rolls(ConstantLootNumberProvider.create(1.0F))
                .with(ItemEntry.builder(ModItems.BUTTERFLY_IN_A_BOTTLE.get())
                        .apply(CopyComponentsLootFunction.builder(CopyComponentsLootFunction.Source.BLOCK_ENTITY))))));
    }
}
