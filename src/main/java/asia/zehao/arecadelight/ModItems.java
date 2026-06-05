package asia.zehao.arecadelight;

import asia.zehao.arecadelight.effect.ModEffects;
import asia.zehao.arecadelight.item.*;
import asia.zehao.arecadelight.init.ModIDs;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import java.util.function.Supplier;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import org.jetbrains.annotations.Nullable;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import org.joml.Vector3f;
import org.joml.Quaternionf;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.phys.Vec3;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;


public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ArecaDelight.MODID);
    public static final DeferredItem<Item> PACKAGING_PAPER = ITEMS.register("packaging_paper", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> BINLANG_LOG = ITEMS.register("binlang_log", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CHOUJIANG_QUAN = ITEMS.register("choujiang_quan", () -> new LotteryTicketItem(new Item.Properties()));
    public static final DeferredItem<Item> ANCIENT_BINLANG_ZHA = ITEMS.register("ancient_binlang_zha",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(1).saturationModifier(0.1f).alwaysEdible().build())));
    public static final DeferredItem<Item> PROCESSED_ANCIENT_BINLANG_ZHA = ITEMS.register("processed_ancient_binlang_zha",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ANTIQUE_BINLANG = ITEMS.register("antique_binlang",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem<Item> SCULK_POWDER = ITEMS.register("sculk_powder",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> MIXED_ANCIENT_DEBRIS = ITEMS.register("mixed_ancient_debris",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem<Item> COMPRESSED_ANCIENT_BINLANG = ITEMS.register("compressed_ancient_binlang",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    //散装可食用大果
    public static final DeferredItem<Item> SANZHUANG_HECHENG_TIANXIA = ITEMS.register("sanzhuang_hecheng_tianxia",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.4f).alwaysEdible().build())));
    public static final DeferredItem<Item> SANZHUANG_GOUJU_BINLANG = ITEMS.register("sanzhuang_gouju_binlang",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.4f).alwaysEdible().build())));
    public static final DeferredItem<Item> SANZHUANG_JINGPIN_DAGUO = ITEMS.register("sanzhuang_jingpin_daguo",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.4f).alwaysEdible().build())));
    public static final DeferredItem<Item> SANZHUANG_JINDAO = ITEMS.register("sanzhuang_jindao",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.4f).alwaysEdible().build())));
    public static final DeferredItem<Item> SANZHUANG_200 = ITEMS.register("sanzhuang_200",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE).food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3f).alwaysEdible().build())));
    public static final DeferredItem<Item> SANZHUANG_1000 = ITEMS.register("sanzhuang_1000",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE).food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3f).alwaysEdible().build())));
    public static final DeferredItem<Item> SANZHUANG_5000 = ITEMS.register("sanzhuang_5000",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE).food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3f).alwaysEdible().build())));
    public static final DeferredItem<Item> JIANYI_DAGUO = ITEMS.register("jianyi_daguo",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE).food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.2f).alwaysEdible().build())));
    public static final DeferredItem<Item> CRUDE_ANCIENT_BINLANG = ITEMS.register("crude_ancient_binlang",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE).food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.2f).alwaysEdible().build())));
    public static final DeferredItem<Item> ANCIENT_BINLANG = ITEMS.register("ancient_binlang",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE).food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.2f).alwaysEdible().build())));
    public static final DeferredItem<Item> ANCIENT_SUGAR_COATED_DAGUO = ITEMS.register("ancient_sugar_coated_daguo",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE).food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3f).alwaysEdible().build())));
    public static final DeferredItem<Item> ANCIENT_POPPING_BEAD_DAGUO = ITEMS.register("ancient_popping_bead_daguo",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE).food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3f).alwaysEdible().build())));
    public static final DeferredItem<Item> SIMPLE_ANCIENT_DAGUO = ITEMS.register("simple_ancient_daguo",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE).food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3f).alwaysEdible().build())));
    public static final DeferredItem<Item> CRUDE_ANCIENT_ESSENCE = ITEMS.register("crude_ancient_essence",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem<BlockItem> COMPRESSED_ANCIENT_ZHA = ITEMS.register("compressed_ancient_zha",
            () -> new BlockItem(ModBlocks.COMPRESSED_ANCIENT_ZHA_BLOCK.get(), new Item.Properties().rarity(Rarity.RARE)));

    public static final DeferredItem<Item> PACK_MINT = ITEMS.register("pack_mint",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE)) {
                @Override
                public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.recreated_ancient_daguo").withStyle(ChatFormatting.AQUA));
                }
            });

    public static final DeferredItem<Item> PACK_TEA = ITEMS.register("pack_tea",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE)) {
                @Override
                public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.recreated_ancient_daguo").withStyle(ChatFormatting.AQUA));
                }
            });

    public static final DeferredItem<Item> PACK_REWEIWANG = ITEMS.register("pack_reweiwang",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE)) {
                @Override
                public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.recreated_ancient_daguo").withStyle(ChatFormatting.AQUA));
                }
            });

    public static final DeferredItem<Item> PACK_SMOKE = ITEMS.register("pack_smoke",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE)) {
                @Override
                public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.recreated_ancient_daguo").withStyle(ChatFormatting.AQUA));
                }
            });
    public static final DeferredItem<Item> PACK_YUANGU_HECHENG_TIANXIA_C = ITEMS.register("pack_yuangu_hecheng_tianxia_c",
            () -> new Item(new Item.Properties().rarity(Rarity.EPIC)) {
                @Override
                public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.recreated_ancient_daguo").withStyle(ChatFormatting.AQUA));
                }
            });

    public static final DeferredItem<Item> PACK_YUANGU_HECHENG_TIANXIA_B = ITEMS.register("pack_yuangu_hecheng_tianxia_b",
            () -> new Item(new Item.Properties().rarity(Rarity.EPIC)) {
                @Override
                public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.recreated_ancient_daguo").withStyle(ChatFormatting.AQUA));
                }
            });

    public static final DeferredItem<Item> PACK_YUANGU_HECHENG_TIANXIA_A = ITEMS.register("pack_yuangu_hecheng_tianxia_a",
            () -> new Item(new Item.Properties().rarity(Rarity.EPIC)) {
                @Override
                public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.recreated_ancient_daguo").withStyle(ChatFormatting.AQUA));
                }
            });

    public static final DeferredItem<Item> PACK_YUANGU_HECHENG_TIANXIA_S = ITEMS.register("pack_yuangu_hecheng_tianxia_s",
            () -> new Item(new Item.Properties().rarity(Rarity.EPIC)) {
                @Override
                public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.recreated_ancient_daguo").withStyle(ChatFormatting.AQUA));
                }
            });



    public static final DeferredItem<Item> UNPACKED_MINT = ITEMS.register("unpacked_mint", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> UNPACKED_TEA = ITEMS.register("unpacked_tea", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> UNPACKED_REWEIWANG = ITEMS.register("unpacked_reweiwang", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> UNPACKED_SMOKE = ITEMS.register("unpacked_smoke", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> UNPACKED_YUANGU_HECHENG_TIANXIA_C = ITEMS.register("unpacked_yuangu_hecheng_tianxia_c", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> UNPACKED_YUANGU_HECHENG_TIANXIA_B = ITEMS.register("unpacked_yuangu_hecheng_tianxia_b", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> UNPACKED_YUANGU_HECHENG_TIANXIA_A = ITEMS.register("unpacked_yuangu_hecheng_tianxia_a", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> UNPACKED_YUANGU_HECHENG_TIANXIA_S = ITEMS.register("unpacked_yuangu_hecheng_tianxia_s", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> BULK_MINT = ITEMS.register("bulk_mint",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE).food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.2f).alwaysEdible().build())));
    public static final DeferredItem<Item> BULK_TEA = ITEMS.register("bulk_tea",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE).food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.2f).alwaysEdible().build())));
    public static final DeferredItem<Item> BULK_REWEIWANG = ITEMS.register("bulk_reweiwang",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE).food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.2f).alwaysEdible().build())));
    public static final DeferredItem<Item> BULK_SMOKE = ITEMS.register("bulk_smoke",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE).food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.2f).alwaysEdible().build())));
    public static final DeferredItem<Item> BULK_YUANGU_HECHENG_TIANXIA_C = ITEMS.register("bulk_yuangu_hecheng_tianxia_c",
            () -> new Item(new Item.Properties().rarity(Rarity.EPIC).food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3f).alwaysEdible().build())));
    public static final DeferredItem<Item> BULK_YUANGU_HECHENG_TIANXIA_B = ITEMS.register("bulk_yuangu_hecheng_tianxia_b",
            () -> new Item(new Item.Properties().rarity(Rarity.EPIC).food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3f).alwaysEdible().build())));
    public static final DeferredItem<Item> BULK_YUANGU_HECHENG_TIANXIA_A = ITEMS.register("bulk_yuangu_hecheng_tianxia_a",
            () -> new Item(new Item.Properties().rarity(Rarity.EPIC).food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3f).alwaysEdible().build())));
    public static final DeferredItem<Item> BULK_YUANGU_HECHENG_TIANXIA_S = ITEMS.register("bulk_yuangu_hecheng_tianxia_s",
            () -> new Item(new Item.Properties().rarity(Rarity.EPIC).food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3f).alwaysEdible().build())));//之后添加的大果写这里吧**********************************************
    public static final DeferredItem<Item> EXPLOSIVE_DAGUO = ITEMS.register("explosive_daguo",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(2).saturationModifier(0.2f).alwaysEdible().build())) {
                @Override
                public Component getName(ItemStack stack) {
                    return Component.translatable(this.getDescriptionId(stack)).withStyle(ChatFormatting.AQUA);
                }
            });

    public static final DeferredItem<Item> SUGAR_COATED_DAGUO = ITEMS.register("sugar_coated_daguo",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(3).saturationModifier(0.3f).alwaysEdible().build())) {
                @Override
                public Component getName(ItemStack stack) {
                    return Component.translatable(this.getDescriptionId(stack)).withStyle(ChatFormatting.AQUA);
                }
            });

    public static final DeferredItem<Item> PICKLED_DAGUO = ITEMS.register("pickled_daguo",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(2).saturationModifier(0.2f).alwaysEdible().build())) {
                @Override
                public Component getName(ItemStack stack) {
                    return Component.translatable(this.getDescriptionId(stack)).withStyle(ChatFormatting.AQUA);
                }
            });

    public static final DeferredItem<Item> GOLDEN_BINLANG = ITEMS.register("golden_binlang",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(2).saturationModifier(0.5f).alwaysEdible().build())) {
                @Override
                public Component getName(ItemStack stack) {
                    return Component.translatable(this.getDescriptionId(stack)).withStyle(ChatFormatting.LIGHT_PURPLE);
                }
            });
    //****************************
    //大果盔甲
    //压缩槟榔套~味真足
    public static final DeferredItem<ArmorItem> COMPRESSED_BINLANG_HELMET = ITEMS.register("compressed_binlang_helmet",
            () -> new ArmorItem(
                    ModArmorMaterials.COMPRESSED_BINLANG, 
                    ArmorItem.Type.HELMET,
                    new Item.Properties()
                        .durability(ModArmorMaterials.getDurability(
                            ModArmorMaterials.COMPRESSED_BINLANG,
                            ArmorItem.Type.HELMET
                        )
                    ))
                {
                @Override public Component getName(ItemStack stack) {
                    return Component.translatable(this.getDescriptionId(stack)).withStyle(ChatFormatting.BLUE);
                }
            });

    public static final DeferredItem<ArmorItem> COMPRESSED_BINLANG_CHESTPLATE = ITEMS.register("compressed_binlang_chestplate",
            () -> new ArmorItem(
                    ModArmorMaterials.COMPRESSED_BINLANG, 
                    ArmorItem.Type.CHESTPLATE,
                    new Item.Properties()
                        .durability(ModArmorMaterials.getDurability(
                            ModArmorMaterials.COMPRESSED_BINLANG,
                            ArmorItem.Type.CHESTPLATE
                        )
                    ))
                {
                @Override public Component getName(ItemStack stack) {
                    return Component.translatable(this.getDescriptionId(stack)).withStyle(ChatFormatting.BLUE);
                }
            });

    public static final DeferredItem<ArmorItem> COMPRESSED_BINLANG_LEGGINGS = ITEMS.register("compressed_binlang_leggings",
            () -> new ArmorItem(
                    ModArmorMaterials.COMPRESSED_BINLANG, 
                    ArmorItem.Type.LEGGINGS,
                    new Item.Properties()
                        .durability(ModArmorMaterials.getDurability(
                            ModArmorMaterials.COMPRESSED_BINLANG,
                            ArmorItem.Type.LEGGINGS
                        )
                    ))
                {
                @Override public Component getName(ItemStack stack) {
                    return Component.translatable(this.getDescriptionId(stack)).withStyle(ChatFormatting.BLUE);
                }
            });

    public static final DeferredItem<ArmorItem> COMPRESSED_BINLANG_BOOTS = ITEMS.register("compressed_binlang_boots",
            () -> new ArmorItem(
                    ModArmorMaterials.COMPRESSED_BINLANG, 
                    ArmorItem.Type.BOOTS,
                    new Item.Properties()
                        .durability(ModArmorMaterials.getDurability(
                            ModArmorMaterials.COMPRESSED_BINLANG,
                            ArmorItem.Type.BOOTS
                        )
                    ))
                {
                @Override public Component getName(ItemStack stack) {
                    return Component.translatable(this.getDescriptionId(stack)).withStyle(ChatFormatting.BLUE);
                }
            });

    // 大果合金套
    public static final DeferredItem<ArmorItem> DAGUO_ALLOY_HELMET = ITEMS.register("daguo_alloy_helmet",
            () -> new ArmorItem(
                    ModArmorMaterials.DAGUO_ALLOY, 
                    ArmorItem.Type.HELMET,
                    new Item.Properties()
                        .durability(ModArmorMaterials.getDurability(
                            ModArmorMaterials.DAGUO_ALLOY,
                            ArmorItem.Type.HELMET
                        )
                    ))
                {
                @Override public Component getName(ItemStack stack) {
                    return Component.translatable(this.getDescriptionId(stack)).withStyle(ChatFormatting.DARK_PURPLE);
                }
            });

    public static final DeferredItem<ArmorItem> DAGUO_ALLOY_CHESTPLATE = ITEMS.register("daguo_alloy_chestplate",
            () -> new ArmorItem(
                    ModArmorMaterials.DAGUO_ALLOY, 
                    ArmorItem.Type.CHESTPLATE,
                    new Item.Properties()
                        .durability(ModArmorMaterials.getDurability(
                            ModArmorMaterials.DAGUO_ALLOY,
                            ArmorItem.Type.CHESTPLATE
                        )
                    ))
                {
                @Override public Component getName(ItemStack stack) {
                    return Component.translatable(this.getDescriptionId(stack)).withStyle(ChatFormatting.DARK_PURPLE);
                }
            });

    public static final DeferredItem<ArmorItem> DAGUO_ALLOY_LEGGINGS = ITEMS.register("daguo_alloy_leggings",
            () -> new ArmorItem(
                    ModArmorMaterials.DAGUO_ALLOY, 
                    ArmorItem.Type.LEGGINGS,
                    new Item.Properties()
                        .durability(ModArmorMaterials.getDurability(
                            ModArmorMaterials.DAGUO_ALLOY,
                            ArmorItem.Type.LEGGINGS
                        )
                    ))
                {
                @Override public Component getName(ItemStack stack) {
                    return Component.translatable(this.getDescriptionId(stack)).withStyle(ChatFormatting.DARK_PURPLE);
                }
            });

    public static final DeferredItem<ArmorItem> DAGUO_ALLOY_BOOTS = ITEMS.register("daguo_alloy_boots",
            () -> new ArmorItem(
                    ModArmorMaterials.DAGUO_ALLOY, 
                    ArmorItem.Type.BOOTS,
                    new Item.Properties()
                        .durability(ModArmorMaterials.getDurability(
                            ModArmorMaterials.DAGUO_ALLOY,
                            ArmorItem.Type.BOOTS
                        )
                    ))
                {
                @Override public Component getName(ItemStack stack) {
                    return Component.translatable(this.getDescriptionId(stack)).withStyle(ChatFormatting.DARK_PURPLE);
                }
            });

    public static final DeferredItem<ArmorItem> ANCIENT_ESSENCE_HELMET = ITEMS.register("ancient_essence_helmet",
            () -> new ArmorItem(
                    ModArmorMaterials.ANCIENT_ESSENCE, 
                    ArmorItem.Type.HELMET,
                    new Item.Properties()
                        .fireResistant()
                        .durability(ModArmorMaterials.getDurability(
                            ModArmorMaterials.ANCIENT_ESSENCE,
                            ArmorItem.Type.HELMET
                        )
                    ))
                {
                @Override public Component getName(ItemStack stack) {
                    return Component.translatable(this.getDescriptionId(stack)).withStyle(ChatFormatting.DARK_PURPLE);
                }
            });

    public static final DeferredItem<ArmorItem> ANCIENT_ESSENCE_CHESTPLATE = ITEMS.register("ancient_essence_chestplate",
            () -> new ArmorItem(
                    ModArmorMaterials.ANCIENT_ESSENCE, 
                    ArmorItem.Type.CHESTPLATE,
                    new Item.Properties()
                        .fireResistant()
                        .durability(ModArmorMaterials.getDurability(
                            ModArmorMaterials.ANCIENT_ESSENCE,
                            ArmorItem.Type.CHESTPLATE
                        )
                    ))
                {
                @Override public Component getName(ItemStack stack) {
                    return Component.translatable(this.getDescriptionId(stack)).withStyle(ChatFormatting.DARK_PURPLE);
                }
            });

    public static final DeferredItem<ArmorItem> ANCIENT_ESSENCE_LEGGINGS = ITEMS.register("ancient_essence_leggings",
            () -> new ArmorItem(
                    ModArmorMaterials.ANCIENT_ESSENCE, 
                    ArmorItem.Type.LEGGINGS,
                    new Item.Properties()
                        .fireResistant()
                        .durability(ModArmorMaterials.getDurability(
                            ModArmorMaterials.ANCIENT_ESSENCE,
                            ArmorItem.Type.LEGGINGS
                        )
                    ))
                {
                @Override public Component getName(ItemStack stack) {
                    return Component.translatable(this.getDescriptionId(stack)).withStyle(ChatFormatting.DARK_PURPLE);
                }
            });

    public static final DeferredItem<ArmorItem> ANCIENT_ESSENCE_BOOTS = ITEMS.register("ancient_essence_boots",
            () -> new ArmorItem(
                    ModArmorMaterials.ANCIENT_ESSENCE, 
                    ArmorItem.Type.BOOTS, 
                    new Item.Properties()
                        .fireResistant()
                        .durability(ModArmorMaterials.getDurability(
                            ModArmorMaterials.ANCIENT_ESSENCE,
                            ArmorItem.Type.BOOTS
                        )
                    ))
                {
                @Override public Component getName(ItemStack stack) {
                    return Component.translatable(this.getDescriptionId(stack)).withStyle(ChatFormatting.DARK_PURPLE);
                }
            });

    private static boolean hasFullAncientSet(Player player) {
        for (ItemStack stack : player.getArmorSlots()) {
            if (!(stack.getItem() instanceof ArmorItem armor) || armor.getMaterial() != ModArmorMaterials.ANCIENT_ESSENCE) {
                return false;
            }
        }
        return true;
    }

    //**********************************************
    public static final DeferredItem<Item> SHIHUI_FEN = ITEMS.register("shihui_fen", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> YASUO_DAGUO = ITEMS.register("yasuo_daguo", () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> HECHENG_TIANXIA = ITEMS.register("hecheng_tianxia",
            () -> new PackageItem(new Item.Properties(), () -> new ItemStack(SANZHUANG_HECHENG_TIANXIA.get(), 6)));
    public static final DeferredItem<Item> GOUJU_BINLANG = ITEMS.register("gouju_binlang",
            () -> new PackageItem(new Item.Properties(), () -> new ItemStack(SANZHUANG_GOUJU_BINLANG.get(), 6)));
    public static final DeferredItem<Item> JINGPIN_DAGUO = ITEMS.register("jingpin_daguo",
            () -> new PackageItem(new Item.Properties(), () -> new ItemStack(SANZHUANG_JINGPIN_DAGUO.get(), 6)));
    public static final DeferredItem<Item> JINDAO = ITEMS.register("jindao",
            () -> new PackageItem(new Item.Properties(), () -> new ItemStack(SANZHUANG_JINDAO.get(), 6)));

    public static final DeferredItem<Item> DAGUO_200_BAG = ITEMS.register("daguo_200_bag", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem<Item> DAGUO_1000_BAG = ITEMS.register("daguo_1000_bag", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem<Item> DAGUO_5000_BAG = ITEMS.register("daguo_5000_bag", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));

    public static final DeferredItem<Item> KAI_KOU_QI = ITEMS.register("kai_kou_qi",
            () -> new KaiKouQiItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> DAGUO = ITEMS.register("daguo",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(1).saturationModifier(0.3f).effect(() -> new MobEffectInstance(MobEffects.CONFUSION, 20, 0), 1.0f).effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 60, 0), 1.0f).fast().alwaysEdible().build())));
    public static final DeferredItem<Item> HIGH_LEVEL_TICKET = ITEMS.register("high_level_ticket", () -> new HighLevelLotteryTicketItem(new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem<Item> QING_BINLANG = ITEMS.register("qing_binlang", () -> new ItemNameBlockItem(ModBlocks.BINLANG_SAPLING.get(), new Item.Properties()));
    public static final DeferredItem<Item> BINLANG = ITEMS.register("binlang", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> BINLANG_LEAVES_ITEM = ITEMS.register("binlang_shuye", () -> new BinlangLeavesItem(new Item.Properties()));
    public static final DeferredItem<BlockItem> BINLANG_SAPLING_ITEM = ITEMS.register("binlang_shumiao", () -> new BlockItem(ModBlocks.BINLANG_SAPLING.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DAGUO_WORKSTATION_ITEM = ITEMS.register("daguo_workstation", () -> new BlockItem(ModBlocks.DAGUO_WORKSTATION.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BINLANG_ZHA_COMPRESSED_BLOCK = ITEMS.register("binlang_zha_compressed_block",
            () -> new BlockItem(ModBlocks.BINLANG_ZHA_COMPRESSED_BLOCK.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> COMPRESSED_BINLANG_ZHA_FURNACE_ITEM = ITEMS.register("compressed_binlang_zha_furnace",
            () -> new BlockItem(ModBlocks.COMPRESSED_BINLANG_ZHA_FURNACE.get(), new Item.Properties()) {
                @Override
                public Component getName(ItemStack stack) {
                    return super.getName(stack).copy().withStyle(ChatFormatting.BLUE);}
                @Override
                public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.compressed_residue_furnace")
                            .withStyle(ChatFormatting.GREEN));
                    super.appendHoverText(stack, context, tooltip, flag);}});
    public static final DeferredItem<BlockItem> ANCIENT_DAGUO = ITEMS.register("ancient_daguo",
            () -> new BlockItem(ModBlocks.ANCIENT_DAGUO_SAPLING.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ANCIENT_LOG_BOTTOM_ITEM = ITEMS.register("ancient_log_bottom",
            () -> new BlockItem(ModBlocks.ANCIENT_LOG_BOTTOM.get(), new Item.Properties()));
    public static final DeferredItem<Item> BINLANG_FERTILIZER = ITEMS.register("binlang_fertilizer",
            () -> new TreeFertilizerItem(new Item.Properties()));
    public static final DeferredItem<Item> ANCIENT_ESSENCE = ITEMS.register("ancient_essence",
            () -> new AncientAncientEssenceItem(new Item.Properties()));
    public static final DeferredItem<Item> ANCIENT_ESSENCE_INGOT = ITEMS.register("ancient_essence_ingot",
            () -> new AncientAncientEssenceItem(new Item.Properties()));
    public static final DeferredItem<BlockItem> ANCIENT_ESSENCE_BLOCK_ITEM = ITEMS.register("ancient_essence_block",
            () -> new BlockItem(ModBlocks.ANCIENT_ESSENCE_BLOCK.get(), new Item.Properties().rarity(Rarity.EPIC)) {
                @Override
                public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.ancient_breath").withStyle(ChatFormatting.AQUA));
                    super.appendHoverText(stack, context, tooltip, flag);
                }
            });

//物品副标题
    public static final DeferredItem<Item> DAGUO_ALLOY_NUGGET = ITEMS.register("daguo_alloy_nugget",
            () -> new Item(new Item.Properties().rarity(Rarity.EPIC)) {
                @Override
                public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.daguo_essence_concentrated").withStyle(ChatFormatting.BLUE));
                }
            });

    public static final DeferredItem<Item> DAGUO_ALLOY_INGOT = ITEMS.register("daguo_alloy_ingot",
            () -> new Item(new Item.Properties().rarity(Rarity.EPIC)) {
                @Override
                public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.daguo_essence_concentrated").withStyle(ChatFormatting.BLUE));
                }
            });

    public static final DeferredItem<BlockItem> DAGUO_ALLOY_BLOCK_ITEM = ITEMS.register("daguo_alloy_block",
            () -> new BlockItem(ModBlocks.DAGUO_ALLOY_BLOCK.get(), new Item.Properties().rarity(Rarity.EPIC)) {
                @Override
                public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.daguo_essence_concentrated").withStyle(ChatFormatting.BLUE));
                }
            });

    public static final DeferredItem<Item> BINLANG_ZHA = ITEMS.register("binlang_zha",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(1).saturationModifier(0.1f).alwaysEdible().build())) {
                @Override
                public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.dusty_ground_fruit").withStyle(ChatFormatting.DARK_PURPLE));
                }
            });

    public static final DeferredItem<Item> PROCESSED_BINLANG_ZHA = ITEMS.register("processed_binlang_zha",
            () -> new Item(new Item.Properties()) {
                @Override
                public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.dust_extract_hint").withStyle(ChatFormatting.DARK_PURPLE));
                }
            });

    public static final DeferredItem<Item> CRUDE_DAGUO_ALLOY = ITEMS.register("crude_daguo_alloy",
            () -> new Item(new Item.Properties().rarity(Rarity.EPIC)) {
                @Override
                public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.compressed_binlang_cluster"));
                }
            });
    public static final DeferredItem<Item> BINLANG_APPLE = ITEMS.register("binlang_apple",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.3f).alwaysEdible().build())) {
                @Override public Component getName(ItemStack stack) { return Component.translatable(this.getDescriptionId()).withStyle(ChatFormatting.BLUE); }
            });

    public static final DeferredItem<Item> BINLANG_CARROT = ITEMS.register("binlang_carrot",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.6f).alwaysEdible().build())) {
                @Override public Component getName(ItemStack stack) { return Component.translatable(this.getDescriptionId()).withStyle(ChatFormatting.BLUE); }
            });

    public static final DeferredItem<Item> SANZHUANG_HECHENG_10000 = ITEMS.register("sanzhuang_hecheng_10000",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.5f).fast().alwaysEdible().build())) {
                @Override public Component getName(ItemStack stack) { return Component.translatable(this.getDescriptionId()).withStyle(ChatFormatting.BLUE); }
            });

    public static final DeferredItem<Item> HECHENG_10000 = ITEMS.register("hecheng_10000",
            () -> new Item(new Item.Properties()) {
                @Override public Component getName(ItemStack stack) { return Component.translatable(this.getDescriptionId()).withStyle(ChatFormatting.BLUE); }
            });

    public static final DeferredItem<Item> UNPACKED_HECHENG_10000 = ITEMS.register("unpacked_hecheng_10000",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE)) {
                @Override public Component getName(ItemStack stack) { return Component.translatable(this.getDescriptionId()).withStyle(ChatFormatting.BLUE); }
                @Override public boolean isFoil(ItemStack stack) { return true; }
            });

    public static final DeferredItem<Item> HE_ZHI_ZUI = ITEMS.register("he_zhi_zui",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().alwaysEdible().build())) {
                @Override public Component getName(ItemStack stack) { return Component.translatable(this.getDescriptionId()).withStyle(ChatFormatting.DARK_PURPLE).withStyle(ChatFormatting.BOLD); }
                @Override public UseAnim getUseAnimation(ItemStack stack) { return UseAnim.DRINK; }
            });

    public static final DeferredItem<Item> ENCHANTED_BINLANG_APPLE = ITEMS.register("enchanted_binlang_apple",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationModifier(1.2f).alwaysEdible().build())) {
                @Override public Component getName(ItemStack stack) { return Component.translatable(this.getDescriptionId()).withStyle(ChatFormatting.DARK_PURPLE).withStyle(ChatFormatting.BOLD); }
                @Override public boolean isFoil(ItemStack stack) { return true; }
            });

    public static final DeferredItem<Item> GIFT_HECHENG_10000 = ITEMS.register("gift_hecheng_10000",
            () -> new Item(new Item.Properties()) {
                @Override public Component getName(ItemStack stack) { return Component.translatable(this.getDescriptionId()).withStyle(ChatFormatting.DARK_PURPLE); }
            });


    //大果武器（2种剑）
    public static final DeferredItem<SwordItem> YASUO_DAGUO_SWORD = ITEMS.register("yasuo_daguo_sword",
            () -> new SwordItem(ModTiers.COMPRESSED_BINLANG, new Item.Properties().attributes(SwordItem.createAttributes(ModTiers.COMPRESSED_BINLANG, 3, -2.4F))));

    public static final DeferredItem<SwordItem> DAGUO_ALLOY_SWORD = ITEMS.register("daguo_alloy_sword",
            () -> new SwordItem(ModTiers.DAGUO_ALLOY, new Item.Properties().rarity(Rarity.RARE).attributes(SwordItem.createAttributes(ModTiers.DAGUO_ALLOY, 5, -2.4F))) {
                @Override
                public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.compressed_binlang_sword").withStyle(ChatFormatting.GOLD));
                    super.appendHoverText(stack, context, tooltip, flag);
                }
            });
    public static final DeferredItem<AxeItem> COMPRESSED_BINLANG_AXE = ITEMS.register("compressed_binlang_axe",
            () -> new AxeItem(ModTiers.COMPRESSED_BINLANG, new Item.Properties().attributes(AxeItem.createAttributes(ModTiers.COMPRESSED_BINLANG, 6.0F, -3.1F))) {
                @Override
                public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.compressed_binlang_axe").withStyle(ChatFormatting.GRAY));
                    super.appendHoverText(stack, context, tooltip, flag);
                }
            });

    public static final DeferredItem<PickaxeItem> COMPRESSED_BINLANG_PICKAXE = ITEMS.register("compressed_binlang_pickaxe",
            () -> new PickaxeItem(ModTiers.COMPRESSED_BINLANG, new Item.Properties().attributes(PickaxeItem.createAttributes(ModTiers.COMPRESSED_BINLANG, 1.0F, -2.8F))));

    public static final DeferredItem<ShovelItem> COMPRESSED_BINLANG_SHOVEL = ITEMS.register("compressed_binlang_shovel",
            () -> new ShovelItem(ModTiers.COMPRESSED_BINLANG, new Item.Properties().attributes(ShovelItem.createAttributes(ModTiers.COMPRESSED_BINLANG, 1.5F, -3.0F))));

    public static final DeferredItem<HoeItem> COMPRESSED_BINLANG_HOE = ITEMS.register("compressed_binlang_hoe",
            () -> new HoeItem(ModTiers.COMPRESSED_BINLANG, new Item.Properties().attributes(HoeItem.createAttributes(ModTiers.COMPRESSED_BINLANG, -3, -1.0F))));

    public static final DeferredItem<PickaxeItem> DAGUO_ALLOY_PICKAXE = ITEMS.register("daguo_alloy_pickaxe",
            () -> new PickaxeItem(Tiers.IRON, new Item.Properties().rarity(Rarity.RARE).attributes(PickaxeItem.createAttributes(Tiers.IRON, 2.0F, -2.8F))));

    public static final DeferredItem<AxeItem> DAGUO_ALLOY_AXE = ITEMS.register("daguo_alloy_axe",
            () -> new AxeItem(ModTiers.DAGUO_ALLOY, new Item.Properties().rarity(Rarity.RARE).attributes(AxeItem.createAttributes(ModTiers.DAGUO_ALLOY, 7.0F, -3.0F))));

    public static final DeferredItem<ShovelItem> DAGUO_ALLOY_SHOVEL = ITEMS.register("daguo_alloy_shovel",
            () -> new ShovelItem(ModTiers.DAGUO_ALLOY, new Item.Properties().rarity(Rarity.RARE).attributes(ShovelItem.createAttributes(ModTiers.DAGUO_ALLOY, 2.5F, -3.0F))));

    public static final DeferredItem<HoeItem> DAGUO_ALLOY_HOE = ITEMS.register("daguo_alloy_hoe",
            () -> new HoeItem(ModTiers.DAGUO_ALLOY, new Item.Properties().rarity(Rarity.RARE).attributes(HoeItem.createAttributes(ModTiers.DAGUO_ALLOY, -3, 0.0F))));

    public static final DeferredItem<Item> ANCIENT_ESSENCE_UPGRADE_SMITHING_TEMPLATE = ITEMS.register("ancient_essence_upgrade_smithing_template",
            () -> new Item(new Item.Properties().rarity(Rarity.EPIC)) {
                @Override
                public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.smithing_template").withStyle(ChatFormatting.GRAY));
                    tooltip.add(Component.empty());
                    tooltip.add(Component.translatable("tooltip.arecadelight.daguo_alloy_upgrade").withStyle(ChatFormatting.GRAY));
                    tooltip.add(Component.translatable("tooltip.arecadelight.ancient_essence_ingot_input").withStyle(ChatFormatting.AQUA));
                    super.appendHoverText(stack, context, tooltip, flag);}});
    public static final DeferredItem<SwordItem> ANCIENT_ESSENCE_SWORD = ITEMS.register("ancient_essence_sword",
            () -> new SwordItem(ModTiers.ANCIENT_ESSENCE, new Item.Properties().rarity(Rarity.EPIC).attributes(SwordItem.createAttributes(ModTiers.ANCIENT_ESSENCE, 7, -2.4F))) {
                @Override
                public void inventoryTick(ItemStack stack, Level level, Entity entity, int slot, boolean selected) {
                    if (!level.isClientSide && selected && entity instanceof LivingEntity living) {
                        living.addEffect(new MobEffectInstance(ModEffects.ANCIENT_BREATH, 200, 0, true, false, true));}}});
    public static final DeferredItem<PickaxeItem> ANCIENT_ESSENCE_PICKAXE = ITEMS.register("ancient_essence_pickaxe",
            () -> new PickaxeItem(ModTiers.ANCIENT_ESSENCE, new Item.Properties().rarity(Rarity.EPIC).attributes(PickaxeItem.createAttributes(ModTiers.ANCIENT_ESSENCE, 1.0F, -2.8F))) {
                @Override
                public void inventoryTick(ItemStack stack, Level level, Entity entity, int slot, boolean selected) {
                    if (selected && entity instanceof LivingEntity living) {
                        living.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 20, 1, true, false));}}});
    public static final DeferredItem<AxeItem> ANCIENT_ESSENCE_AXE = ITEMS.register("ancient_essence_axe",
            () -> new AxeItem(ModTiers.ANCIENT_ESSENCE, new Item.Properties().rarity(Rarity.EPIC).attributes(AxeItem.createAttributes(ModTiers.ANCIENT_ESSENCE, 9.0F, -3.0F))) {
                @Override
                public void inventoryTick(ItemStack stack, Level level, Entity entity, int slot, boolean selected) {
                    if (!level.isClientSide && selected && entity instanceof LivingEntity living) {
                        living.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 20, 1, true, false));}}});
    public static final DeferredItem<ShovelItem> ANCIENT_ESSENCE_SHOVEL = ITEMS.register("ancient_essence_shovel",
            () -> new ShovelItem(ModTiers.ANCIENT_ESSENCE, new Item.Properties().rarity(Rarity.EPIC).attributes(ShovelItem.createAttributes(ModTiers.ANCIENT_ESSENCE, 1.5F, -3.0F))) {
                @Override
                public void inventoryTick(ItemStack stack, Level level, Entity entity, int slot, boolean selected) {
                    if (selected && entity instanceof LivingEntity living) {
                        living.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 20, 1, true, false));}}});
    public static final DeferredItem<HoeItem> ANCIENT_ESSENCE_HOE = ITEMS.register("ancient_essence_hoe",
            () -> new HoeItem(ModTiers.ANCIENT_ESSENCE, new Item.Properties().rarity(Rarity.EPIC).attributes(HoeItem.createAttributes(ModTiers.ANCIENT_ESSENCE, -4, 0.0F))) {
                @Override
                public void inventoryTick(ItemStack stack, Level level, Entity entity, int slot, boolean selected) {
                    if (selected && entity instanceof LivingEntity living) {
                        living.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 20, 1, true, false));}}});
    public static final DeferredItem<Item> COMPRESSED_BINLANG_BOW = ITEMS.register("compressed_binlang_bow",
            () -> new BinlangBowItem(new Item.Properties().durability(384)) {
                @Override
                public boolean isValidRepairItem(ItemStack stack, ItemStack repair) {
                    return repair.is(ModItems.YASUO_DAGUO.get()) || super.isValidRepairItem(stack, repair);}});
    public static final DeferredItem<Item> DAGUO_ALLOY_CROSSBOW = ITEMS.register("daguo_alloy_crossbow",
            () -> new DaguoCrossbowItem(new Item.Properties().durability(465).rarity(Rarity.EPIC)) {
                @Override
                public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.triple_shot_crossbow").withStyle(ChatFormatting.BLUE));
                    super.appendHoverText(stack, context, tooltip, flag);
                }
                @Override
                public boolean isValidRepairItem(ItemStack stack, ItemStack repair) {
                    return repair.is(ModItems.DAGUO_ALLOY_INGOT.get()) || super.isValidRepairItem(stack, repair);}});
    public static final DeferredItem<Item> COMPRESSED_DAGUO_ARROW = ITEMS.register(ModIDs.ID_COMPRESSED_DAGUO_ARROW,
            () -> new CompressedDaguoArrowItem(new Item.Properties()) {
                @Override
                public Component getName(ItemStack stack) {
                    return super.getName(stack).copy().withStyle(ChatFormatting.AQUA);}
                @Override
                public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.compressed_daguo_arrow")
                            .withStyle(ChatFormatting.LIGHT_PURPLE));
                    super.appendHoverText(stack, context, tooltip, flag);}});

