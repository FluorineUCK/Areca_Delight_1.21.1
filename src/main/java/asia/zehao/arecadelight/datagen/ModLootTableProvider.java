package asia.zehao.arecadelight.datagen;

import asia.zehao.arecadelight.ModBlocks;
import asia.zehao.arecadelight.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.entries.AlternativesEntry;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public class ModLootTableProvider {
    public static LootTableProvider create(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        return new LootTableProvider(output, Set.of(), List.of(
                new LootTableProvider.SubProviderEntry(ModBlockLootTables::new, LootContextParamSets.BLOCK)
        ), lookupProvider);
    }

    private static class ModBlockLootTables extends BlockLootSubProvider {
        protected ModBlockLootTables(HolderLookup.Provider registries) {
            super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
        }

        @Override
        protected void generate() {
            this.dropSelf(ModBlocks.DAGUO_WORKSTATION.get());
            this.dropSelf(ModBlocks.DAGUO_ALLOY_BLOCK.get());
            this.dropSelf(ModBlocks.COMPRESSED_BINLANG_ZHA_FURNACE.get());
            this.dropSelf(ModBlocks.ANCIENT_ESSENCE_BLOCK.get());
            this.dropOther(ModBlocks.BINLANG_SAPLING.get(), ModItems.QING_BINLANG.get());
            this.dropSelf(ModBlocks.ANCIENT_DAGUO_SAPLING.get());
            this.dropSelf(ModBlocks.COMPRESSED_ANCIENT_ZHA_BLOCK.get());

            LootTable.Builder ancientLogDrops = LootTable.lootTable()
                    .withPool(LootPool.lootPool()
                            .setRolls(ConstantValue.exactly(1.0F))
                            .add(LootItem.lootTableItem(ModItems.BINLANG_LOG.get())))
                    .withPool(LootPool.lootPool()
                            .setRolls(ConstantValue.exactly(1.0F))
                            .when(LootItemRandomChanceCondition.randomChance(0.05F))
                            .add(LootItem.lootTableItem(ModItems.ANCIENT_ESSENCE.get())));

            this.add(ModBlocks.ANCIENT_LOG_BOTTOM.get(), ancientLogDrops);
            this.add(ModBlocks.ANCIENT_LOG_MIDDLE.get(), ancientLogDrops);
            this.add(ModBlocks.ANCIENT_LOG_FULL.get(), ancientLogDrops);

            this.add(ModBlocks.BINLANG_STAGE4_BOTTOM.get(), block -> createSingleItemTable(ModItems.BINLANG_LOG.get()));
            this.add(ModBlocks.BINLANG_STAGE4_MIDDLE.get(), block -> createSingleItemTable(ModItems.BINLANG_LOG.get()));
            this.add(ModBlocks.BINLANG_STAGE4_TOP.get(), block -> createSingleItemTable(ModItems.BINLANG_LOG.get()));

            this.add(ModBlocks.BINLANG_ZHA_COMPRESSED_BLOCK.get(), block -> LootTable.lootTable()
                    .withPool(LootPool.lootPool()
                            .setRolls(ConstantValue.exactly(1.0F))
                            .add(LootItem.lootTableItem(Items.GRAVEL)
                                    .when(LootItemRandomChanceCondition.randomChance(0.1F)))
                            .add(LootItem.lootTableItem(ModBlocks.BINLANG_ZHA_COMPRESSED_BLOCK.get())
                                    .when(LootItemRandomChanceCondition.randomChance(1.0F)))
                    )
            );

            this.add(ModBlocks.BINLANG_LEAVES.get(), block -> LootTable.lootTable()
                    .withPool(LootPool.lootPool()
                            .setRolls(ConstantValue.exactly(1.0F))
                            .add(LootItem.lootTableItem(ModItems.BINLANG_LEAVES_ITEM.get()).when(LootItemRandomChanceCondition.randomChance(0.8F))))
                    .withPool(LootPool.lootPool()
                            .setRolls(ConstantValue.exactly(1.0F))
                            .add(LootItem.lootTableItem(ModItems.QING_BINLANG.get()).when(LootItemRandomChanceCondition.randomChance(0.5F))))
                    .withPool(LootPool.lootPool()
                            .setRolls(ConstantValue.exactly(1.0F))
                            .add(LootItem.lootTableItem(Items.APPLE)
                                    .when(LootItemRandomChanceCondition.randomChance(0.02F))))
            );

            this.add(ModBlocks.ANCIENT_LEAVES.get(), block -> LootTable.lootTable()
                    .withPool(LootPool.lootPool()
                            .setRolls(ConstantValue.exactly(1.0F))
                            .add(AlternativesEntry.alternatives(
                                    LootItem.lootTableItem(ModItems.QING_BINLANG.get())
                                            .when(LootItemRandomChanceCondition.randomChance(0.5F)),
                                    LootItem.lootTableItem(ModItems.ANCIENT_DAGUO.get())
                                            .when(LootItemRandomChanceCondition.randomChance(0.4F)),
                                    LootItem.lootTableItem(ModItems.BINLANG_LEAVES_ITEM.get())
                                            .when(LootItemRandomChanceCondition.randomChance(0.5F))
                            )))
            );
        }

        @Override
        protected Iterable<Block> getKnownBlocks() {
            return ModBlocks.BLOCKS.getEntries().stream().map(DeferredHolder::get).collect(Collectors.toList());
        }
    }
}
