package asia.zehao.arecadelight.datagen;

import asia.zehao.arecadelight.ModItems;
import asia.zehao.arecadelight.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {

        SimpleCookingRecipeBuilder.smelting(Ingredient.of(ModItems.QING_BINLANG.get()),
                        RecipeCategory.FOOD, ModItems.BINLANG.get(), 0.35f, 200)
                .unlockedBy("has_qing_binlang", has(ModItems.QING_BINLANG.get()))
                .save(output, "binlang_smelting");

        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(ModItems.QING_BINLANG.get()),
                        RecipeCategory.FOOD, ModItems.BINLANG.get(), 0.35f, 600)
                .unlockedBy("has_qing_binlang", has(ModItems.QING_BINLANG.get()))
                .save(output, "binlang_campfire");

        SimpleCookingRecipeBuilder.smoking(Ingredient.of(ModItems.QING_BINLANG.get()),
                        RecipeCategory.FOOD, ModItems.BINLANG.get(), 0.35f, 100)
                .unlockedBy("has_qing_binlang", has(ModItems.QING_BINLANG.get()))
                .save(output, "binlang_smoking");

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, ModBlocks.DAGUO_WORKSTATION.get())
                .pattern("DD")
                .pattern("##")
                .pattern("##")
                .define('D', ModItems.DAGUO.get())
                .define('#', Items.OAK_PLANKS)
                .unlockedBy("has_daguo", has(ModItems.DAGUO.get()))
                .save(output);

        // 槟榔在工作台合成大果
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.DAGUO.get(), 1)
                .requires(ModItems.BINLANG.get())
                .unlockedBy("has_binlang", has(ModItems.BINLANG.get()))
                .save(output, "binlang_to_daguo");

        // 槟榔叶直接合成线
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.STRING)
                .requires(ModItems.BINLANG_LEAVES_ITEM.get())
                .unlockedBy("has_binlang_leaves", has(ModItems.BINLANG_LEAVES_ITEM.get()))
                .save(output, "binlang_leaves_to_string");

        // ========== 农夫乐事联动食品配方 ==========

        // 槟榔粉：9个槟榔叶
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.BINLANG_POWDER.get(), 1)
                .requires(ModItems.BINLANG_LEAVES_ITEM.get(), 9)
                .unlockedBy("has_binlang_leaves", has(ModItems.BINLANG_LEAVES_ITEM.get()))
                .save(output, "binlang_powder_from_leaves");

        // 槟榔面团：槟榔粉 + 小麦
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.BINLANG_DOUGH.get(), 1)
                .requires(ModItems.BINLANG_POWDER.get())
                .requires(Items.WHEAT)
                .unlockedBy("has_binlang_powder", has(ModItems.BINLANG_POWDER.get()))
                .save(output, "binlang_dough");

        // 生槟榔意面：槟榔面团
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.RAW_BINLANG_PASTA.get(), 1)
                .requires(ModItems.BINLANG_DOUGH.get())
                .unlockedBy("has_binlang_dough", has(ModItems.BINLANG_DOUGH.get()))
                .save(output, "raw_binlang_pasta");

        // 槟榔面包：烧烤炉烘烤槟榔面团
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(ModItems.BINLANG_DOUGH.get()),
                        RecipeCategory.FOOD, ModItems.BINLANG_BREAD.get(), 0.35f, 200)
                .unlockedBy("has_binlang_dough", has(ModItems.BINLANG_DOUGH.get()))
                .save(output, "binlang_bread_smelting");

        // 槟榔串：槟榔 + 竹子（或其他棍）
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.BINLANG_SKEWER.get(), 2)
                .requires(ModItems.BINLANG.get())
                .requires(ModItems.BINLANG.get())
                .requires(Items.STICK)
                .unlockedBy("has_binlang", has(ModItems.BINLANG.get()))
                .save(output, "binlang_skewer");

        // 槟榔饺：槟榔面团 + 任意肉
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.BINLANG_DUMPLING.get(), 1)
                .requires(ModItems.BINLANG_DOUGH.get())
                .requires(Items.PORKCHOP)
                .unlockedBy("has_binlang_dough", has(ModItems.BINLANG_DOUGH.get()))
                .save(output, "binlang_dumpling");

        // 槟榔炒饭：碗 + 小麦 + 槟榔粉
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.BINLANG_FRIED_RICE.get(), 1)
                .requires(Items.BOWL)
                .requires(Items.WHEAT)
                .requires(ModItems.BINLANG_POWDER.get())
                .unlockedBy("has_binlang_powder", has(ModItems.BINLANG_POWDER.get()))
                .save(output, "binlang_fried_rice");

        // 槟榔蔬菜卷：槟榔面团 + 胡萝卜 + 土豆
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.BINLANG_VEGGIE_ROLL.get(), 1)
                .requires(ModItems.BINLANG_DOUGH.get())
                .requires(Items.CARROT)
                .requires(Items.POTATO)
                .unlockedBy("has_binlang_dough", has(ModItems.BINLANG_DOUGH.get()))
                .save(output, "binlang_veggie_roll");

        // 奶油槟榔面包：槟榔面包 + 牛奶桶
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.CREAM_BINLANG_BREAD.get(), 1)
                .requires(ModItems.BINLANG_BREAD.get())
                .requires(Items.MILK_BUCKET)
                .unlockedBy("has_binlang_bread", has(ModItems.BINLANG_BREAD.get()))
                .save(output, "cream_binlang_bread");

        // 青果沙拉：青槟榔 + 任意蔬菜
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.QINGGUO_SALAD.get(), 1)
                .requires(ModItems.QING_BINLANG.get())
                .requires(Items.CARROT)
                .unlockedBy("has_qing_binlang", has(ModItems.QING_BINLANG.get()))
                .save(output, "qingguo_salad");

        // 槟榔寿司：槟榔 + 生鱼片 + 海藻
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.BINLANG_SUSHI.get(), 2)
                .requires(ModItems.BINLANG.get())
                .requires(Items.KELP)
                .unlockedBy("has_binlang", has(ModItems.BINLANG.get()))
                .save(output, "binlang_sushi");

        // 槟榔三明治：槟榔面包 + 任意肉 + 蔬菜
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.BINLANG_SANDWICH.get(), 1)
                .requires(ModItems.BINLANG_BREAD.get())
                .requires(Items.BEEF)
                .requires(Items.CARROT)
                .unlockedBy("has_binlang_bread", has(ModItems.BINLANG_BREAD.get()))
                .save(output, "binlang_sandwich");

        // 槟榔炒面：生槟榔意面 + 任意肉
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.BINLANG_MIXED_NOODLES.get(), 1)
                .requires(ModItems.RAW_BINLANG_PASTA.get())
                .requires(Items.CHICKEN)
                .unlockedBy("has_raw_binlang_pasta", has(ModItems.RAW_BINLANG_PASTA.get()))
                .save(output, "binlang_mixed_noodles");

        // 槟榔炒辣椒：槟榔 + 辣椒
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.STIR_FRIED_BINLANG_WITH_CHILI.get(), 1)
                .requires(ModItems.BINLANG.get())
                .requires(Items.BEETROOT)
                .unlockedBy("has_binlang", has(ModItems.BINLANG.get()))
                .save(output, "stir_fried_binlang_with_chili");

        // 炒鸡肉配槟榔：鸡肉 + 槟榔
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.STIR_FRIED_CHICKEN_WITH_BINLANG.get(), 1)
                .requires(Items.CHICKEN)
                .requires(ModItems.BINLANG_POWDER.get())
                .unlockedBy("has_binlang_powder", has(ModItems.BINLANG_POWDER.get()))
                .save(output, "stir_fried_chicken_with_binlang");
    }
}