//粗制大果
    public static final DeferredItem<Item> CUZHI_DAGUO = ITEMS.register("cuzhi_daguo",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(1).saturationModifier(0.3f).fast().alwaysEdible().build())));
//未包装的槟榔*****************************
    public static final DeferredItem<Item> UNPACKED_HECHENG_TIANXIA = ITEMS.register("unpacked_hecheng_tianxia", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> UNPACKED_GOUJU_BINLANG = ITEMS.register("unpacked_gouju_binlang", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> UNPACKED_JINGPIN_DAGUO = ITEMS.register("unpacked_jingpin_daguo", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> UNPACKED_JINDAO = ITEMS.register("unpacked_jindao", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> UNPACKED_DAGUO_200 = ITEMS.register("unpacked_daguo_200", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> UNPACKED_DAGUO_1000 = ITEMS.register("unpacked_daguo_1000", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> UNPACKED_DAGUO_5000 = ITEMS.register("unpacked_daguo_5000", () -> new Item(new Item.Properties()));

    public static final DeferredItem<BucketItem> BINLANG_OIL_BUCKET = ITEMS.register("binlang_oil_bucket",
            () -> new BucketItem(ModFluids.SOURCE_BINLANG_OIL.get(),
                    new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)));

    //机械动力矿石开掘联动矿簇：

    public static final DeferredItem<Item> MIXED_CRYSTAL_CLUSTER = ITEMS.register("mixed_crystal_cluster",
            () -> new Item(new Item.Properties()) {
                @Override
                public Component getName(ItemStack stack) {
                    return Component.translatable(this.getDescriptionId()).withStyle(ChatFormatting.BLUE);}});
    public static final DeferredItem<Item> COMPRESSED_BINLANG_CLUSTER = ITEMS.register("compressed_binlang_cluster",
            () -> new Item(new Item.Properties()) {
                @Override
                public Component getName(ItemStack stack) {
                    return Component.translatable(this.getDescriptionId()).withStyle(ChatFormatting.BLUE);}});
    public static final DeferredItem<Item> RARE_GEMS_CLUSTER = ITEMS.register("rare_gems_cluster",
            () -> new Item(new Item.Properties()) {
                @Override
                public Component getName(ItemStack stack) {
                    return Component.translatable(this.getDescriptionId()).withStyle(ChatFormatting.BLUE);}});
//联动物品************************************************
public static final Rarity BROWN_RARITY = Rarity.UNCOMMON;
       public static final DeferredItem<BlockItem> BINLANG_FRIED_EGG = ITEMS.register("binlang_fried_egg",
            () -> new BlockItem(ModBlocks.BINLANG_FRIED_EGG_BLOCK.get(), new Item.Properties().rarity(BROWN_RARITY).food(
                    new FoodProperties.Builder()
                            .nutrition(3)
                            .saturationModifier(0.3f)
                            .alwaysEdible()
                            .effect(() -> new MobEffectInstance(ModEffects.THROAT_LOCK, 100, 0), 1.0f)
                            .build())) {
                @Override
                public InteractionResult useOn(UseOnContext context) {
                    if (context.getPlayer() != null && context.getPlayer().isShiftKeyDown()) {
                        return super.useOn(context);}return InteractionResult.PASS;}
                @Override
                public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
                    return ItemUtils.startUsingInstantly(level, player, hand);}});
    public static final DeferredItem<Item> BINLANG_POWDER = ITEMS.register("binlang_powder",
            () -> new Item(new Item.Properties().rarity(BROWN_RARITY).food(
                    new FoodProperties.Builder().nutrition(1).saturationModifier(0.1f)
                            .alwaysEdible()
                            .effect(() -> new MobEffectInstance(MobEffects.CONFUSION, 200, 0), 1.0f)
                            .effect(() -> new MobEffectInstance(MobEffects.BLINDNESS, 200, 0), 1.0f)
                            .effect(() -> new MobEffectInstance(MobEffects.POISON, 100, 0), 1.0f)
                            .effect(() -> new MobEffectInstance(ModEffects.THROAT_LOCK, 200, 0), 1.0f)
                            .build())));
    public static final DeferredItem<Item> BINLANG_DOUGH = ITEMS.register("binlang_dough",
            () -> new Item(new Item.Properties().rarity(BROWN_RARITY).food(
                    new FoodProperties.Builder().nutrition(2).saturationModifier(0.2f)
                            .alwaysEdible()
                            .effect(() -> new MobEffectInstance(MobEffects.HUNGER, 200, 0), 1.0f)
                            .effect(() -> new MobEffectInstance(ModEffects.THROAT_LOCK, 200, 0), 1.0f)
                            .build())));
    public static final DeferredItem<Item> RAW_BINLANG_PASTA = ITEMS.register("raw_binlang_pasta",
            () -> new Item(new Item.Properties().rarity(BROWN_RARITY).food(
                    new FoodProperties.Builder().nutrition(2).saturationModifier(0.2f)
                            .alwaysEdible()
                            .effect(() -> new MobEffectInstance(MobEffects.HUNGER, 200, 0), 1.0f)
                            .effect(() -> new MobEffectInstance(ModEffects.THROAT_LOCK, 200, 0), 1.0f)
                            .build())));
    public static final DeferredItem<Item> BINLANG_BREAD = ITEMS.register("binlang_bread",
            () -> new Item(new Item.Properties().rarity(BROWN_RARITY).food(
                    new FoodProperties.Builder().nutrition(5).saturationModifier(0.6f)
                            .alwaysEdible()
                            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 600, 0), 1.0f)
                            .effect(() -> new MobEffectInstance(MobEffects.HUNGER, 100, 0), 1.0f)
                            .build())));
    public static final DeferredItem<Item> BINLANG_SANDWICH = ITEMS.register("binlang_sandwich",
            () -> new Item(new Item.Properties().rarity(BROWN_RARITY).food(
                    new FoodProperties.Builder().nutrition(7).saturationModifier(0.8f)
                            .alwaysEdible()
                            .effect(() -> new MobEffectInstance(ModEffects.REFRESHED, 1200, 0), 1.0f)
                            .effect(() -> new MobEffectInstance(ModEffects.THROAT_LOCK, 100, 0), 1.0f)
                            .build())));
    public static final DeferredItem<Item> BINLANG_SKEWER = ITEMS.register("binlang_skewer",
            () -> new Item(new Item.Properties().rarity(BROWN_RARITY).food(
                    new FoodProperties.Builder().nutrition(6).saturationModifier(0.6f)
                            .alwaysEdible()
                            .effect(() -> new MobEffectInstance(ModEffects.THROAT_LOCK, 400, 0), 1.0f)
                            .build())));
    public static final DeferredItem<Item> BINLANG_DUMPLING = ITEMS.register("binlang_dumpling",
            () -> new Item(new Item.Properties().rarity(BROWN_RARITY).food(
                    new FoodProperties.Builder().nutrition(4).saturationModifier(0.4f)
                            .alwaysEdible()
                            .effect(() -> new MobEffectInstance(ModEffects.REFRESHED, 800, 0), 1.0f)
                            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 1200, 0), 1.0f)
                            .build())));
    public static final DeferredItem<Item> BINLANG_FRIED_RICE = ITEMS.register("binlang_fried_rice",
            () -> new Item(new Item.Properties()
                    .rarity(BROWN_RARITY)
                    .craftRemainder(Items.BOWL)
                    .food(new FoodProperties.Builder()
                            .nutrition(10).saturationModifier(0.8f).alwaysEdible()
                            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 1800, 0), 1.0f)
                            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, 1200, 0), 1.0f)
                            .build())) {
                @Override
                public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
                    ItemStack result = super.finishUsingItem(stack, level, entity);
                    if (entity instanceof Player player && !player.getAbilities().instabuild) {
                        ItemStack bowl = new ItemStack(Items.BOWL);
                        if (result.isEmpty()) {
                            return bowl;
                        } else {
                            if (!player.getInventory().add(bowl)) {
                                player.drop(bowl, false);}}}return result;}});
    public static final DeferredItem<Item> BINLANG_VEGGIE_ROLL = ITEMS.register("binlang_veggie_roll",
            () -> new Item(new Item.Properties().rarity(BROWN_RARITY).food(
                    new FoodProperties.Builder().nutrition(5).saturationModifier(0.5f)
                            .alwaysEdible()
                            .effect(() -> new MobEffectInstance(ModEffects.REFRESHED, 1200, 0), 1.0f)
                            .effect(() -> new MobEffectInstance(ModEffects.THROAT_LOCK, 100, 0), 1.0f)
                            .build())));
    public static final DeferredItem<Item> CREAM_BINLANG_BREAD = ITEMS.register("cream_binlang_bread",
            () -> new Item(new Item.Properties().rarity(BROWN_RARITY).food(
                    new FoodProperties.Builder().nutrition(6).saturationModifier(0.7f)
                            .alwaysEdible()
                            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 1500, 0), 1.0f)
                            .build())));
    public static final DeferredItem<Item> BIN_AMERICANO = ITEMS.register("bin_americano",
            () -> new Item(new Item.Properties()
                    .rarity(BROWN_RARITY)
                    .craftRemainder(Items.GLASS_BOTTLE)
                    .stacksTo(16)
                    .food(new FoodProperties.Builder()
                            .nutrition(1).saturationModifier(0.1f).alwaysEdible()
                            .effect(() -> new MobEffectInstance(ModEffects.REFRESHED, 3600, 0), 1.0f)
                            .effect(() -> new MobEffectInstance(ModEffects.THROAT_LOCK, 400, 0), 1.0f)
                            .build())) {
                @Override
                public UseAnim getUseAnimation(ItemStack stack) { return UseAnim.DRINK; }
                @Override
                public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
                    ItemStack result = super.finishUsingItem(stack, level, entity);
                    if (entity instanceof Player player && !player.getAbilities().instabuild) {
                        ItemStack bottle = new ItemStack(Items.GLASS_BOTTLE);
                        if (result.isEmpty()) {
                            return bottle;
                        } else {
                            if (!player.getInventory().add(bottle)) {
                                player.drop(bottle, false);}}}return result;}});
    public static final DeferredItem<Item> BINLANG_SUSHI = ITEMS.register("binlang_sushi",
            () -> new Item(new Item.Properties().rarity(BROWN_RARITY).food(
                    new FoodProperties.Builder().nutrition(3).saturationModifier(0.3f)
                            .alwaysEdible()
                            .effect(() -> new MobEffectInstance(ModEffects.THROAT_LOCK, 100, 0), 1.0f)
                            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 600, 0), 1.0f)
                            .build())) {
                @Override
                public int getUseDuration(ItemStack stack, LivingEntity entity) {
                    return 16;}});
    public static final DeferredItem<Item> ANCIENT_BINLANG_SUSHI = ITEMS.register("ancient_binlang_sushi",
            () -> new Item(new Item.Properties().rarity(BROWN_RARITY).food(
                    new FoodProperties.Builder().nutrition(3).saturationModifier(0.3f)
                            .alwaysEdible()
                            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 600, 0), 1.0f)
                            .effect(() -> new MobEffectInstance(ModEffects.THROAT_LOCK, 100, 0), 1.0f)
                            .build())) {
                @Override
                public int getUseDuration(ItemStack stack, LivingEntity entity) {
                    return 16;}});
    public static final DeferredItem<Item> GOLDEN_BINLANG_SUSHI = ITEMS.register("golden_binlang_sushi",
            () -> new Item(new Item.Properties().rarity(BROWN_RARITY).food(
                    new FoodProperties.Builder().nutrition(3).saturationModifier(0.3f)
                            .alwaysEdible()
                            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 600, 0), 1.0f)
                            .effect(() -> new MobEffectInstance(ModEffects.REFRESHED, 600, 0), 1.0f)
                            .build())) {
                @Override
                public int getUseDuration(ItemStack stack, LivingEntity entity) {
                    return 16;}});
    public static final DeferredItem<Item> QINGGUO_SALAD = ITEMS.register("qingguo_salad",
            () -> new Item(new Item.Properties().rarity(BROWN_RARITY).craftRemainder(Items.BOWL).food(
                    new FoodProperties.Builder().nutrition(5).saturationModifier(0.5f).alwaysEdible()
                            .effect(() -> new MobEffectInstance(MobEffects.CONFUSION, 100, 0), 1.0f)
                            .build())) {
                @Override
                public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
                    ItemStack result = super.finishUsingItem(stack, level, entity);
                    if (entity instanceof Player player && !player.getAbilities().instabuild) {
                        ItemStack bowl = new ItemStack(Items.BOWL);
                        if (result.isEmpty()) return bowl;
                        if (!player.getInventory().add(bowl)) player.drop(bowl, false);
                    }
                    return result;}});
    public static final DeferredItem<Item> ANCIENT_DAGUO_SALAD = ITEMS.register("ancient_daguo_salad",
            () -> new Item(new Item.Properties().rarity(BROWN_RARITY).craftRemainder(Items.BOWL).food(
                    new FoodProperties.Builder().nutrition(6).saturationModifier(0.6f).alwaysEdible()
                            .build())) {
                @Override
                public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
                    ItemStack result = super.finishUsingItem(stack, level, entity);
                    if (entity instanceof Player player && !player.getAbilities().instabuild) {
                        ItemStack bowl = new ItemStack(Items.BOWL);
                        if (result.isEmpty()) return bowl;
                        if (!player.getInventory().add(bowl)) player.drop(bowl, false);
                    }
                    return result;}});
    public static final DeferredItem<Item> ANCIENT_BINLANG_SKEWER = ITEMS.register("ancient_binlang_skewer",
            () -> new Item(new Item.Properties().rarity(BROWN_RARITY).food(
                    new FoodProperties.Builder().nutrition(4).saturationModifier(0.4f).alwaysEdible()
                            .effect(() -> new MobEffectInstance(ModEffects.THROAT_LOCK, 200, 0), 1.0f)
                            .effect(() -> new MobEffectInstance(ModEffects.REFRESHED, 600, 0), 1.0f)
                            .build())));
    public static final DeferredItem<Item> GOLDEN_BINLANG_SKEWER = ITEMS.register("golden_binlang_skewer",
            () -> new Item(new Item.Properties().rarity(BROWN_RARITY).food(
                    new FoodProperties.Builder().nutrition(4).saturationModifier(0.4f).alwaysEdible()
                            .effect(() -> new MobEffectInstance(ModEffects.REFRESHED, 1200, 0), 1.0f)
                            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, 600, 0), 1.0f)
                            .build())));
    public static final DeferredItem<BlockItem> BINLANG_PIE = ITEMS.register("binlang_pie",
            () -> new BlockItem(ModBlocks.BINLANG_PIE_BLOCK.get(), new Item.Properties().rarity(BROWN_RARITY)) {
                @Override
                public InteractionResult useOn(UseOnContext context) {
                    if (context.getPlayer() != null && context.getPlayer().isShiftKeyDown()) {
                        return super.useOn(context);
                    }
                    return InteractionResult.PASS;
                }
                @Override
                public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
                    return ItemUtils.startUsingInstantly(level, player, hand);
                }
            });
    public static final DeferredItem<Item> BINLANG_PIE_BOWL = ITEMS.register("binlang_pie_bowl",
            () -> new Item(new Item.Properties().rarity(BROWN_RARITY).stacksTo(16).food(
                    new FoodProperties.Builder()
                            .nutrition(12)
                            .saturationModifier(0.8f)
                            .alwaysEdible()
                            .effect(() -> new MobEffectInstance(ModEffects.REFRESHED, 1800, 0), 1.0f)
                            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1.0f)
                            .effect(() -> new MobEffectInstance(ModEffects.THROAT_LOCK, 200, 0), 1.0f)
                            .build())) {
                @Override
                public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
                    ItemStack result = super.finishUsingItem(stack, level, entity);
                    if (entity instanceof Player player && !player.getAbilities().instabuild) {
                        ItemStack bowl = new ItemStack(Items.BOWL);
                        if (result.isEmpty()) return bowl;
                        if (!player.getInventory().add(bowl)) {
                            player.drop(bowl, false);
                        }
                    }
                    return result;
                }
            });
    public static final DeferredItem<BlockItem> SUSHILANG_PLATE = ITEMS.register("sushilang_plate",
            () -> new BlockItem(ModBlocks.SUSHILANG_PLATE_BLOCK.get(), new Item.Properties().rarity(BROWN_RARITY)) {
                @Override
                public InteractionResult useOn(UseOnContext context) {
                    if (context.getPlayer() != null && context.getPlayer().isShiftKeyDown()) {
                        return super.useOn(context);
                    }
                    return InteractionResult.PASS;
                }
            });
    public static final DeferredItem<Item> STIR_FRIED_CHICKEN_WITH_BINLANG = ITEMS.register("stir_fried_chicken_with_binlang",
            () -> new Item(new Item.Properties().rarity(BROWN_RARITY)
                    .craftRemainder(Items.BOWL)
                    .food(new FoodProperties.Builder().nutrition(13).saturationModifier(0.8f).alwaysEdible()
                            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 6000, 0), 1.0f)
                            .effect(() -> new MobEffectInstance(ModEffects.REFRESHED, 3600, 0), 1.0f)
                            .build())));
    public static final DeferredItem<BlockItem> BINLANG_PLATTER = ITEMS.register("binlang_platter",
            () -> new BlockItem(ModBlocks.BINLANG_PLATTER_BLOCK.get(), new Item.Properties().rarity(BROWN_RARITY).food(
                    new FoodProperties.Builder().nutrition(10).saturationModifier(0.6f).alwaysEdible()
                            .effect(() -> new MobEffectInstance(ModEffects.THROAT_LOCK, 200, 0), 1.0f)
                            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 2400, 0), 1.0f)
                            .effect(() -> new MobEffectInstance(ModEffects.REFRESHED, 2400, 0), 1.0f)
                            .build())) {
                @Override
                public InteractionResult useOn(UseOnContext context) {
                    if (context.getPlayer() != null && context.getPlayer().isShiftKeyDown()) {
                        return super.useOn(context);
                    }
                    return InteractionResult.PASS;}});
    public static final DeferredItem<Item> STIR_FRIED_BINLANG_WITH_CHILI = ITEMS.register("stir_fried_binlang_with_chili",
            () -> new Item(new Item.Properties().rarity(BROWN_RARITY)
                    .craftRemainder(Items.BOWL)
                    .food(new FoodProperties.Builder().nutrition(10).saturationModifier(0.6f).alwaysEdible()
                            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1.0f)
                            .effect(() -> new MobEffectInstance(ModEffects.THROAT_LOCK, 100, 0), 1.0f)
                            .effect(() -> new MobEffectInstance(ModEffects.REFRESHED, 3600, 0), 1.0f)
                            .effect(() -> new MobEffectInstance(MobEffects.HUNGER, 600, 0), 1.0f)
                            .build())));
    public static final DeferredItem<Item> BINLANG_MIXED_NOODLES = ITEMS.register("binlang_mixed_noodles",
            () -> new Item(new Item.Properties().rarity(BROWN_RARITY)
                    .craftRemainder(Items.BOWL)
                    .food(new FoodProperties.Builder().nutrition(12).saturationModifier(0.7f).alwaysEdible()
                            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3000, 0), 1.0f)
                            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, 2400, 0), 1.0f)
                            .build())));

    //下界拓展类*********************
    private static Item.Properties purpleItem() {
        return new Item.Properties().rarity(Rarity.EPIC);}
    public static final DeferredItem<Item> NETHER_RED_FRUIT = ITEMS.register("nether_red_fruit",
            () -> new BlockItem(ModBlocks.NETHER_BINLANG_SAPLING.get(), new Item.Properties()) {
                @Override
                public Component getName(ItemStack stack) {
                    return super.getName(stack).copy().withStyle(ChatFormatting.LIGHT_PURPLE);}
                @Override
                public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.nether_red_fruit")
                            .withStyle(ChatFormatting.AQUA));}});
    public static final DeferredItem<Item> NETHER_ESSENCE = ITEMS.register("nether_essence",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE)) {
                @Override
                public Component getName(ItemStack stack) {
                    return super.getName(stack).copy().withStyle(ChatFormatting.LIGHT_PURPLE);}
                @Override
                public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.nether_essence")
                            .withStyle(ChatFormatting.AQUA));}});
    public static final DeferredItem<Item> NETHER_ESSENCE_BLOCK_ITEM = ITEMS.register("nether_essence_block",
            () -> new BlockItem(ModBlocks.NETHER_ESSENCE_BLOCK.get(), new Item.Properties().rarity(Rarity.RARE)) {
                @Override
                public Component getName(ItemStack stack) {
                    return super.getName(stack).copy().withStyle(ChatFormatting.LIGHT_PURPLE);}
                @Override
                public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.nether_essence")
                            .withStyle(ChatFormatting.AQUA));}});
    public static final DeferredItem<Item> NETHER_ESSENCE_INGOT = ITEMS.register("nether_essence_ingot",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE)) {
                @Override
                public Component getName(ItemStack stack) {
                    return super.getName(stack).copy().withStyle(ChatFormatting.LIGHT_PURPLE);}
                @Override
                public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.nether_essence")
                            .withStyle(ChatFormatting.AQUA));}});
    public static final DeferredItem<Item> ROASTED_NETHER_FRUIT = ITEMS.register("roasted_nether_fruit",
            () -> new Item(purpleItem()));
    public static final DeferredItem<Item> PROCESSED_NETHER_BINLANG_ZHA = ITEMS.register("processed_nether_binlang_zha",
            () -> new Item(purpleItem()));
    public static final DeferredItem<BucketItem> NETHER_BLAZING_BUCKET = ITEMS.register("nether_blazing_bucket",
            () -> new BucketItem(ModFluids.SOURCE_NETHER_BLAZING.get(),
                    new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)));
    public static final DeferredItem<Item> BLAZING_POWDER = ITEMS.register("blazing_powder",
            () -> new Item(purpleItem().food(new FoodProperties.Builder().nutrition(1).saturationModifier(0.1f).alwaysEdible().build())) {
                @Override
                public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
                    if (!level.isClientSide) {entity.setRemainingFireTicks(10);}return super.finishUsingItem(stack, level, entity);}});
    public static final DeferredItem<Item> NETHER_BINLANG = ITEMS.register("nether_binlang",
            () -> new Item(purpleItem().food(new FoodProperties.Builder().nutrition(1).saturationModifier(0.1f).alwaysEdible().build())) {
                @Override
                public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
                    if (!level.isClientSide) {
                        entity.setRemainingFireTicks(5);}return super.finishUsingItem(stack, level, entity);}});
    public static final DeferredItem<Item> NETHER_BINLANG_ZHA = ITEMS.register("nether_binlang_zha",
            () -> new Item(purpleItem().food(new FoodProperties.Builder().nutrition(1).saturationModifier(0.1f).alwaysEdible().build())) {
                @Override
                public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
                    if (!level.isClientSide) {
                        entity.setRemainingFireTicks(5);}return super.finishUsingItem(stack, level, entity);}});
    public static final DeferredItem<Item> CRUDE_NETHER_BINLANG = ITEMS.register("crude_nether_binlang",
            () -> new Item(purpleItem().food(new FoodProperties.Builder().nutrition(1).saturationModifier(0.1f).alwaysEdible().build())) {
                @Override
                public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
                    if (!level.isClientSide) {
                        entity.setRemainingFireTicks(5);}return super.finishUsingItem(stack, level, entity);}});
    public static final DeferredItem<Item> NETHER_BLAZING_WINE = ITEMS.register("nether_blazing_wine",
            () -> new Item(purpleItem().food(new FoodProperties.Builder().alwaysEdible().build())) {
                @Override public UseAnim getUseAnimation(ItemStack stack) { return UseAnim.DRINK; }
                @Override public SoundEvent getDrinkingSound() { return SoundEvents.GENERIC_DRINK; }
                @Override public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
                    if (!level.isClientSide) {
                        entity.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 1200, 9));
                        entity.setRemainingFireTicks(300);}
                    if (entity instanceof Player player && !player.getAbilities().instabuild) {
                        stack.shrink(1);
                        if (stack.isEmpty()) {
                            return new ItemStack(Items.GLASS_BOTTLE);}
                        if (!player.getInventory().add(new ItemStack(Items.GLASS_BOTTLE))) {
                            player.drop(new ItemStack(Items.GLASS_BOTTLE), false);}}return stack;}
                @Override
                public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.nether_blazing_wine")
                            .withStyle(ChatFormatting.AQUA));}});
    public static final DeferredItem<Item> BLAZING_FIBER_PAPER = ITEMS.register("blazing_fiber_paper",
            () -> new Item(new Item.Properties()) {
                @Override
                public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.blazing_fiber_paper")
                            .withStyle(net.minecraft.ChatFormatting.GREEN));}});
    public static final DeferredItem<Item> NETHER_MIXED_CLUMP = ITEMS.register("nether_mixed_clump",
            () -> new Item(new Item.Properties()) {
                @Override
                public Component getName(ItemStack stack) {
                    return Component.translatable(this.getDescriptionId()).withStyle(ChatFormatting.LIGHT_PURPLE);}
                @Override
                public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.nether_mixed_clump")
                            .withStyle(ChatFormatting.AQUA));}});
    public static final DeferredItem<Item> COMPRESSED_NETHER_BINLANG_ZHA_BLOCK_ITEM = ITEMS.register("compressed_nether_binlang_zha_block",
            () -> new BlockItem(ModBlocks.COMPRESSED_NETHER_BINLANG_ZHA_BLOCK.get(), purpleItem()));

    private static Item.Properties greenItem() {
        return new Item.Properties().rarity(Rarity.UNCOMMON);
    }

    public static final DeferredItem<Item> HUIWEIWANG_XINGHUANG = ITEMS.register("huiweiwang_xinghuang", () -> new Item(greenItem()));
    public static final DeferredItem<Item> HUIWEIWANG_NENLV = ITEMS.register("huiweiwang_nenlv", () -> new Item(greenItem()));
    public static final DeferredItem<Item> HUIWEIWANG_LIANGHUANG = ITEMS.register("huiweiwang_lianghuang", () -> new Item(greenItem()));
    public static final DeferredItem<Item> HUIWEIWANG_DAILV = ITEMS.register("huiweiwang_dailv", () -> new Item(greenItem()));
    public static final DeferredItem<Item> HUIWEIWANG_ZONGHENG = ITEMS.register("huiweiwang_zongheng", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem<Item> HUIWEIWANG_SHANHE = ITEMS.register("huiweiwang_shanhe", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem<Item> HUIWEIWANG_TIANXIA = ITEMS.register("huiweiwang_tianxia", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem<Item> HUIWEIWANG_QIANJUN = ITEMS.register("huiweiwang_qianjun", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem<Item> HUIWEIWANG_LONGXING = ITEMS.register("huiweiwang_longxing", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)) {
        @Override public boolean isFoil(ItemStack stack) { return true; }
        @Override public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.arecadelight.huiweiwang_longxing").withStyle(net.minecraft.ChatFormatting.AQUA).withStyle(net.minecraft.ChatFormatting.ITALIC));super.appendHoverText(stack, context, tooltip, flag);}});
    public static final DeferredItem<Item> UNWRAPPED_XINGHUANG = ITEMS.register("unwrapped_xinghuang", () -> new Item(greenItem()));
    public static final DeferredItem<Item> UNWRAPPED_NENLV = ITEMS.register("unwrapped_nenlv", () -> new Item(greenItem()));
    public static final DeferredItem<Item> UNWRAPPED_LIANGHUANG = ITEMS.register("unwrapped_lianghuang", () -> new Item(greenItem()));
    public static final DeferredItem<Item> UNWRAPPED_DAILV = ITEMS.register("unwrapped_dailv", () -> new Item(greenItem()));
    public static final DeferredItem<Item> UNWRAPPED_ZONGHENG = ITEMS.register("unwrapped_zongheng", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem<Item> UNWRAPPED_SHANHE = ITEMS.register("unwrapped_shanhe", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem<Item> UNWRAPPED_TIANXIA = ITEMS.register("unwrapped_tianxia", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem<Item> UNWRAPPED_QIANJUN = ITEMS.register("unwrapped_qianjun", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredItem<Item> UNWRAPPED_LONGXING = ITEMS.register("unwrapped_longxing", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)) {@Override public boolean isFoil(ItemStack stack) { return true; }});
    public static final DeferredItem<Item> BULK_XINGHUANG = ITEMS.register("bulk_xinghuang",
            () -> new Item(greenItem().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3f).alwaysEdible().build())));
    public static final DeferredItem<Item> BULK_NENLV = ITEMS.register("bulk_nenlv",
            () -> new Item(greenItem().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3f).alwaysEdible().build())));
    public static final DeferredItem<Item> BULK_LIANGHUANG = ITEMS.register("bulk_lianghuang",
            () -> new Item(greenItem().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3f).alwaysEdible().build())));
    public static final DeferredItem<Item> BULK_DAILV = ITEMS.register("bulk_dailv",
            () -> new Item(greenItem().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3f).alwaysEdible().build())));
    public static final DeferredItem<Item> BULK_ZONGHENG = ITEMS.register("bulk_zongheng",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE).food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3f).alwaysEdible().build())));
    public static final DeferredItem<Item> BULK_SHANHE = ITEMS.register("bulk_shanhe",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE).food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3f).alwaysEdible().build())));
    public static final DeferredItem<Item> BULK_TIANXIA = ITEMS.register("bulk_tianxia",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE).food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3f).alwaysEdible().build())));
    public static final DeferredItem<Item> BULK_QIANJUN = ITEMS.register("bulk_qianjun",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE).food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3f).alwaysEdible().build())));
    public static final DeferredItem<Item> BULK_LONGXING = ITEMS.register("bulk_longxing",
            () -> new Item(new Item.Properties().rarity(Rarity.EPIC).food(new FoodProperties.Builder().nutrition(5).saturationModifier(0.5f).alwaysEdible().build())) {
                @Override public boolean isFoil(ItemStack stack) { return true; }
                @Override public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.huiweiwang_longxing").withStyle(net.minecraft.ChatFormatting.AQUA).withStyle(net.minecraft.ChatFormatting.ITALIC));super.appendHoverText(stack, context, tooltip, flag);}});
    public static final DeferredItem<Item> MOLTEN_HEART = ITEMS.register("molten_heart", () -> new Item(new Item.Properties().rarity(Rarity.EPIC).fireResistant()) {
        @Override
        public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.arecadelight.molten_heart")
                    .withStyle(net.minecraft.ChatFormatting.AQUA));super.appendHoverText(stack, context, tooltip, flag);}
        @Override
        public net.minecraft.network.chat.Component getName(ItemStack stack) {
            return net.minecraft.network.chat.Component.translatable(this.getDescriptionId()).withStyle(net.minecraft.ChatFormatting.GOLD);}});
    //下界炽焰系列物品注册********************
    public static final DeferredItem<Item> NETHER_BLAZING_UPGRADE_SMITHING_TEMPLATE = ITEMS.register("nether_blazing_upgrade_smithing_template",
            () -> new Item(new Item.Properties().rarity(Rarity.EPIC)) {
                @Override
                public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.smithing_template").withStyle(ChatFormatting.GRAY));
                    tooltip.add(Component.empty());
                    tooltip.add(Component.translatable("tooltip.arecadelight.ancient_essence_upgrade").withStyle(ChatFormatting.GRAY));
                    tooltip.add(Component.translatable("tooltip.arecadelight.nether_essence_ingot_input").withStyle(ChatFormatting.AQUA));
                    super.appendHoverText(stack, context, tooltip, flag);
                }
            });
    public static final DeferredItem<Item> NETHER_BLAZING_SWORD = ITEMS.register("nether_blazing_sword",
            () -> new SwordItem(ModTiers.NETHER_BLAZING, new Item.Properties().rarity(Rarity.EPIC).fireResistant()) {
                @Override public Component getName(ItemStack stack) { return super.getName(stack).copy().withStyle(ChatFormatting.DARK_PURPLE); }
                @Override
                public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.nether_blazing_equipment").withStyle(ChatFormatting.AQUA)); }
                @Override public void inventoryTick(ItemStack stack, Level level, Entity entity, int slot, boolean selected) {
                    if (!level.isClientSide && selected && entity instanceof LivingEntity living) {
                        living.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1, true, false, true));
                    }
                }
            });
    public static final DeferredItem<Item> NETHER_BLAZING_PICKAXE = ITEMS.register("nether_blazing_pickaxe",
            () -> new PickaxeItem(ModTiers.NETHER_BLAZING, new Item.Properties().rarity(Rarity.EPIC).fireResistant()) {
                @Override public Component getName(ItemStack stack) { return super.getName(stack).copy().withStyle(ChatFormatting.DARK_PURPLE); }
                @Override public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.nether_blazing_equipment").withStyle(ChatFormatting.AQUA)); }
                @Override public void inventoryTick(ItemStack stack, Level level, Entity entity, int slot, boolean selected) {
                    if (!level.isClientSide && selected && entity instanceof LivingEntity living) {
                        living.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1, true, false, true));
                    }
                }
            });
    public static final DeferredItem<Item> NETHER_BLAZING_AXE = ITEMS.register("nether_blazing_axe",
            () -> new AxeItem(ModTiers.NETHER_BLAZING, new Item.Properties().rarity(Rarity.EPIC).fireResistant()) {
                @Override public Component getName(ItemStack stack) { return super.getName(stack).copy().withStyle(ChatFormatting.DARK_PURPLE); }
                @Override public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.nether_blazing_equipment").withStyle(ChatFormatting.AQUA)); }
                @Override public void inventoryTick(ItemStack stack, Level level, Entity entity, int slot, boolean selected) {
                    if (!level.isClientSide && selected && entity instanceof LivingEntity living) {
                        living.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1, true, false, true));
                    }
                }
            });
    public static final DeferredItem<Item> NETHER_BLAZING_SHOVEL = ITEMS.register("nether_blazing_shovel",
            () -> new ShovelItem(ModTiers.NETHER_BLAZING, new Item.Properties().rarity(Rarity.EPIC).fireResistant()) {
                @Override public Component getName(ItemStack stack) { return super.getName(stack).copy().withStyle(ChatFormatting.DARK_PURPLE); }
                @Override public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.nether_blazing_equipment").withStyle(ChatFormatting.AQUA)); }
                @Override public void inventoryTick(ItemStack stack, Level level, Entity entity, int slot, boolean selected) {
                    if (!level.isClientSide && selected && entity instanceof LivingEntity living) {
                        living.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1, true, false, true));
                    }
                }
            });
    public static final DeferredItem<Item> NETHER_BLAZING_HOE = ITEMS.register("nether_blazing_hoe",
            () -> new HoeItem(ModTiers.NETHER_BLAZING, new Item.Properties().rarity(Rarity.EPIC).fireResistant()) {
                @Override public Component getName(ItemStack stack) { return super.getName(stack).copy().withStyle(ChatFormatting.DARK_PURPLE); }
                @Override public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.arecadelight.nether_blazing_equipment").withStyle(ChatFormatting.AQUA)); }
                @Override public void inventoryTick(ItemStack stack, Level level, Entity entity, int slot, boolean selected) {
                    if (!level.isClientSide && selected && entity instanceof LivingEntity living) {
                        living.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1, true, false, true));
                    }
                }
            });
    public static class NetherBlazingArmorItem extends ArmorItem {
        public NetherBlazingArmorItem(Type type, Properties properties) {
            super(ModArmorMaterials.NETHER_BLAZING, type, properties);
        }
        @Override
        public int getEnchantmentValue() {
            return 25;
        }
        @Override
        public Component getName(ItemStack stack) {
            return super.getName(stack).copy().withStyle(ChatFormatting.DARK_PURPLE);
        }
        @Override
        public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.arecadelight.nether_blazing_equipment").withStyle(ChatFormatting.AQUA));
        }

        @Override
        public void inventoryTick(ItemStack stack, Level level, Entity entity, int slot, boolean selected) {
            if (!level.isClientSide && entity instanceof Player player && slot == 39 - this.getType().getSlot().getIndex()) {
                if (hasFullSet(player)) {
                    player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 40, 0, true, false, true));
                    player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false, true));
                    player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, true, false, true));
                }
            }
        }
        private boolean hasFullSet(Player player) {
            for (ItemStack armor : player.getArmorSlots()) {
                if (!(armor.getItem() instanceof NetherBlazingArmorItem)) return false;
            }
            return true;
        }
    }
    public static final DeferredItem<ArmorItem> NETHER_BLAZING_HELMET = ITEMS.register("nether_blazing_helmet",
            () -> new NetherBlazingArmorItem(ArmorItem.Type.HELMET, new Item.Properties().rarity(Rarity.EPIC).fireResistant()));

    public static final DeferredItem<ArmorItem> NETHER_BLAZING_CHESTPLATE = ITEMS.register("nether_blazing_chestplate",
            () -> new NetherBlazingArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties().rarity(Rarity.EPIC).fireResistant()));

    public static final DeferredItem<ArmorItem> NETHER_BLAZING_LEGGINGS = ITEMS.register("nether_blazing_leggings",
            () -> new NetherBlazingArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties().rarity(Rarity.EPIC).fireResistant()));

    public static final DeferredItem<ArmorItem> NETHER_BLAZING_BOOTS = ITEMS.register("nether_blazing_boots",
            () -> new NetherBlazingArmorItem(ArmorItem.Type.BOOTS, new Item.Properties().rarity(Rarity.EPIC).fireResistant()));





    //************************************************************************************
