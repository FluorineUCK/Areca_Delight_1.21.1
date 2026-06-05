package asia.zehao.arecadelight.item;

import asia.zehao.arecadelight.ArecaDelight;
import asia.zehao.arecadelight.ModItems;
import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class ModArmorMaterials {
    public static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS =
            DeferredRegister.create(Registries.ARMOR_MATERIAL, ArecaDelight.MODID);

    // 压缩槟榔套 - 耐久13-16*15, 保护2-6, 附魔9
    private static final Map<ArmorItem.Type, Integer> COMPRESSED_BINLANG_DURABILITY = 
        Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
            map.put(ArmorItem.Type.HELMET, 13 * 15);
            map.put(ArmorItem.Type.CHESTPLATE, 15 * 15);
            map.put(ArmorItem.Type.LEGGINGS, 16 * 15);
            map.put(ArmorItem.Type.BOOTS, 11 * 15);
        });

    private static final Map<ArmorItem.Type, Integer> COMPRESSED_BINLANG_PROTECTION = 
        Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
            map.put(ArmorItem.Type.HELMET, 2);
            map.put(ArmorItem.Type.CHESTPLATE, 5);
            map.put(ArmorItem.Type.LEGGINGS, 6);
            map.put(ArmorItem.Type.BOOTS, 2);
        });

    // 大果合金套 - 耐久13-16*33, 保护3-8, 附魔15
    private static final Map<ArmorItem.Type, Integer> DAGUO_ALLOY_DURABILITY = 
        Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
            map.put(ArmorItem.Type.HELMET, 13 * 33);
            map.put(ArmorItem.Type.CHESTPLATE, 15 * 33);
            map.put(ArmorItem.Type.LEGGINGS, 16 * 33);
            map.put(ArmorItem.Type.BOOTS, 11 * 33);
    });

    private static final Map<ArmorItem.Type, Integer> DAGUO_ALLOY_PROTECTION = 
        Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
            map.put(ArmorItem.Type.HELMET, 3);
            map.put(ArmorItem.Type.CHESTPLATE, 8);
            map.put(ArmorItem.Type.LEGGINGS, 6);
            map.put(ArmorItem.Type.BOOTS, 3);
        });

    // 远古精华套 - 耐久13-16*37, 保护5-10, 附魔20, 防火
    private static final Map<ArmorItem.Type, Integer> ANCIENT_ESSENCE_DURABILITY = 
        Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
            map.put(ArmorItem.Type.HELMET, 13 * 37);
            map.put(ArmorItem.Type.CHESTPLATE, 15 * 37);
            map.put(ArmorItem.Type.LEGGINGS, 16 * 37);
            map.put(ArmorItem.Type.BOOTS, 11 * 37);
    });

    private static final Map<ArmorItem.Type, Integer> ANCIENT_ESSENCE_PROTECTION = 
        Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
            map.put(ArmorItem.Type.HELMET, 5);
            map.put(ArmorItem.Type.CHESTPLATE, 10);
            map.put(ArmorItem.Type.LEGGINGS, 8);
            map.put(ArmorItem.Type.BOOTS, 5);
    });

    // ========== 新增 NETHER_BLAZING 套 ==========
    private static final Map<ArmorItem.Type, Integer> NETHER_BLAZING_DURABILITY = 
        Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
            map.put(ArmorItem.Type.HELMET, 13 * 40);
            map.put(ArmorItem.Type.CHESTPLATE, 15 * 40);
            map.put(ArmorItem.Type.LEGGINGS, 16 * 40);
            map.put(ArmorItem.Type.BOOTS, 11 * 40);
        });

    private static final Map<ArmorItem.Type, Integer> NETHER_BLAZING_PROTECTION = 
        Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
            map.put(ArmorItem.Type.HELMET, 7);
            map.put(ArmorItem.Type.CHESTPLATE, 12);
            map.put(ArmorItem.Type.LEGGINGS, 10);
            map.put(ArmorItem.Type.BOOTS, 7);
    });

    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> COMPRESSED_BINLANG = 
        ARMOR_MATERIALS.register("compressed_binlang",
            () -> new ArmorMaterial(
                COMPRESSED_BINLANG_PROTECTION,
                9,
                SoundEvents.ARMOR_EQUIP_IRON,
                () -> Ingredient.of(ModItems.YASUO_DAGUO.get()),
                List.of(new ArmorMaterial.Layer(
                    ResourceLocation.fromNamespaceAndPath(ArecaDelight.MODID, "compressed_binlang"))),
                0.0F, 0.0F
            ));

    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> DAGUO_ALLOY = 
        ARMOR_MATERIALS.register("daguo_alloy",
            () -> new ArmorMaterial(
                DAGUO_ALLOY_PROTECTION,
                15,
                SoundEvents.ARMOR_EQUIP_DIAMOND,
                () -> Ingredient.of(ModItems.DAGUO_ALLOY_INGOT.get()),
                List.of(new ArmorMaterial.Layer(
                    ResourceLocation.fromNamespaceAndPath(ArecaDelight.MODID, "daguo_alloy"))),
                2.0F, 0.0F
            ));

    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> ANCIENT_ESSENCE = 
        ARMOR_MATERIALS.register("ancient_essence",
            () -> new ArmorMaterial(
                ANCIENT_ESSENCE_PROTECTION,
                20,
                SoundEvents.ARMOR_EQUIP_NETHERITE,
                () -> Ingredient.of(ModItems.ANCIENT_ESSENCE_INGOT.get()),
                List.of(new ArmorMaterial.Layer(
                    ResourceLocation.fromNamespaceAndPath(ArecaDelight.MODID, "ancient_essence"))),
                3.0F, 0.1F
            ));

    // ========== 注册 NETHER_BLAZING ==========
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> NETHER_BLAZING = 
        ARMOR_MATERIALS.register("nether_blazing",
            () -> new ArmorMaterial(
                NETHER_BLAZING_PROTECTION,
                25,
                SoundEvents.ARMOR_EQUIP_NETHERITE,
                () -> Ingredient.of(ModItems.NETHER_ESSENCE_INGOT.get()),
                List.of(new ArmorMaterial.Layer(
                    ResourceLocation.fromNamespaceAndPath(ArecaDelight.MODID, "nether_blazing"))),
                6.0F, 0.3F
            ));

    public static int getDurability(DeferredHolder<ArmorMaterial, ArmorMaterial> material, ArmorItem.Type type) {
        if (material == COMPRESSED_BINLANG) return COMPRESSED_BINLANG_DURABILITY.get(type);
        if (material == DAGUO_ALLOY) return DAGUO_ALLOY_DURABILITY.get(type);
        if (material == ANCIENT_ESSENCE) return ANCIENT_ESSENCE_DURABILITY.get(type);
        if (material == NETHER_BLAZING) return NETHER_BLAZING_DURABILITY.get(type);

        throw new IllegalArgumentException("Unknown armor material: " + material.getId());
    }

    public static void register(IEventBus bus) {
        ARMOR_MATERIALS.register(bus);
    }
}