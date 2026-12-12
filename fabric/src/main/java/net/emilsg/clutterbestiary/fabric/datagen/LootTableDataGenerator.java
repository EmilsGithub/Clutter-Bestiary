package net.emilsg.clutterbestiary.fabric.datagen;

import net.emilsg.clutterbestiary.block.ModBlocks;
import net.emilsg.clutterbestiary.block.custom.CrocodileEggBlock;
import net.emilsg.clutterbestiary.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.CopyComponentsFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.MatchBlock;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class LootTableDataGenerator extends FabricBlockLootSubProvider {

    public LootTableDataGenerator(FabricPackOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        this.dropSelf(ModBlocks.BUTTERFLY_COCOON.get());
        this.dropSelf(ModBlocks.KIWI_BIRD_EGG.get());
        this.dropSelf(ModBlocks.EMPEROR_PENGUIN_EGG.get());
        this.add(ModBlocks.CROCODILE_EGG.get(), block -> LootTable.lootTable().withPool(LootPool.lootPool()
                .when(this.hasSilkTouch())
                .setRolls(ContextIntProviders.exactly(1))
                .add(LootItem.lootTableItem(block).apply(List.of(2, 3), eggs -> SetItemCountFunction.setCount(ContextIntProviders.exactly(eggs))
                        .when(MatchBlock.blockMatches(this.blocks, block, StatePropertiesPredicate.Builder.properties().hasProperty(CrocodileEggBlock.EGGS, eggs)))))));
        this.add(ModBlocks.BUTTERFLY_IN_A_BOTTLE.get(), block -> LootTable.lootTable().withPool(this.applyExplosionCondition(block, LootPool.lootPool()
                .setRolls(ContextIntProviders.exactly(1))
                .add(LootItem.lootTableItem(ModItems.BUTTERFLY_IN_A_BOTTLE.get())
                        .apply(CopyComponentsFunction.copyComponentsFromBlockEntity(LootContextParams.BLOCK_ENTITY))))));
    }
}