public static class DaguoCrossbowItem extends CrossbowItem {
    public DaguoCrossbowItem(Properties p) {
        super(p);
    }

    private static List<ItemStack> getCustomChargedProjectiles(ItemStack stack) {
        ChargedProjectiles charged = stack.get(DataComponents.CHARGED_PROJECTILES);
        if (charged == null || charged.isEmpty()) return java.util.Collections.emptyList();
        return new java.util.ArrayList<>(charged.getItems());
    }

    private static float getCustomPowerForTime(int useTime, ItemStack stack, LivingEntity entity) {
        float f = (float)useTime / (float)getChargeDuration(stack, entity);
        return f > 1.0F ? 1.0F : f;
    }

    private static void performShot(Level level, LivingEntity shooter, InteractionHand hand, ItemStack crossbow, ItemStack ammo, float pitch, boolean isCreative, float speed, float inaccuracy, float angle) {
        if (!level.isClientSide) {
            boolean isFirework = ammo.is(Items.FIREWORK_ROCKET);
            Projectile projectile;
            if (isFirework) {
                projectile = new FireworkRocketEntity(level, ammo, shooter, shooter.getX(), shooter.getEyeY() - 0.15D, shooter.getZ(), true);
            } else {
                ArrowItem arrowitem = (ArrowItem)(ammo.getItem() instanceof ArrowItem ? ammo.getItem() : Items.ARROW);
                AbstractArrow abstractarrow = arrowitem.createArrow(level, ammo, shooter, crossbow);
                if (isCreative || angle != 0.0F) {
                    abstractarrow.pickup = AbstractArrow.Pickup.CREATIVE_ONLY;
                }
                projectile = abstractarrow;
            }

            Vec3 lookVec = shooter.getViewVector(1.0F);
            Vector3f velocity = lookVec.toVector3f();

            if (angle != 0.0F) {
                Quaternionf quaternionf = new Quaternionf().rotationAxis(angle * ((float)Math.PI / 180F), 0, 1, 0);
                velocity.rotate(quaternionf);
            }

            projectile.shoot((double)velocity.x(), (double)velocity.y(), (double)velocity.z(), speed, inaccuracy);

            crossbow.hurtAndBreak(isFirework ? 3 : 1, shooter, EquipmentSlot.MAINHAND);
            level.addFreshEntity(projectile);
            level.playSound(null, shooter.getX(), shooter.getY(), shooter.getZ(), SoundEvents.CROSSBOW_SHOOT, SoundSource.PLAYERS, 1.0F, pitch);
        }
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);
        if (CrossbowItem.isCharged(itemstack)) {
            List<ItemStack> list = getCustomChargedProjectiles(itemstack);
            if (!list.isEmpty()) {
                if (!level.isClientSide) {
                    ItemStack projectileToShoot = list.get(0);

                    performShot(level, player, hand, itemstack, projectileToShoot, 1.0F, player.getAbilities().instabuild, 3.15F, 1.0F, 0.0F);

                    list.remove(0);
                    itemstack.set(DataComponents.CHARGED_PROJECTILES,
                            list.isEmpty() ? ChargedProjectiles.EMPTY : ChargedProjectiles.of(list));
                }
            }
            return InteractionResultHolder.consume(itemstack);
        }
        return super.use(level, player, hand);
    }

    @Override
    public void releaseUsing(ItemStack stack, Level level, LivingEntity entity, int timeLeft) {
        int i = this.getUseDuration(stack, entity) - timeLeft;
        float f = getCustomPowerForTime(i, stack, entity);

        if (f >= 1.0F && !CrossbowItem.isCharged(stack) && entity instanceof Player player) {
            ItemStack ammo = player.getProjectile(stack);
            if (!ammo.isEmpty()) {
                int countToLoad = Math.min(ammo.getCount(), 3);
                List<ItemStack> list = com.google.common.collect.Lists.newArrayList();
                for (int j = 0; j < countToLoad; j++) {
                    list.add(ammo.copy());
                }

                if (!player.getAbilities().instabuild) {
                    ammo.shrink(countToLoad);
                }

                stack.set(DataComponents.CHARGED_PROJECTILES, ChargedProjectiles.of(list));

                level.playSound(null, player.getX(), player.getY(), player.getZ(),
                        SoundEvents.CROSSBOW_LOADING_END, SoundSource.PLAYERS, 1.0F, 1.0F);
            }
        }
    }
    class ModBowItem extends BowItem {
        private final Supplier<Item> repairMaterial;
        public ModBowItem(Properties props, Supplier<Item> repairMaterial) {
            super(props);
            this.repairMaterial = repairMaterial;
        }
        @Override
        public boolean isValidRepairItem(ItemStack stack, ItemStack repair) {
            return repair.is(repairMaterial.get()) || super.isValidRepairItem(stack, repair);
        }
    }

    class ModCrossbowItem extends CrossbowItem {
        private final Supplier<Item> repairMaterial;
        public ModCrossbowItem(Properties props, Supplier<Item> repairMaterial) {
            super(props);
            this.repairMaterial = repairMaterial;
        }
        @Override
        public boolean isValidRepairItem(ItemStack stack, ItemStack repair) {
            return repair.is(repairMaterial.get()) || super.isValidRepairItem(stack, repair);
        }
    }

        private static float getShootingPower(ItemStack stack) {
            ChargedProjectiles charged = stack.get(DataComponents.CHARGED_PROJECTILES);
            if (charged != null && !charged.isEmpty()) {
                return charged.getItems().stream().anyMatch(s -> s.is(Items.FIREWORK_ROCKET)) ? 1.6F : 3.15F;
            }
            return 3.15F;
        }
    }

    public static class BinlangBowItem extends BowItem {
        public BinlangBowItem(Properties p) { super(p); }
    }
}
