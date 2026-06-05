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
                Component.literal("这是劈开槟榔后的残渣。通过机械动力冲压和漂洗，可以提取出珍贵的大果合金。")
        );

        registration.addIngredientInfo(
                new ItemStack(ModItems.DAGUO_ALLOY_NUGGET.get()),
                VanillaTypes.ITEM_STACK,
                Component.literal("极其罕见的大果精华，主要通过清洗加工后的槟榔渣和粉碎高级散装大果获得。")
        );

        registration.addIngredientInfo(
                new ItemStack(ModItems.CHOUJIANG_QUAN.get()),
                VanillaTypes.ITEM_STACK,
                Component.literal("可以从精品大果，合成天下，枸己槟榔，成天下200果等低等果中获得，有概率抽到各种矿物和绿宝石。")
        );

        registration.addIngredientInfo(
                new ItemStack(ModItems.HIGH_LEVEL_TICKET.get()),
                VanillaTypes.ITEM_STACK,
                Component.literal("可以从合成天下1000果，至尊天下5000果，合之最10000果等高级果中获得，有概率抽到隐藏奖和很多绿宝石。")
        );

        registration.addIngredientInfo(
                new ItemStack(ModItems.PROCESSED_BINLANG_ZHA.get()),
                VanillaTypes.ITEM_STACK,
                Component.literal("通过动力冲压机冲压槟榔渣获得，虽然听起来很离谱，但是确实能从他身上的灰尘洗出来矿石碎屑！")
        );

        registration.addIngredientInfo(
                new ItemStack(ModItems.QING_BINLANG.get()),
                VanillaTypes.ITEM_STACK,
                Component.literal("击杀苦力怕和僵尸有概率掉落")
        );

        registration.addIngredientInfo(
                new ItemStack(ModItems.HE_ZHI_ZUI.get()),
                VanillaTypes.ITEM_STACK,
                Component.literal("拆开10000果礼盒可获得两个。饮用后将获得强大的能力，不过送给村民来打好关系似乎更好一点？")
        );

        registration.addIngredientInfo(
                new ItemStack(ModItems.GIFT_HECHENG_10000.get()),
                VanillaTypes.ITEM_STACK,
                Component.literal("击败末影龙或凋灵掉落。礼品装的果子，拆开可以获得两瓶合之醉以及两包散装合之最10000果。")
        );

        registration.addIngredientInfo(
                new ItemStack(ModItems.BINLANG_APPLE.get()),
                VanillaTypes.ITEM_STACK,
                Component.literal("浓缩大果精华的食物，不亚于金苹果，拥有治疗僵尸村民的能力。")
        );

        registration.addIngredientInfo(
                new ItemStack(ModItems.ENCHANTED_BINLANG_APPLE.get()),
                VanillaTypes.ITEM_STACK,
                Component.literal("浓缩大果精华的食物，不亚于金苹果，拥有治疗僵尸村民的能力。")
        );
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        // Recipe catalysts are registered automatically by JEI for vanilla recipe types
        // Custom recipe catalysts can be added here if needed
    }
}
