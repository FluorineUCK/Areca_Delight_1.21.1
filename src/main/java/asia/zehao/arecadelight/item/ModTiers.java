package asia.zehao.arecadelight.item;

import asia.zehao.arecadelight.ModItems;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.tags.TagKey;

public class ModTiers {
    public static final Tier COMPRESSED_BINLANG = new Tier() {
        @Override public int getUses() { return 500; }
        @Override public float getSpeed() { return 6.0F; }
        @Override public float getAttackDamageBonus() { return 2.0F; }
        @Override public TagKey<Block> getIncorrectBlocksForDrops() { return BlockTags.NEEDS_STONE_TOOL; }
        @Override public int getEnchantmentValue() { return 14; }
        @Override public Ingredient getRepairIngredient() { return Ingredient.of(ModItems.YASUO_DAGUO.get()); }
    };

    public static final Tier DAGUO_ALLOY = new Tier() {
        @Override public int getUses() { return 1500; }
        @Override public float getSpeed() { return 8.0F; }
        @Override public float getAttackDamageBonus() { return 3.0F; }
        @Override public TagKey<Block> getIncorrectBlocksForDrops() { return BlockTags.NEEDS_IRON_TOOL; }
        @Override public int getEnchantmentValue() { return 15; }
        @Override public Ingredient getRepairIngredient() { return Ingredient.of(ModItems.DAGUO_ALLOY_INGOT.get()); }
    };

    public static final Tier ANCIENT_ESSENCE = new Tier() {
        @Override public int getUses() { return 2500; }
        @Override public float getSpeed() { return 10.0F; }
        @Override public float getAttackDamageBonus() { return 4.0F; }
        @Override public TagKey<Block> getIncorrectBlocksForDrops() { return BlockTags.NEEDS_DIAMOND_TOOL; }
        @Override public int getEnchantmentValue() { return 25; }
        @Override public Ingredient getRepairIngredient() { return Ingredient.of(ModItems.ANCIENT_ESSENCE_INGOT.get()); }
    };

    public static final Tier NETHER_BLAZING = new Tier() {
        @Override public int getUses() { return 3000; }
        @Override public float getSpeed() { return 11.0F; }
        @Override public float getAttackDamageBonus() { return 6.0F; }
        @Override public TagKey<Block> getIncorrectBlocksForDrops() { return BlockTags.NEEDS_DIAMOND_TOOL; }
        @Override public int getEnchantmentValue() { return 25; }
        @Override public Ingredient getRepairIngredient() { return Ingredient.of(ModItems.NETHER_ESSENCE_INGOT.get()); }
    };
}
