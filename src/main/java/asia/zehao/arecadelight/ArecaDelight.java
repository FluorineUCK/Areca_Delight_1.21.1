package asia.zehao.arecadelight;

import asia.zehao.arecadelight.block.entity.ModEntities;
import asia.zehao.arecadelight.client.renderer.entity.BinlangGuardRenderer;
import asia.zehao.arecadelight.effect.ModEffects;
import asia.zehao.arecadelight.entity.BinlangGuardEntity;
import asia.zehao.arecadelight.item.ModArmorMaterials;
import asia.zehao.arecadelight.loot.ModLootModifiers;
import asia.zehao.arecadelight.villager.ModVillagers;
import asia.zehao.arecadelight.recipe.DaguoWorkstationRecipe;
import asia.zehao.arecadelight.recipe.ModRecipes;
import com.mojang.logging.LogUtils;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;

@Mod(ArecaDelight.MODID)
public class ArecaDelight {
    public static final String MODID = "arecadelight";
    public static final Logger LOGGER = LogUtils.getLogger();


    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> ARECADELIGHT_TAB = CREATIVE_MODE_TABS.register("arecadelight_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.HECHENG_TIANXIA.get()))
                    .title(Component.translatable("creativetab.arecadelight_tab"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.HECHENG_TIANXIA.get());
                        output.accept(ModItems.GOUJU_BINLANG.get());
                        output.accept(ModItems.JINGPIN_DAGUO.get());
                        output.accept(ModItems.JINDAO.get());
                        output.accept(ModItems.DAGUO_200_BAG.get());
                        output.accept(ModItems.DAGUO_1000_BAG.get());
                        output.accept(ModItems.DAGUO_5000_BAG.get());
                        output.accept(ModItems.HECHENG_10000.get());
                        output.accept(ModItems.GIFT_HECHENG_10000.get());
                        output.accept(ModItems.SANZHUANG_HECHENG_TIANXIA.get());
                        output.accept(ModItems.SANZHUANG_GOUJU_BINLANG.get());
                        output.accept(ModItems.SANZHUANG_JINGPIN_DAGUO.get());
                        output.accept(ModItems.SANZHUANG_JINDAO.get());
                        output.accept(ModItems.SANZHUANG_200.get());
                        output.accept(ModItems.SANZHUANG_1000.get());
                        output.accept(ModItems.SANZHUANG_5000.get());
                        output.accept(ModItems.SANZHUANG_HECHENG_10000.get());
                        output.accept(ModItems.PACK_YUANGU_HECHENG_TIANXIA_C.get());
                        output.accept(ModItems.PACK_YUANGU_HECHENG_TIANXIA_B.get());
                        output.accept(ModItems.PACK_YUANGU_HECHENG_TIANXIA_A.get());
                        output.accept(ModItems.PACK_YUANGU_HECHENG_TIANXIA_S.get());
                        output.accept(ModItems.PACK_MINT.get());
                        output.accept(ModItems.PACK_TEA.get());
                        output.accept(ModItems.PACK_REWEIWANG.get());
                        output.accept(ModItems.PACK_SMOKE.get());
                        output.accept(ModItems.BULK_YUANGU_HECHENG_TIANXIA_C.get());
                        output.accept(ModItems.BULK_YUANGU_HECHENG_TIANXIA_B.get());
                        output.accept(ModItems.BULK_YUANGU_HECHENG_TIANXIA_A.get());
                        output.accept(ModItems.BULK_YUANGU_HECHENG_TIANXIA_S.get());
                        output.accept(ModItems.BULK_MINT.get());
                        output.accept(ModItems.BULK_TEA.get());
                        output.accept(ModItems.BULK_REWEIWANG.get());
                        output.accept(ModItems.BULK_SMOKE.get());
                        output.accept(ModItems.ANCIENT_SUGAR_COATED_DAGUO.get());
                        output.accept(ModItems.ANCIENT_POPPING_BEAD_DAGUO.get());
                        output.accept(ModItems.SIMPLE_ANCIENT_DAGUO.get());
                        output.accept(ModItems.JIANYI_DAGUO.get());
                        output.accept(ModItems.EXPLOSIVE_DAGUO.get());
                        output.accept(ModItems.SUGAR_COATED_DAGUO.get());
                        output.accept(ModItems.PICKLED_DAGUO.get());
                        output.accept(ModItems.GOLDEN_BINLANG.get());
                        output.accept(ModItems.HE_ZHI_ZUI.get());
                        output.accept(ModItems.BINLANG_CARROT.get());
                        output.accept(ModItems.BINLANG_APPLE.get());
                        output.accept(ModItems.ENCHANTED_BINLANG_APPLE.get());
                        output.accept(ModItems.DAGUO.get());
                        output.accept(ModItems.BINLANG.get());
                        output.accept(ModItems.QING_BINLANG.get());
                        output.accept(ModItems.ANCIENT_DAGUO.get());
                        output.accept(ModItems.ANTIQUE_BINLANG.get());
                        output.accept(ModItems.ANCIENT_BINLANG.get());
                        output.accept(ModItems.CRUDE_ANCIENT_BINLANG.get());
                        output.accept(ModItems.ANCIENT_BINLANG_ZHA.get());
                        output.accept(ModItems.PROCESSED_ANCIENT_BINLANG_ZHA.get());
                        output.accept(ModItems.PACKAGING_PAPER.get());
                        output.accept(ModItems.BINLANG_OIL_BUCKET.get());
                        output.accept(ModItems.CUZHI_DAGUO.get());
                        output.accept(ModBlocks.DAGUO_WORKSTATION.get());
                        output.accept(ModItems.BINLANG_LOG.get());
                        output.accept(ModItems.BINLANG_LEAVES_ITEM.get());
                        output.accept(ModItems.SCULK_POWDER.get());
                        output.accept(ModItems.MIXED_ANCIENT_DEBRIS.get());
                        output.accept(ModItems.COMPRESSED_ANCIENT_BINLANG.get());
                        output.accept(ModItems.SHIHUI_FEN.get());
                        output.accept(ModItems.YASUO_DAGUO.get());
                        output.accept(ModItems.UNPACKED_HECHENG_TIANXIA.get());
                        output.accept(ModItems.UNPACKED_GOUJU_BINLANG.get());
                        output.accept(ModItems.UNPACKED_JINGPIN_DAGUO.get());
                        output.accept(ModItems.UNPACKED_JINDAO.get());
                        output.accept(ModItems.UNPACKED_DAGUO_200.get());
                        output.accept(ModItems.UNPACKED_DAGUO_1000.get());
                        output.accept(ModItems.UNPACKED_DAGUO_5000.get());
                        output.accept(ModItems.UNPACKED_HECHENG_10000.get());
                        output.accept(ModItems.UNPACKED_YUANGU_HECHENG_TIANXIA_C.get());
                        output.accept(ModItems.UNPACKED_YUANGU_HECHENG_TIANXIA_B.get());
                        output.accept(ModItems.UNPACKED_YUANGU_HECHENG_TIANXIA_A.get());
                        output.accept(ModItems.UNPACKED_YUANGU_HECHENG_TIANXIA_S.get());
                        output.accept(ModItems.UNPACKED_MINT.get());
                        output.accept(ModItems.UNPACKED_TEA.get());
                        output.accept(ModItems.UNPACKED_REWEIWANG.get());
                        output.accept(ModItems.UNPACKED_SMOKE.get());
                        output.accept(ModItems.BINLANG_ZHA.get());
                        output.accept(ModItems.PROCESSED_BINLANG_ZHA.get());
                        output.accept(ModBlocks.BINLANG_ZHA_COMPRESSED_BLOCK.get());
                        output.accept(ModBlocks.COMPRESSED_ANCIENT_ZHA_BLOCK.get());
                        output.accept(ModItems.CRUDE_DAGUO_ALLOY.get());
                        output.accept(ModItems.CRUDE_ANCIENT_ESSENCE.get());
                        output.accept(ModItems.DAGUO_ALLOY_NUGGET.get());
                        output.accept(ModItems.DAGUO_ALLOY_INGOT.get());
                        output.accept(ModItems.DAGUO_ALLOY_BLOCK_ITEM.get());
                        output.accept(ModItems.ANCIENT_ESSENCE.get());
                        output.accept(ModItems.ANCIENT_ESSENCE_INGOT.get());
                        output.accept(ModItems.ANCIENT_ESSENCE_BLOCK_ITEM.get());
                        output.accept(ModItems.YASUO_DAGUO_SWORD.get());
                        output.accept(ModItems.COMPRESSED_BINLANG_AXE.get());
                        output.accept(ModItems.COMPRESSED_BINLANG_PICKAXE.get());
                        output.accept(ModItems.COMPRESSED_BINLANG_SHOVEL.get());
                        output.accept(ModItems.COMPRESSED_BINLANG_HOE.get());
                        output.accept(ModItems.DAGUO_ALLOY_SWORD.get());
                        output.accept(ModItems.DAGUO_ALLOY_AXE.get());
                        output.accept(ModItems.DAGUO_ALLOY_PICKAXE.get());
                        output.accept(ModItems.DAGUO_ALLOY_SHOVEL.get());
                        output.accept(ModItems.DAGUO_ALLOY_HOE.get());
                        output.accept(ModItems.ANCIENT_ESSENCE_SWORD.get());
                        output.accept(ModItems.ANCIENT_ESSENCE_PICKAXE.get());
                        output.accept(ModItems.ANCIENT_ESSENCE_AXE.get());
                        output.accept(ModItems.ANCIENT_ESSENCE_SHOVEL.get());
                        output.accept(ModItems.ANCIENT_ESSENCE_HOE.get());
                        output.accept(ModItems.MIXED_CRYSTAL_CLUSTER.get());
                        output.accept(ModItems.COMPRESSED_BINLANG_CLUSTER.get());
                        output.accept(ModItems.RARE_GEMS_CLUSTER.get());
                        output.accept(ModItems.COMPRESSED_BINLANG_BOW.get());
                        output.accept(ModItems.DAGUO_ALLOY_CROSSBOW.get());
                        output.accept(ModItems.ANCIENT_ESSENCE_UPGRADE_SMITHING_TEMPLATE.get());
                        output.accept(ModItems.COMPRESSED_BINLANG_HELMET.get());
                        output.accept(ModItems.COMPRESSED_BINLANG_CHESTPLATE.get());
                        output.accept(ModItems.COMPRESSED_BINLANG_LEGGINGS.get());
                        output.accept(ModItems.COMPRESSED_BINLANG_BOOTS.get());
                        output.accept(ModItems.DAGUO_ALLOY_HELMET.get());
                        output.accept(ModItems.DAGUO_ALLOY_CHESTPLATE.get());
                        output.accept(ModItems.DAGUO_ALLOY_LEGGINGS.get());
                        output.accept(ModItems.DAGUO_ALLOY_BOOTS.get());
                        output.accept(ModItems.ANCIENT_ESSENCE_HELMET.get());
                        output.accept(ModItems.ANCIENT_ESSENCE_CHESTPLATE.get());
                        output.accept(ModItems.ANCIENT_ESSENCE_LEGGINGS.get());
                        output.accept(ModItems.ANCIENT_ESSENCE_BOOTS.get());
                        output.accept(ModItems.CHOUJIANG_QUAN.get());
                        output.accept(ModItems.HIGH_LEVEL_TICKET.get());
                        output.accept(ModItems.COMPRESSED_BINLANG_ZHA_FURNACE_ITEM.get());
                        output.accept(ModItems.KAI_KOU_QI.get());
                        output.accept(ModItems.COMPRESSED_DAGUO_ARROW.get());
                        output.accept(ModItems.BINLANG_FERTILIZER.get());
                        // 农夫乐事联动食品
                        output.accept(ModItems.BINLANG_POWDER.get());
                        output.accept(ModItems.BINLANG_DOUGH.get());
                        output.accept(ModItems.RAW_BINLANG_PASTA.get());
                        output.accept(ModItems.BINLANG_BREAD.get());
                        output.accept(ModItems.BINLANG_SKEWER.get());
                        output.accept(ModItems.BINLANG_DUMPLING.get());
                        output.accept(ModItems.BINLANG_FRIED_RICE.get());
                        output.accept(ModItems.BINLANG_VEGGIE_ROLL.get());
                        output.accept(ModItems.CREAM_BINLANG_BREAD.get());
                        output.accept(ModItems.BIN_AMERICANO.get());
                        output.accept(ModItems.BINLANG_SUSHI.get());
                        output.accept(ModItems.ANCIENT_BINLANG_SUSHI.get());
                        output.accept(ModItems.GOLDEN_BINLANG_SUSHI.get());
                        output.accept(ModItems.ANCIENT_BINLANG_SKEWER.get());
                        output.accept(ModItems.GOLDEN_BINLANG_SKEWER.get());
                        output.accept(ModItems.QINGGUO_SALAD.get());
                        output.accept(ModItems.ANCIENT_DAGUO_SALAD.get());
                        output.accept(ModBlocks.BINLANG_PIE_BLOCK.get());
                        output.accept(ModItems.BINLANG_PIE_BOWL.get());
                        output.accept(ModBlocks.SUSHILANG_PLATE_BLOCK.get());
                        output.accept(ModItems.STIR_FRIED_CHICKEN_WITH_BINLANG.get());
                        output.accept(ModBlocks.BINLANG_PLATTER_BLOCK.get());
                        output.accept(ModItems.STIR_FRIED_BINLANG_WITH_CHILI.get());
                        output.accept(ModItems.BINLANG_MIXED_NOODLES.get());
                        output.accept(ModBlocks.BINLANG_FRIED_EGG_BLOCK.get());
                        output.accept(ModItems.BINLANG_SANDWICH.get());

                        output.accept(ModItems.ANCIENT_ESSENCE_UPGRADE_SMITHING_TEMPLATE.get());
                        output.accept(ModItems.NETHER_BLAZING_UPGRADE_SMITHING_TEMPLATE.get());
                        output.accept(ModItems.COMPRESSED_BINLANG_HELMET.get());
                        output.accept(ModItems.COMPRESSED_BINLANG_CHESTPLATE.get());
                        output.accept(ModItems.COMPRESSED_BINLANG_LEGGINGS.get());
                        output.accept(ModItems.COMPRESSED_BINLANG_BOOTS.get());
                        output.accept(ModItems.DAGUO_ALLOY_HELMET.get());
                        output.accept(ModItems.DAGUO_ALLOY_CHESTPLATE.get());
                        output.accept(ModItems.DAGUO_ALLOY_LEGGINGS.get());
                        output.accept(ModItems.DAGUO_ALLOY_BOOTS.get());
                        output.accept(ModItems.ANCIENT_ESSENCE_HELMET.get());
                        output.accept(ModItems.ANCIENT_ESSENCE_CHESTPLATE.get());
                        output.accept(ModItems.ANCIENT_ESSENCE_LEGGINGS.get());
                        output.accept(ModItems.ANCIENT_ESSENCE_BOOTS.get());
                        output.accept(ModItems.NETHER_BLAZING_HELMET.get());
                        output.accept(ModItems.NETHER_BLAZING_CHESTPLATE.get());
                        output.accept(ModItems.NETHER_BLAZING_LEGGINGS.get());
                        output.accept(ModItems.NETHER_BLAZING_BOOTS.get());
                        output.accept(ModItems.MOLTEN_HEART.get());
                        output.accept(ModItems.NETHER_RED_FRUIT.get());
                        output.accept(ModItems.NETHER_ESSENCE.get());
                        output.accept(ModItems.NETHER_ESSENCE_INGOT.get());
                        output.accept(ModItems.NETHER_ESSENCE_BLOCK_ITEM.get());

                        output.accept(ModItems.HUIWEIWANG_XINGHUANG.get());
                        output.accept(ModItems.HUIWEIWANG_NENLV.get());
                        output.accept(ModItems.HUIWEIWANG_LIANGHUANG.get());
                        output.accept(ModItems.HUIWEIWANG_DAILV.get());
                        output.accept(ModItems.HUIWEIWANG_SHANHE.get());
                        output.accept(ModItems.HUIWEIWANG_QIANJUN.get());
                        output.accept(ModItems.HUIWEIWANG_ZONGHENG.get());
                        output.accept(ModItems.HUIWEIWANG_TIANXIA.get());
                        output.accept(ModItems.HUIWEIWANG_LONGXING.get());

                        output.accept(ModItems.UNWRAPPED_XINGHUANG.get());
                        output.accept(ModItems.UNWRAPPED_NENLV.get());
                        output.accept(ModItems.UNWRAPPED_LIANGHUANG.get());
                        output.accept(ModItems.UNWRAPPED_DAILV.get());
                        output.accept(ModItems.UNWRAPPED_ZONGHENG.get());
                        output.accept(ModItems.UNWRAPPED_SHANHE.get());
                        output.accept(ModItems.UNWRAPPED_TIANXIA.get());
                        output.accept(ModItems.UNWRAPPED_QIANJUN.get());
                        output.accept(ModItems.UNWRAPPED_LONGXING.get());

                        output.accept(ModItems.NETHER_BLAZING_SWORD.get());
                        output.accept(ModItems.NETHER_BLAZING_PICKAXE.get());
                        output.accept(ModItems.NETHER_BLAZING_AXE.get());
                        output.accept(ModItems.NETHER_BLAZING_SHOVEL.get());
                        output.accept(ModItems.NETHER_BLAZING_HOE.get());
                        output.accept(ModItems.BLAZING_POWDER.get());
                        output.accept(ModItems.NETHER_BLAZING_WINE.get());


                    })
                    .build());

    public ArecaDelight(IEventBus modEventBus, ModContainer modContainer) {
        // 注册配置
        modContainer.registerConfig(net.neoforged.fml.config.ModConfig.Type.COMMON, Config.SPEC);

        ModArmorMaterials.ARMOR_MATERIALS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModEntities.ENTITIES.register(modEventBus);
        ModBlocks.BLOCKS.register(modEventBus);
        ModFluids.FLUID_TYPES.register(modEventBus);
        ModFluids.FLUIDS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);
        ModBlockEntities.BLOCK_ENTITIES.register(modEventBus);
        ModEffects.EFFECTS.register(modEventBus);
        ModVillagers.POI_TYPES.register(modEventBus);
        ModVillagers.VILLAGER_PROFESSIONS.register(modEventBus);
        ModRecipes.SERIALIZERS.register(modEventBus);
        ModRecipes.TYPES.register(modEventBus);
        ModLootModifiers.register(modEventBus);
        ModMenuTypes.MENUS.register(modEventBus);
        ModSounds.SOUND_EVENTS.register(modEventBus);
        ModAttachments.ATTACHMENT_TYPES.register(modEventBus);

        modEventBus.addListener(this::addCreative);
        modEventBus.addListener(this::commonSetup);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == net.minecraft.world.item.CreativeModeTabs.INGREDIENTS) {
            event.accept(ModItems.BINLANG);
            event.accept(ModItems.DAGUO);
        }
    }

    public static void entityAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.BINLANG_GUARD.get(), BinlangGuardEntity.createAttributes().build());
    }

    @EventBusSubscriber(modid = ArecaDelight.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public class ClientModEvents {

        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            event.enqueueWork(() -> {
                EntityRenderers.register(ModEntities.BINLANG_GUARD.get(), BinlangGuardRenderer::new);
            });
        }
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info("Areca Delight 已准备就绪！");

        event.enqueueWork(() -> {
            net.minecraft.world.level.block.ComposterBlock.COMPOSTABLES.put(ModItems.BINLANG_LEAVES_ITEM.get(), 0.3F);
            net.minecraft.world.level.block.ComposterBlock.COMPOSTABLES.put(ModItems.QING_BINLANG.get(), 0.6F);
            net.minecraft.world.level.block.ComposterBlock.COMPOSTABLES.put(ModItems.ANCIENT_DAGUO.get(), 0.6F);
        });
    }


}
