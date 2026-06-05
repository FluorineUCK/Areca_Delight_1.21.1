package asia.zehao.arecadelight.compat;

import asia.zehao.arecadelight.ArecaDelight;
import asia.zehao.arecadelight.ModBlocks;
import asia.zehao.arecadelight.ModItems;
// JEI 依赖需要手动下载并放到 libs 目录
// 下载: https://cdn.modrinth.com/data/ukvjsWnw/versions/21.3.4/jei-1.21.1-neoforge-21.3.4.564.jar
// 然后取消下面的注释并更新 build.gradle

/*
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.registration.ISubtypeRegistration;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;

@JeiPlugin
public class ArecaDelightJeiPlugin implements IModPlugin {

    @Override
    public ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath(ArecaDelight.MODID, "jei_plugin");
    }

    @Override
    public void registerSubtypes(ISubtypeRegistration registration) {}

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        registration.addIngredientInfo(
                new ItemStack(ModItems.BINLANG_ZHA.get()),
                VanillaTypes.ITEM_STACK,
                Component.translatable("tooltip.arecadelight.jei.binlang_zha_short")
        );
        registration.addIngredientInfo(
                new ItemStack(ModItems.QING_BINLANG.get()),
                VanillaTypes.ITEM_STACK,
                Component.translatable("tooltip.arecadelight.jei.qing_binlang_short")
        );
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalyst(new ItemStack(Blocks.CRAFTING_TABLE), RecipeTypes.CRAFTING);
        registration.addRecipeCatalyst(new ItemStack(Blocks.FURNACE), RecipeTypes.SMELTING);
        registration.addRecipeCatalyst(new ItemStack(Blocks.SMOKER), RecipeTypes.SMOKING);
        registration.addRecipeCatalyst(new ItemStack(Blocks.CAMPFIRE), RecipeTypes.CAMPFIRE_COOKING);
        registration.addRecipeCatalyst(new ItemStack(Blocks.BLAST_FURNACE), RecipeTypes.BLASTING);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.DAGUO_WORKSTATION.get()), RecipeTypes.CRAFTING);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.COMPRESSED_BINLANG_ZHA_FURNACE.get()), RecipeTypes.SMELTING);
    }
}
*/

public class ArecaDelightJeiPlugin {
    // JEI 插件已准备就绪
    // 请下载 JEI 后取消上面的注释
}
