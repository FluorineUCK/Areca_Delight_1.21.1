package asia.zehao.arecadelight.compat;

import asia.zehao.arecadelight.ArecaDelight;
import asia.zehao.arecadelight.ModBlocks;
import asia.zehao.arecadelight.ModItems;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

@JeiPlugin
public class TeseLeshiJeiPlugin implements IModPlugin {

    @Override
    public ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath(ArecaDelight.MODID, "jei_plugin");
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        registration.addIngredientInfo(
                new ItemStack(ModItems.BINLANG_ZHA.get()),
                VanillaTypes.ITEM_STACK,
                Component.translatable("tooltip.arecadelight.jei.binlang_zha")
        );

        registration.addIngredientInfo(
                new ItemStack(ModItems.DAGUO_ALLOY_NUGGET.get()),
                VanillaTypes.ITEM_STACK,
                Component.translatable("tooltip.arecadelight.jei.daguo_alloy_nugget")
        );

        registration.addIngredientInfo(
                new ItemStack(ModItems.CHOUJIANG_QUAN.get()),
                VanillaTypes.ITEM_STACK,
                Component.translatable("tooltip.arecadelight.jei.choujiang_quan")
        );

        registration.addIngredientInfo(
                new ItemStack(ModItems.HIGH_LEVEL_TICKET.get()),
                VanillaTypes.ITEM_STACK,
                Component.translatable("tooltip.arecadelight.jei.high_level_ticket")
        );

        registration.addIngredientInfo(
                new ItemStack(ModItems.PROCESSED_BINLANG_ZHA.get()),
                VanillaTypes.ITEM_STACK,
                Component.translatable("tooltip.arecadelight.jei.processed_binlang_zha")
        );

        registration.addIngredientInfo(
                new ItemStack(ModItems.QING_BINLANG.get()),
                VanillaTypes.ITEM_STACK,
                Component.translatable("tooltip.arecadelight.jei.qing_binlang")
        );

        registration.addIngredientInfo(
                new ItemStack(ModItems.HE_ZHI_ZUI.get()),
                VanillaTypes.ITEM_STACK,
                Component.translatable("tooltip.arecadelight.jei.he_zhi_zui")
        );

        registration.addIngredientInfo(
                new ItemStack(ModItems.GIFT_HECHENG_10000.get()),
                VanillaTypes.ITEM_STACK,
                Component.translatable("tooltip.arecadelight.jei.gift_hecheng_10000")
        );

        registration.addIngredientInfo(
                new ItemStack(ModItems.BINLANG_APPLE.get()),
                VanillaTypes.ITEM_STACK,
                Component.translatable("tooltip.arecadelight.jei.binlang_apple")
        );

        registration.addIngredientInfo(
                new ItemStack(ModItems.ENCHANTED_BINLANG_APPLE.get()),
                VanillaTypes.ITEM_STACK,
                Component.translatable("tooltip.arecadelight.jei.binlang_apple")
        );
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        // Recipe catalysts are registered automatically by JEI for vanilla recipe types
        // Custom recipe catalysts can be added here if needed
    }
}
