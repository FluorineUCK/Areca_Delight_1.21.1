package asia.zehao.arecadelight.datagen;

import asia.zehao.arecadelight.ModBlocks;
import asia.zehao.arecadelight.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.AlternativesEntry;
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
        return new LootTableProvider(
                output,
                Set.of(),
                List.of(new LootTableProvider.SubProviderEntry(ModBlockLootTables::new, LootContextParamSets.BLOCK)),
                lookupProvider
        );
    }

    private static class ModBlockLootTables extends BlockLootSubProvider {

        protected ModBlockLootTables(HolderLookup.Provider registries) {
            super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
        }

        @Override
        protected void generate() {
            // ========== 1. 直接掉落自身的方块 ==========
            dropSelfBlocks();

            // ========== 2. 特殊掉落（树苗掉果实） ==========
            dropOther(ModBlocks.BINLANG_SAPLING.get(), ModItems.QING_BINLANG.get());
            dropOther(ModBlocks.NETHER_BINLANG_SAPLING.get(), ModItems.NETHER_RED_FRUIT.get());

            // ========== 3. 原木类方块（主世界远古版） ==========
            LootTable.Builder ancientLogTable = createSimpleLogDrops(ModItems.BINLANG_LOG.get(), ModItems.ANCIENT_ESSENCE.get(), 0.05F);
            add(ModBlocks.ANCIENT_LOG_BOTTOM.get(), ancientLogTable);
            add(ModBlocks.ANCIENT_LOG_MIDDLE.get(), ancientLogTable);
            add(ModBlocks.ANCIENT_LOG_FULL.get(), ancientLogTable);

            // ========== 4. 原木类方块（下界版） ==========
            LootTable.Builder netherStemTable = createSimpleLogDrops(ModItems.BINLANG_LOG.get(), ModItems.NETHER_ESSENCE.get(), 0.05F);
            add(ModBlocks.NETHER_BINLANG_STEM_BOTTOM.get(), netherStemTable);
            add(ModBlocks.NETHER_BINLANG_STEM_MIDDLE.get(), netherStemTable);

            // ========== 5. 槟榔作物（4阶段）掉落原木 ==========
            add(ModBlocks.BINLANG_STAGE4_BOTTOM.get(), block -> createSingleItemTable(ModItems.BINLANG_LOG.get()));
            add(ModBlocks.BINLANG_STAGE4_MIDDLE.get(), block -> createSingleItemTable(ModItems.BINLANG_LOG.get()));
            add(ModBlocks.BINLANG_STAGE4_TOP.get(), block -> createSingleItemTable(ModItems.BINLANG_LOG.get()));

            // ========== 6. 压缩渣块（槟榔渣带概率沙砾） ==========
            add(ModBlocks.BINLANG_ZHA_COMPRESSED_BLOCK.get(), block -> LootTable.lootTable()
                    .withPool(LootPool.lootPool()
                            .setRolls(ConstantValue.exactly(1.0F))
                            .add(LootItem.lootTableItem(Items.GRAVEL)
                                    .when(LootItemRandomChanceCondition.randomChance(0.1F)))
                            .add(LootItem.lootTableItem(ModBlocks.BINLANG_ZHA_COMPRESSED_BLOCK.get())
                                    .when(LootItemRandomChanceCondition.randomChance(1.0F)))));

            // ========== 7. 树叶类（主世界槟榔树叶） ==========
            add(ModBlocks.BINLANG_LEAVES.get(), block -> LootTable.lootTable()
                    .withPool(LootPool.lootPool()
                            .setRolls(ConstantValue.exactly(1.0F))
                            .add(LootItem.lootTableItem(ModItems.BINLANG_LEAVES_ITEM.get())
                                    .when(LootItemRandomChanceCondition.randomChance(0.8F))))
                    .withPool(LootPool.lootPool()
                            .setRolls(ConstantValue.exactly(1.0F))
                            .add(LootItem.lootTableItem(ModItems.QING_BINLANG.get())
                                    .when(LootItemRandomChanceCondition.randomChance(0.5F))))
                    .withPool(LootPool.lootPool()
                            .setRolls(ConstantValue.exactly(1.0F))
                            .add(LootItem.lootTableItem(Items.APPLE)
                                    .when(LootItemRandomChanceCondition.randomChance(0.02F)))));

            // ========== 8. 树叶类（主世界远古树叶，使用 AlternativesEntry） ==========
            add(ModBlocks.ANCIENT_LEAVES.get(), block -> createLeafAlternativesDrops(
                    new Item[]{ModItems.QING_BINLANG.get(), ModItems.ANCIENT_DAGUO.get(), ModItems.BINLANG_LEAVES_ITEM.get()},
                    new float[]{0.5F, 0.4F, 0.5F}
            ));


        }

        // ==================== 辅助方法（整理代码，消除重复） ====================


        private LootTable.Builder createSimpleLogDrops(Item mainDrop, Item extraDrop, float extraChance) {
            return LootTable.lootTable()
                    .withPool(LootPool.lootPool()
                            .setRolls(ConstantValue.exactly(1.0F))
                            .add(LootItem.lootTableItem(mainDrop)))
                    .withPool(LootPool.lootPool()
                            .setRolls(ConstantValue.exactly(1.0F))
                            .when(LootItemRandomChanceCondition.randomChance(extraChance))
                            .add(LootItem.lootTableItem(extraDrop)));
        }


        private LootTable.Builder createLeafAlternativesDrops(Item[] items, float[] chances) {
            if (items.length != chances.length) {
                throw new IllegalArgumentException("Items and chances arrays must have same length");
            }
            AlternativesEntry.Builder alternatives = AlternativesEntry.alternatives();
            for (int i = 0; i < items.length; i++) {
                alternatives.then(LootItem.lootTableItem(items[i])
                        .when(LootItemRandomChanceCondition.randomChance(chances[i])));
            }
            return LootTable.lootTable()
                    .withPool(LootPool.lootPool()
                            .setRolls(ConstantValue.exactly(1.0F))
                            .add(alternatives));
        }


        private void dropSelfBlocks() {
            dropSelf(ModBlocks.DAGUO_WORKSTATION.get());
            dropSelf(ModBlocks.DAGUO_ALLOY_BLOCK.get());
            dropSelf(ModBlocks.COMPRESSED_BINLANG_ZHA_FURNACE.get());
            dropSelf(ModBlocks.ANCIENT_ESSENCE_BLOCK.get());
            dropSelf(ModBlocks.ANCIENT_DAGUO_SAPLING.get());
            dropSelf(ModBlocks.COMPRESSED_ANCIENT_ZHA_BLOCK.get());

            // 下界版新增方块（假设已在 ModBlocks 中定义）
            dropSelf(ModBlocks.NETHER_ESSENCE_BLOCK.get());
            dropSelf(ModBlocks.COMPRESSED_NETHER_BINLANG_ZHA_BLOCK.get());
            dropSelf(ModBlocks.NETHER_BINLANG_SAPLING.get());
        }

        @Override
        protected Iterable<Block> getKnownBlocks() {
            return ModBlocks.BLOCKS.getEntries().stream()
                    .map(DeferredHolder::get)
                    .collect(Collectors.toList());
        }
    }
}