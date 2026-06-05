package asia.zehao.arecadelight.event;

import asia.zehao.arecadelight.ModBlocks;
import asia.zehao.arecadelight.ModItems;
import asia.zehao.arecadelight.block.entity.ModEntities;
import asia.zehao.arecadelight.effect.ModEffects;
import asia.zehao.arecadelight.entity.BinlangGuardEntity;
import asia.zehao.arecadelight.villager.ModVillagers;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import asia.zehao.arecadelight.ArecaDelight;
import asia.zehao.arecadelight.ModAttachments;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.living.*;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import java.util.List;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.event.entity.player.CriticalHitEvent;
import net.neoforged.fml.util.ObfuscationReflectionHelper;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.ZombieVillager;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.ai.gossip.GossipType;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import asia.zehao.arecadelight.item.ModArmorMaterials;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.village.VillagerTradesEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

import java.util.*;

@EventBusSubscriber(modid = ArecaDelight.MODID)
public class ModEvents {

    private static final List<Block> VANILLA_LEAVES = Arrays.asList(
            Blocks.OAK_LEAVES, Blocks.SPRUCE_LEAVES, Blocks.BIRCH_LEAVES,
            Blocks.JUNGLE_LEAVES, Blocks.ACACIA_LEAVES, Blocks.DARK_OAK_LEAVES,
            Blocks.MANGROVE_LEAVES, Blocks.AZALEA_LEAVES, Blocks.FLOWERING_AZALEA_LEAVES,
            Blocks.CHERRY_LEAVES
    );

    private static final Map<UUID, List<Long>> eatHistory = new HashMap<>();

    @SubscribeEvent
    public static void onUseItemStart(LivingEntityUseItemEvent.Start event) {
        if (event.getEntity() instanceof Player player && event.getItem().get(DataComponents.FOOD) != null) {
            Level level = player.level();
                        long currentTime = level.getGameTime();
            long lastTip = player.getData(ModAttachments.LAST_ULCER_TIP_TIME);

            int extra = 0;
            boolean shouldTip = (currentTime - lastTip) > 120; // 6秒冷却

            if (player.hasEffect(ModEffects.ULCER_V2)) {
                extra = 40;
                if (level.isClientSide && shouldTip) {
                    player.displayClientMessage(Component.literal("§c(口腔溃疡剧烈疼痛！咀嚼极其困难！)"), true);
                    player.setData(ModAttachments.LAST_ULCER_TIP_TIME, currentTime);
                }
            } else if (player.hasEffect(ModEffects.ULCER_V1)) {
                extra = 20;
                if (level.isClientSide && shouldTip) {
                    player.displayClientMessage(Component.literal("§e(口腔溃疡隐隐作痛，嚼东西变慢了...)"), true);
                    player.setData(ModAttachments.LAST_ULCER_TIP_TIME, currentTime);
                }
            }
            if (extra > 0) event.setDuration(event.getDuration() + extra);
        }
    }

    @SubscribeEvent
    public static void onFinishUsing(LivingEntityUseItemEvent.Finish event) {
        if (!(event.getEntity() instanceof Player player)) return;
        ItemStack stack = event.getItem();
                Level level = player.level();
        long currentTime = level.getGameTime();
        UUID uuid = player.getUUID();

        if (player.hasEffect(ModEffects.ULCER_V2)) {
            player.hurt(player.damageSources().generic(), 3.0f);
            if (player.level().isClientSide) {
                player.displayClientMessage(Component.literal("§c§l"), true);
            }
        }

        boolean isDaguo = isDaguo(stack);
        boolean isAncient = isAncientSeries(stack);

        boolean is5000 = stack.is(ModItems.SANZHUANG_5000.get()) ||
                stack.is(ModItems.DAGUO_5000_BAG.get()) ||
                stack.is(ModItems.SANZHUANG_HECHENG_10000.get());


        if (isDaguo || is5000) {

            if (is5000) {

                boolean hadAilment = player.getData(ModAttachments.EVER_HAD_ULCER) ||
                        player.hasEffect(ModEffects.ULCER_V1) ||
                        player.hasEffect(ModEffects.ULCER_V2) ||
                        player.hasEffect(ModEffects.ADDICTION_V1) ||
                        player.hasEffect(ModEffects.ADDICTION_V2);

                player.removeEffect(ModEffects.ULCER_V1);
                player.removeEffect(ModEffects.ULCER_V2);
                player.removeEffect(ModEffects.ADDICTION_V1);
                player.removeEffect(ModEffects.ADDICTION_V2);

                player.setData(ModAttachments.EVER_HAD_ULCER, false);
                player.setData(ModAttachments.ADDICTION_TIMER, 0);
                player.setData(ModAttachments.LAST_DAGUO_TIME, 0L);
                player.removeData(ModAttachments.DEATH_COUNTDOWN);
                player.setData(ModAttachments.TOTAL_DAGUO_EATEN, 0);

                eatHistory.remove(uuid);

                if (hadAilment) {
                    player.displayClientMessage(Component.literal("§a§l吃完顶级果你感觉好多了"), true);
                } else {
                    player.displayClientMessage(Component.literal("§e§l顶级果的力量缓解了你的痛苦，你感觉没那么难受了"), true);
                }

                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 12000, 7));
                player.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 100, 0));
                player.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 12000, 9));
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 12000, 3));
                player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 1200, 3));
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 300, 4));
                return;
            }

            eatHistory.putIfAbsent(uuid, new ArrayList<>());
            List<Long> times = eatHistory.get(uuid);
            long nowMs = System.currentTimeMillis();

            times.removeIf(t -> (nowMs - t) > 60000);

            times.add(nowMs);

            long count30s = times.stream().filter(t -> (nowMs - t) <= 30000).count();
            long count60s = times.size();

            if (count60s >= 30) {
                player.addEffect(new MobEffectInstance(ModEffects.ULCER_V2, 6000, 0, false, true, true));
                player.setData(ModAttachments.EVER_HAD_ULCER, true);
                player.setData(ModAttachments.LAST_DAGUO_TIME, currentTime);
            } else if (count30s >= 16 && !player.hasEffect(ModEffects.ULCER_V2)) {
                player.addEffect(new MobEffectInstance(ModEffects.ULCER_V1, 6000, 0, false, true, true));
                player.setData(ModAttachments.EVER_HAD_ULCER, true);
                player.setData(ModAttachments.LAST_DAGUO_TIME, currentTime);
            }
            if (player.hasEffect(ModEffects.ADDICTION_V1) || player.hasEffect(ModEffects.ADDICTION_V2) || player.getData(ModAttachments.EVER_HAD_ULCER)) {
                player.setData(ModAttachments.LAST_DAGUO_TIME, currentTime);
                player.removeEffect(ModEffects.ADDICTION_V1);
                player.removeEffect(ModEffects.ADDICTION_V2);
            }
            int totalEaten = player.getData(ModAttachments.TOTAL_DAGUO_EATEN) + 1;
            player.setData(ModAttachments.TOTAL_DAGUO_EATEN, totalEaten);
            if (totalEaten == 20) player.displayClientMessage(Component.literal("§e(你感受不到你的喉咙了)"), true);
            else if (totalEaten == 40) player.displayClientMessage(Component.literal("§6(你感受到吃东西变费力了)"), true);
            else if (totalEaten == 75) player.displayClientMessage(Component.literal("§c(你能感受到口腔正在解体)"), true);
            else if (totalEaten == 100) player.displayClientMessage(Component.literal("§4(你已经无法完全张开嘴了)"), true);
            else if (totalEaten == 125) player.displayClientMessage(Component.literal("§4§l(你的口腔已经完全张不开了)"), true);
            else if (totalEaten >= 150) {
                if (player.getData(ModAttachments.DEATH_COUNTDOWN) <= 0L) {
                    player.sendSystemMessage(Component.literal("§4§l(你患上无法治疗的绝症！)").withStyle(s -> s.withBold(true).withColor(0xAA0000)));
                    player.setData(ModAttachments.DEATH_COUNTDOWN, currentTime + 200L); // 10秒后暴毙haha
                    player.setData(ModAttachments.DIED_BY_ADDICTION, true);
                }
            }
            if (isDaguo && !isAncientSeries(stack) && stack.getItem() != ModItems.HE_ZHI_ZUI.get()) {
                if (stack.getItem() != ModItems.BINLANG_ZHA.get() && stack.getItem() != ModItems.ANCIENT_BINLANG_ZHA.get()) {
                    if (!player.getAbilities().instabuild) {
                        player.addItem(new ItemStack(ModItems.BINLANG_ZHA.get()));
                    }
                }
            }
            boolean isNether = isNetherSeries(stack);
            if (isNether && !player.getAbilities().instabuild) {
                player.addItem(new ItemStack(ModItems.NETHER_BINLANG_ZHA.get()));
            }

//槟榔食用后获得效果配置，默认吃大果给渣111

            boolean isBinlangFood = false;

            if (stack.is(ModItems.SANZHUANG_200.get())) {
                player.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 3000, 2));
                player.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 3000, 2));
                player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 3000, 0));
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 3000, 1));
                player.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 3000, 0));
                isBinlangFood = true;
            } else if (stack.is(ModItems.SANZHUANG_HECHENG_TIANXIA.get())) {
                player.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 1200, 1));
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 1200, 0));
                player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 1200, 1));
                isBinlangFood = true;
            } else if (stack.is(ModItems.SANZHUANG_JINDAO.get())) {
                player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 800, 0));
                player.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 800, 0));
                isBinlangFood = true;
            } else if (stack.is(ModItems.SANZHUANG_GOUJU_BINLANG.get())) {
                player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 800, 0));
                player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 800, 0));
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 800, 1));
                isBinlangFood = true;
            } else if (stack.is(ModItems.BINLANG_ZHA.get())) {
                player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 100, 0));
                isBinlangFood = false;
            } else if (stack.is(ModItems.BINLANG_CARROT.get())) {
                player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 200, 0));
                player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 1200, 1));
                isBinlangFood = true;
            } else if (stack.is(ModItems.BINLANG_APPLE.get())) {
                player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 200, 0));
                player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 2400, 2));
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 2400, 0));
                isBinlangFood = true;
            } else if (stack.is(ModItems.ENCHANTED_BINLANG_APPLE.get())) {
                player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 100, 0));
                player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 3600, 3));
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 3600, 0));
                player.addEffect(new MobEffectInstance(ModEffects.EXCITEMENT, 3600, 0));
                isBinlangFood = true;
            } else if (stack.is(ModItems.SANZHUANG_HECHENG_10000.get())) {
                player.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 8000, 9));
                player.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 8000, 4));
                player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 200, 0));
                player.addEffect(new MobEffectInstance(ModEffects.EXCITEMENT, 3600, 0));
                isBinlangFood = true;
            } else if (stack.is(ModItems.HE_ZHI_ZUI.get())) {
                player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 200, 0));
                player.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 12000, 9));
                player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 12000, 20));
                player.getPersistentData().putInt("HeZhiZuiTimer", 12000);
                isBinlangFood = false;
            } else if (stack.is(ModItems.JIANYI_DAGUO.get())) {
                player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 100, 0));
                player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 600, 0));
                isBinlangFood = true;
            } else if (stack.is(ModItems.SANZHUANG_JINGPIN_DAGUO.get())) {
                player.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 600, 1));
                player.addEffect(new MobEffectInstance(MobEffects.JUMP, 600, 0));
                isBinlangFood = true;
            } else if (stack.is(ModItems.EXPLOSIVE_DAGUO.get())) {
                player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 200, 0));
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 600, 0));
                player.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 1800, 1));
                isBinlangFood = true;
            } else if (stack.is(ModItems.SUGAR_COATED_DAGUO.get())) {
                player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 1200, 0));
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 1200, 0));
                player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 100, 0));
                isBinlangFood = true;
            } else if (stack.is(ModItems.PICKLED_DAGUO.get())) {
                player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 200, 0));
                player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 200, 0));
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 600, 0));
                isBinlangFood = true;
            } else if (stack.is(ModItems.GOLDEN_BINLANG.get())) {
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1800, 1));
                player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 2400, 4));
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 200, 2));
                isBinlangFood = true;
            } else if (stack.is(ModItems.SANZHUANG_1000.get())) {
                player.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 6000, 6));
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 6000, 3));
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 600, 2));
                isBinlangFood = true;
            } else {
                player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 600, 0));
                player.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 600, 0));
                isBinlangFood = true;
            }  if (stack.is(ModItems.BULK_XINGHUANG.get())) {
                player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 1800, 0));
                player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 1800, 2));
                player.addEffect(new MobEffectInstance(ModEffects.BATHED_IN_FIRE, 1200, 0));
                isBinlangFood = true;
            } else if (stack.is(ModItems.BULK_NENLV.get())) {
                player.addEffect(new MobEffectInstance(ModEffects.THROAT_LOCK, 200, 0));
                player.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 1800, 0));
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 1200, 0));
                player.addEffect(new MobEffectInstance(ModEffects.BATHED_IN_FIRE, 1200, 0));
                isBinlangFood = true;
            } else if (stack.is(ModItems.BULK_LIANGHUANG.get())) {
                player.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 3000, 1));
                player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 2400, 0));
                player.addEffect(new MobEffectInstance(ModEffects.BATHED_IN_FIRE, 1200, 1));
                isBinlangFood = true;
            } else if (stack.is(ModItems.BULK_DAILV.get())) {
                player.addEffect(new MobEffectInstance(MobEffects.HEAL, 1, 4));
                player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 1200, 1));
                player.addEffect(new MobEffectInstance(ModEffects.BATHED_IN_FIRE, 1200, 1));
                isBinlangFood = true;
            } else if (stack.is(ModItems.BULK_SHANHE.get())) {
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 600, 4));
                player.addEffect(new MobEffectInstance(MobEffects.HEAL, 1, 4));
                player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 3600, 0));
                player.addEffect(new MobEffectInstance(ModEffects.BATHED_IN_FIRE, 3200, 3));
                player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 3000, 7));
                player.addEffect(new MobEffectInstance(ModEffects.THROAT_LOCK, 100, 0));
                isBinlangFood = true;
            } else if (stack.is(ModItems.BULK_QIANJUN.get())) {
                player.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 3600, 8));
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 3600, 3));
                player.addEffect(new MobEffectInstance(ModEffects.BATHED_IN_FIRE, 3000, 3));
                player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 6000, 0));
                player.addEffect(new MobEffectInstance(ModEffects.THROAT_LOCK, 100, 0));
                isBinlangFood = true;
            } else if (stack.is(ModItems.BULK_ZONGHENG.get())) {
                player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 4800, 2));
                player.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 6000, 0));
                player.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 4800, 3));
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 7200, 3));
                player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 4800, 11));
                player.addEffect(new MobEffectInstance(ModEffects.THROAT_LOCK, 100, 0));
                player.addEffect(new MobEffectInstance(ModEffects.BATHED_IN_FIRE, 3600, 4));
                isBinlangFood = true;
            } else if (stack.is(ModItems.BULK_TIANXIA.get())) {
                player.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 5600, 15));
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 5600, 5));
                player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 12000, 0));
                player.addEffect(new MobEffectInstance(ModEffects.BATHED_IN_FIRE, 6000, 5));
                player.addEffect(new MobEffectInstance(ModEffects.EXCITEMENT, 4800, 0));
                player.addEffect(new MobEffectInstance(ModEffects.THROAT_LOCK, 100, 0));
                isBinlangFood = true;
            } else if (stack.is(ModItems.BULK_LONGXING.get())) {
                player.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 100, 1));
                player.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 8400, 23));
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 8400, 7));
                player.addEffect(new MobEffectInstance(ModEffects.BATHED_IN_FIRE, 6000, 6));
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 600, 9));
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1200, 9));
                player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 9600, 19));
                player.addEffect(new MobEffectInstance(ModEffects.EXCITEMENT, 6000, 0));
                player.addEffect(new MobEffectInstance(ModEffects.THROAT_LOCK, 200, 0));
                isBinlangFood = true;
            }

        }
//金苹果治愈逻辑
        if (stack.is(Items.GOLDEN_APPLE) || stack.is(Items.ENCHANTED_GOLDEN_APPLE)) {
            boolean healed = false;
            if (stack.is(Items.GOLDEN_APPLE) && player.hasEffect(ModEffects.ULCER_V1)) {
                player.removeEffect(ModEffects.ULCER_V1);
                healed = true;
            } else if (stack.is(Items.ENCHANTED_GOLDEN_APPLE)) {
                if (player.hasEffect(ModEffects.ULCER_V1) || player.hasEffect(ModEffects.ULCER_V2)) {
                    player.removeEffect(ModEffects.ULCER_V1);
                    player.removeEffect(ModEffects.ULCER_V2);
                    healed = true;
                }
            }
            if (healed) {
                player.displayClientMessage(Component.literal("§6(金苹果缓解了口腔不适，你感觉好多了)"), true);
                player.setData(ModAttachments.ADDICTION_TIMER, 0);


                eatHistory.remove(uuid);
            }
        }

    }

    @SubscribeEvent
    public static void onArmorTick(LivingEvent.LivingJumpEvent event) {
        if (event.getEntity() instanceof Player player) {
            if (hasFullNetherBlazingSet(player)) {
                if (!player.hasEffect(MobEffects.DAMAGE_RESISTANCE)) {
                    player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 200, 1, false, false, true));
                }
                if (!player.hasEffect(MobEffects.FIRE_RESISTANCE)) {
                    player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 200, 0, false, false, true));
                }
                if (!player.hasEffect(MobEffects.REGENERATION)) {
                    player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 200, 0, false, false, true));
                }
            }
        }
    }
    private static boolean hasFullNetherBlazingSet(Player player) {
        ItemStack helmet = player.getItemBySlot(EquipmentSlot.HEAD);
        ItemStack chestplate = player.getItemBySlot(EquipmentSlot.CHEST);
        ItemStack leggings = player.getItemBySlot(EquipmentSlot.LEGS);
        ItemStack boots = player.getItemBySlot(EquipmentSlot.FEET);

        return !helmet.isEmpty() && helmet.getItem() == ModItems.NETHER_BLAZING_HELMET.get() &&
                !chestplate.isEmpty() && chestplate.getItem() == ModItems.NETHER_BLAZING_CHESTPLATE.get() &&
                !leggings.isEmpty() && leggings.getItem() == ModItems.NETHER_BLAZING_LEGGINGS.get() &&
                !boots.isEmpty() && boots.getItem() == ModItems.NETHER_BLAZING_BOOTS.get();
    }

    @SubscribeEvent
    public static void onBlazingSwordAttack(LivingIncomingDamageEvent event) {
        if (event.getEntity() instanceof LivingEntity attacker) {
            if (attacker.getMainHandItem().getItem() == ModItems.NETHER_BLAZING_SWORD.get()) {
                LivingEntity target = event.getEntity();
                target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 200, 1));
                target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 200, 4));
            }
        }
    }

    //大果合金守卫召唤逻辑

    @EventBusSubscriber(modid = ArecaDelight.MODID, bus = EventBusSubscriber.Bus.GAME)
    public class BossSummonListener {

        @SubscribeEvent
        public static void onBossSummon(BlockEvent.EntityPlaceEvent event) {
            BlockState placedState = event.getPlacedBlock();
            if (event.getLevel() instanceof Level level) {
                if (placedState.is(ModBlocks.ANCIENT_ESSENCE_BLOCK.get())) {
                    BlockPos headPos = event.getPos();
                    BlockPos neckPos = headPos.below();
                    BlockPos bottomPos = headPos.below(2);

                    if (isAlloy(level, neckPos) && isAlloy(level, bottomPos)) {
                        boolean summoned = false;
                        BlockPos side1 = null;
                        BlockPos side2 = null;

                        if (isAlloy(level, neckPos.west()) && isAlloy(level, neckPos.east())) {
                            side1 = neckPos.west();
                            side2 = neckPos.east();
                            summoned = true;
                        } else if (isAlloy(level, neckPos.north()) && isAlloy(level, neckPos.south())) {
                            side1 = neckPos.north();
                            side2 = neckPos.south();
                            summoned = true;
                        }

                        if (summoned) {
                            // 清除组成结构的所有方块
                            level.setBlock(headPos, Blocks.AIR.defaultBlockState(), 3);
                            level.setBlock(neckPos, Blocks.AIR.defaultBlockState(), 3);
                            level.setBlock(bottomPos, Blocks.AIR.defaultBlockState(), 3);
                            level.setBlock(side1, Blocks.AIR.defaultBlockState(), 3);
                            level.setBlock(side2, Blocks.AIR.defaultBlockState(), 3);

                            if (!level.isClientSide) {
                                BinlangGuardEntity boss = ModEntities.BINLANG_GUARD.get().create(level);
                                if (boss != null) {
                                    boss.moveTo(headPos.getX() + 0.5D, headPos.getY() - 1.0D, headPos.getZ() + 0.5D, 0.0F, 0.0F);
                                    level.addFreshEntity(boss);
                                }
                            }
                        }
                    }
                }
            }
        }

        private static boolean isAlloy(Level level, BlockPos pos) {
            return level.getBlockState(pos).is(ModBlocks.DAGUO_ALLOY_BLOCK.get());
        }
    }

    // 实体属性注册（MOD 总线）
    @EventBusSubscriber(modid = ArecaDelight.MODID, bus = EventBusSubscriber.Bus.MOD)
    public class ModBusEvents {
        @SubscribeEvent
        public static void onEntityAttributes(EntityAttributeCreationEvent event) {
            event.put(ModEntities.BINLANG_GUARD.get(), BinlangGuardEntity.createAttributes().build());
        }
    }
    
//渣渣给予判断逻辑
    private static boolean isDaguo(ItemStack stack) {
    Item item = stack.getItem();
    boolean isNormal = (item == ModItems.DAGUO.get() || item == ModItems.SANZHUANG_200.get() ||
            item == ModItems.SANZHUANG_1000.get() || item == ModItems.SANZHUANG_5000.get() ||
            item == ModItems.SANZHUANG_HECHENG_TIANXIA.get() || item == ModItems.SANZHUANG_GOUJU_BINLANG.get() ||
            item == ModItems.SANZHUANG_JINGPIN_DAGUO.get() || item == ModItems.SANZHUANG_JINDAO.get() ||
            item == ModItems.HECHENG_TIANXIA.get() || item == ModItems.GOUJU_BINLANG.get() ||
            item == ModItems.JINGPIN_DAGUO.get() || item == ModItems.JINDAO.get() ||
            item == ModItems.JIANYI_DAGUO.get() || item == ModItems.CUZHI_DAGUO.get() ||
            item == ModItems.HE_ZHI_ZUI.get() || item == ModItems.ENCHANTED_BINLANG_APPLE.get() ||
            item == ModItems.BINLANG_APPLE.get() || item == ModItems.EXPLOSIVE_DAGUO.get() ||
            item == ModItems.SUGAR_COATED_DAGUO.get() || item == ModItems.PICKLED_DAGUO.get() ||
            item == ModItems.GOLDEN_BINLANG.get() || item == ModItems.BINLANG_CARROT.get() ||
            item == ModItems.SANZHUANG_HECHENG_10000.get());
    return isNormal || isAncientSeries(stack) || isNetherSeries(stack);
}

    private static boolean isAncientSeries(ItemStack stack) {
        Item item = stack.getItem();
        return item == ModItems.BULK_MINT.get() || item == ModItems.BULK_TEA.get() ||
                item == ModItems.BULK_REWEIWANG.get() || item == ModItems.BULK_SMOKE.get() ||
                item == ModItems.BULK_YUANGU_HECHENG_TIANXIA_C.get() || item == ModItems.BULK_YUANGU_HECHENG_TIANXIA_B.get() ||
                item == ModItems.BULK_YUANGU_HECHENG_TIANXIA_A.get() || item == ModItems.BULK_YUANGU_HECHENG_TIANXIA_S.get() ||
                item == ModItems.ANCIENT_POPPING_BEAD_DAGUO.get() || item == ModItems.ANCIENT_SUGAR_COATED_DAGUO.get() ||
                item == ModItems.SIMPLE_ANCIENT_DAGUO.get() || item == ModItems.ANCIENT_BINLANG.get() ||
                item == ModItems.CRUDE_ANCIENT_BINLANG.get();
    }

    private static boolean isNetherSeries(ItemStack stack) {
        Item item = stack.getItem();
        return item == ModItems.BULK_XINGHUANG.get() || item == ModItems.BULK_NENLV.get() ||
                item == ModItems.BULK_LIANGHUANG.get() || item == ModItems.BULK_DAILV.get()||
                item == ModItems.BULK_ZONGHENG.get() || item == ModItems.BULK_SHANHE.get() ||
                item == ModItems.BULK_TIANXIA.get() || item == ModItems.BULK_QIANJUN.get() ||
                item == ModItems.NETHER_BINLANG.get() ||item == ModItems.CRUDE_NETHER_BINLANG.get() ||
                item == ModItems.BULK_LONGXING.get();
    }

    //远古大果类食用效果逻辑
    @SubscribeEvent
    public static void onFoodEaten(LivingEntityUseItemEvent.Finish event) {
        if (event.getEntity() instanceof Player player) {
            ItemStack stack = event.getItem();
            Level level = player.level();
            if (isDaguo(stack)) {
                                int count = player.getData(ModAttachments.DAGUO_EAT_COUNT) + 1;
                player.setData(ModAttachments.DAGUO_EAT_COUNT, count);

                if (count >= 10) {
                    player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 400, 0));

                }

            }
            boolean giveAncientZha = false;

        if (stack.is(ModItems.BULK_MINT.get())) {
            player.addEffect(new MobEffectInstance(MobEffects.LUCK, 1400, 1));
            player.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 1400, 0));
            giveAncientZha = true;


        }
        else if (stack.is(ModItems.BULK_TEA.get())) {
            player.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 2200, 1));
            player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 2200, 1));
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 800, 0));
            giveAncientZha = true;

        }
        else if (stack.is(ModItems.BULK_REWEIWANG.get())) {
            player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 1400, 1));
            player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 1400, 0));
            player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 1400, 1));
            giveAncientZha = true;

        }
        else if (stack.is(ModItems.BULK_SMOKE.get())) {
            player.addEffect(new MobEffectInstance(MobEffects.JUMP, 2000, 0));
            player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 2000, 0));
            player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 2000, 1));
            giveAncientZha = true;

        }
        else if (stack.is(ModItems.BULK_YUANGU_HECHENG_TIANXIA_C.get())) {
                player.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 4600, 3));
                player.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 4600, 2));
                player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 4600, 0));
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 4600, 1));
                player.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 4600, 0));
            player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 2000, 6));
                giveAncientZha = true;

        }
        else if (stack.is(ModItems.BULK_YUANGU_HECHENG_TIANXIA_B.get())) {
                player.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 6000, 4));
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 6000, 2));
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 600, 1));
                player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 6000, 0));
                giveAncientZha = true;

        }
        else if (stack.is(ModItems.BULK_YUANGU_HECHENG_TIANXIA_A.get())) {
            player.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 7800, 7));
            player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 7800, 4));
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 600, 2));
            player.addEffect(new MobEffectInstance(ModEffects.EXCITEMENT, 7800, 0));
            player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 2000, 9));
            giveAncientZha = true;

        }
        else if (stack.is(ModItems.BULK_YUANGU_HECHENG_TIANXIA_S.get())) {
            player.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 9600, 11));
            player.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 9600, 4));
            player.addEffect(new MobEffectInstance(ModEffects.EXCITEMENT, 9600, 0));
            player.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 9600, 6));
            player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 9600, 5));
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 600, 3));
            player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 5000, 14));
            giveAncientZha = true;

            }
        else if (stack.is(ModItems.SIMPLE_ANCIENT_DAGUO.get())) {
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 600, 0));
            player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 100, 0));
            giveAncientZha = true;

        }
        else if (stack.is(ModItems.ANCIENT_SUGAR_COATED_DAGUO.get())) {
            player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 1200, 0));
            player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 1200, 0));
            player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 100, 0));
            giveAncientZha = true;

        }
        else if (stack.is(ModItems.ANCIENT_POPPING_BEAD_DAGUO.get())) {
            player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 600, 1));
            player.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 1800, 2));
            player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 200, 0));
            giveAncientZha = true;

        }
        else if (stack.is(ModItems.CRUDE_ANCIENT_BINLANG.get())) {
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 100, 0));
            giveAncientZha = true;

        }
        else if (stack.is(ModItems.ANCIENT_BINLANG.get())) {
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 100, 0));
            giveAncientZha = true;

        }
        else if (stack.is(ModItems.ANCIENT_BINLANG_ZHA.get())) {
            player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 100, 0));
            giveAncientZha = false;

        }


        if (giveAncientZha && !player.getAbilities().instabuild) {
            ItemStack zhaStack = new ItemStack(ModItems.ANCIENT_BINLANG_ZHA.get());
            if (!player.getInventory().add(zhaStack)) {
                player.drop(zhaStack, false);
            }
        }

    }
}

    //猪人槟榔交易逻辑******************************************************
    @SubscribeEvent
    public static void onPiglinPickup(net.neoforged.neoforge.event.entity.living.LivingEquipmentChangeEvent event) {
        if (!event.getEntity().level().isClientSide && event.getEntity() instanceof net.minecraft.world.entity.monster.piglin.Piglin piglin) {
            ItemStack held = event.getTo();
            if (!held.isEmpty()) {
                String type = "";
                if (held.is(ModItems.SANZHUANG_200.get()) || held.is(ModItems.BULK_YUANGU_HECHENG_TIANXIA_C.get())) {
                    type = "200";
                }
                else if (held.is(ModItems.SANZHUANG_1000.get()) || held.is(ModItems.BULK_YUANGU_HECHENG_TIANXIA_B.get())) {
                    type = "1000";
                }
                else if (held.is(ModItems.SANZHUANG_5000.get()) || held.is(ModItems.BULK_YUANGU_HECHENG_TIANXIA_A.get())) {
                    type = "5000";
                }
                else if (held.is(ModItems.SANZHUANG_HECHENG_10000.get()) || held.is(ModItems.BULK_YUANGU_HECHENG_TIANXIA_S.get())) {
                    type = "10000";
                }

                if (!type.isEmpty()) {
                    piglin.setData(ModAttachments.PIGLIN_BARTER_TYPE, type);
                }
            }
        }
    }

    @SubscribeEvent
    public static void onPiglinBarterLoot(EntityJoinLevelEvent event) {
        if (!event.getLevel().isClientSide && event.getEntity() instanceof net.minecraft.world.entity.item.ItemEntity itemEntity) {
            if (itemEntity.getOwner() instanceof net.minecraft.world.entity.monster.piglin.Piglin piglin) {
                if (!!piglin.getData(ModAttachments.PIGLIN_BARTER_TYPE).isEmpty()) return;
                String type = piglin.getData(ModAttachments.PIGLIN_BARTER_TYPE);
                RandomSource random = piglin.level().getRandom();
                List<ItemStack> rewards = new java.util.ArrayList<>();
                int roll = random.nextInt(100);

                if (type.equals("200")) {
                    Item[] loot = {Items.BLACKSTONE, Items.GRAVEL, Items.NETHER_BRICKS, Items.SOUL_SAND, Items.NETHERRACK, Items.DIRT};
                    rewards.add(new ItemStack(loot[random.nextInt(loot.length)], 1 + random.nextInt(6)));
                }
                else if (type.equals("1000")) {
                    if (roll < 70) {
                        Item[] items = {Items.NETHERRACK, Items.OBSIDIAN, Items.SOUL_SAND, ModItems.BINLANG_ZHA.get(), Items.BLACKSTONE, Items.GOLD_NUGGET, Items.STRING};
                        Item it = items[random.nextInt(items.length)];
                        if(it == Items.NETHERRACK) rewards.add(new ItemStack(it, 2 + random.nextInt(3)));
                        else if(it == Items.OBSIDIAN) rewards.add(new ItemStack(it, 1));
                        else if(it == Items.SOUL_SAND) rewards.add(new ItemStack(it, 3 + random.nextInt(5)));
                        else if(it == ModItems.BINLANG_ZHA.get()) rewards.add(new ItemStack(it, 1 + random.nextInt(3)));
                        else if(it == Items.BLACKSTONE) rewards.add(new ItemStack(it, 3 + random.nextInt(5)));
                        else if(it == Items.GOLD_NUGGET) rewards.add(new ItemStack(it, 6 + random.nextInt(9)));
                        else rewards.add(new ItemStack(it, 2 + random.nextInt(4)));
                    } else if (roll < 90) {
                        Item it = random.nextBoolean() ? Items.ENDER_PEARL : Items.GOLD_INGOT;
                        rewards.add(new ItemStack(it, 1));
                    } else if (roll < 98) {
                        Item[] items = {Items.OBSIDIAN, Items.GHAST_TEAR, Items.DIAMOND, Items.NETHER_WART};
                        Item it = items[random.nextInt(items.length)];
                        rewards.add(new ItemStack(it, it == Items.OBSIDIAN ? 2 + random.nextInt(3) : 1));
                    } else {
                        if(random.nextBoolean()) rewards.add(new ItemStack(Items.LAVA_BUCKET, 1));
                        else rewards.add(new ItemStack(ModItems.DAGUO_ALLOY_NUGGET.get(), 1 + random.nextInt(2)));
                    }
                }
                else if (type.equals("5000")) {
                    if (roll < 70) {
                        Item[] items = {Items.OBSIDIAN, Items.SOUL_SAND, ModItems.BINLANG_ZHA.get(), Items.BLACKSTONE, Items.IRON_NUGGET, Items.SAND, Items.GRAVEL, Items.NETHERRACK};
                        Item it = items[random.nextInt(items.length)];
                        if(it == Items.OBSIDIAN) rewards.add(new ItemStack(it, 1 + random.nextInt(2)));
                        else if(it == Items.SOUL_SAND) rewards.add(new ItemStack(it, 4 + random.nextInt(6)));
                        else if(it == ModItems.BINLANG_ZHA.get()) rewards.add(new ItemStack(it, 2 + random.nextInt(5)));
                        else if(it == Items.BLACKSTONE) rewards.add(new ItemStack(it, 4 + random.nextInt(6)));
                        else if(it == Items.IRON_NUGGET) rewards.add(new ItemStack(it, 4 + random.nextInt(8)));
                        else if(it == Items.SAND) rewards.add(new ItemStack(it, 4 + random.nextInt(5)));
                        else if(it == Items.GRAVEL) rewards.add(new ItemStack(it, 3 + random.nextInt(5)));
                        else rewards.add(new ItemStack(it, 3 + random.nextInt(4)));
                    } else if (roll < 90) {
                        Item[] items = {Items.BOOK, Items.QUARTZ, Items.GOLD_NUGGET, Items.ENDER_PEARL, Items.GOLD_INGOT, Items.DRIED_KELP};
                        Item it = items[random.nextInt(items.length)];
                        if(it == Items.BOOK) rewards.add(new ItemStack(it, 2 + random.nextInt(6)));
                        else if(it == Items.QUARTZ) rewards.add(new ItemStack(it, 5 + random.nextInt(7)));
                        else if(it == Items.GOLD_NUGGET) rewards.add(new ItemStack(it, 5 + random.nextInt(9)));
                        else if(it == Items.ENDER_PEARL) rewards.add(new ItemStack(it, 1));
                        else if(it == Items.GOLD_INGOT) rewards.add(new ItemStack(it, 1 + random.nextInt(2)));
                        else rewards.add(new ItemStack(it, 1 + random.nextInt(3)));
                    } else if (roll < 98) {
                        Item[] items = {Items.BLAZE_POWDER, Items.GHAST_TEAR, Items.DIAMOND};
                        Item it = items[random.nextInt(items.length)];
                        rewards.add(new ItemStack(it, 1 + random.nextInt(2)));
                    } else {
                        if(random.nextBoolean()) rewards.add(new ItemStack(ModItems.DAGUO_ALLOY_NUGGET.get(), 2 + random.nextInt(3)));
                        else rewards.add(new ItemStack(Items.NETHERITE_SCRAP, 1 + random.nextInt(2)));
                    }
                }
                else if (type.equals("10000")) {
                    if (roll < 70) {
                        Item[] items = {Items.OBSIDIAN, Items.SOUL_SAND, ModItems.BINLANG_ZHA.get(), Items.BLACKSTONE, Items.GOLD_NUGGET, Items.QUARTZ};
                        Item it = items[random.nextInt(items.length)];
                        if(it == Items.OBSIDIAN) rewards.add(new ItemStack(it, 3 + random.nextInt(3)));
                        else if(it == Items.SOUL_SAND) rewards.add(new ItemStack(it, 4 + random.nextInt(9)));
                        else if(it == ModItems.BINLANG_ZHA.get()) rewards.add(new ItemStack(it, 4 + random.nextInt(6)));
                        else if(it == Items.BLACKSTONE) rewards.add(new ItemStack(it, 6 + random.nextInt(11)));
                        else if(it == Items.GOLD_NUGGET) rewards.add(new ItemStack(it, 9 + random.nextInt(14)));
                        else rewards.add(new ItemStack(it, 5 + random.nextInt(5)));
                    } else if (roll < 90) {
                        Item[] items = {Items.QUARTZ, Items.IRON_INGOT, Items.ENDER_PEARL, Items.GOLD_INGOT, Items.BOOK};
                        Item it = items[random.nextInt(items.length)];
                        if(it == Items.QUARTZ) rewards.add(new ItemStack(it, 5 + random.nextInt(7)));
                        else if(it == Items.IRON_INGOT) rewards.add(new ItemStack(it, 2 + random.nextInt(4)));
                        else if(it == Items.ENDER_PEARL) rewards.add(new ItemStack(it, 1 + random.nextInt(2)));
                        else if(it == Items.GOLD_INGOT) rewards.add(new ItemStack(it, 1 + random.nextInt(3)));
                        else rewards.add(new ItemStack(it, 4 + random.nextInt(7)));
                    } else if (roll < 98) {
                        Item[] items = {Items.BLAZE_ROD, Items.GHAST_TEAR, Items.NETHERITE_SCRAP};
                        Item it = items[random.nextInt(items.length)];
                        if(it == Items.BLAZE_ROD) rewards.add(new ItemStack(it, 1));
                        else rewards.add(new ItemStack(it, 2 + random.nextInt(3)));
                    } else {
                        Item it = random.nextBoolean() ? Items.END_PORTAL_FRAME : Items.WITHER_SKELETON_SKULL;
                        rewards.add(new ItemStack(it, 1));
                    }
                }

                if (!rewards.isEmpty()) {
                    itemEntity.setItem(rewards.get(0));

                    java.util.function.Predicate<ItemStack> isBinlang = stack ->
                            stack.is(ModItems.SANZHUANG_200.get()) ||
                                    stack.is(ModItems.SANZHUANG_1000.get()) ||
                                    stack.is(ModItems.SANZHUANG_5000.get()) ||
                                    stack.is(ModItems.SANZHUANG_HECHENG_10000.get()) ||
                                    stack.is(ModItems.BULK_YUANGU_HECHENG_TIANXIA_C.get()) ||
                                    stack.is(ModItems.BULK_YUANGU_HECHENG_TIANXIA_B.get()) ||
                                    stack.is(ModItems.BULK_YUANGU_HECHENG_TIANXIA_A.get()) ||
                                    stack.is(ModItems.BULK_YUANGU_HECHENG_TIANXIA_S.get());

                    if (isBinlang.test(piglin.getMainHandItem())) {
                        piglin.setItemInHand(net.minecraft.world.InteractionHand.MAIN_HAND, ItemStack.EMPTY);
                    }
                    if (isBinlang.test(piglin.getOffhandItem())) {
                        piglin.setItemInHand(net.minecraft.world.InteractionHand.OFF_HAND, ItemStack.EMPTY);
                    }

                    for (int i = 0; i < piglin.getInventory().getContainerSize(); i++) {
                        ItemStack stackInInv = piglin.getInventory().getItem(i);
                        if (isBinlang.test(stackInInv)) {
                            piglin.getInventory().setItem(i, ItemStack.EMPTY);
                        }
                    }

                    piglin.removeData(ModAttachments.PIGLIN_BARTER_TYPE);
                }
            }
        }
    }
//死亡计数（开口器计数逻辑）******************************************************
    @SubscribeEvent
    public static void onPlayerCloned(PlayerEvent.Clone event) {
        CompoundTag oldData = event.getOriginal().getPersistentData();
        CompoundTag newData = event.getEntity().getPersistentData();

        if (oldData.contains("TotalDaguoEaten")) {
            newData.putInt("TotalDaguoEaten", event.getOriginal().getData(ModAttachments.TOTAL_DAGUO_EATEN));
        }

        if (event.getOriginal().getData(ModAttachments.DEATH_COUNTDOWN) > 0L) {
            newData.putLong("DeathCountdown", event.getOriginal().getData(ModAttachments.DEATH_COUNTDOWN));
        }
        if (oldData.contains("DiedByAddiction")) {
            newData.putBoolean("DiedByAddiction", event.getOriginal().getData(ModAttachments.DIED_BY_ADDICTION));
        }
    }
//盔甲效果
    @SubscribeEvent
    public static void onArmorTick(PlayerTickEvent.Post event) {
        if (!event.getEntity().level().isClientSide) {
            Player player = event.getEntity();

            if (hasFullSet(player, ModArmorMaterials.COMPRESSED_BINLANG)) {
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0, false, false, true));
            }

            if (hasFullSet(player, ModArmorMaterials.DAGUO_ALLOY)) {
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0, false, false, true));
                player.addEffect(new MobEffectInstance(ModEffects.EXCITEMENT, 40, 0, false, false, true));
            }

            if (hasFullSet(player, ModArmorMaterials.ANCIENT_ESSENCE)) {
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, false, false, true)); // 等级 II
                player.addEffect(new MobEffectInstance(ModEffects.EXCITEMENT, 40, 0, false, false, true));
                player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, false, false, true)); // 免疫熔岩
            }
        }
    }

    private static boolean hasFullSet(Player player, net.neoforged.neoforge.registries.DeferredHolder<ArmorMaterial, ArmorMaterial> materialHolder) {
        for (ItemStack armorStack : player.getArmorSlots()) {
            if (armorStack.isEmpty()) return false;
            if (!(armorStack.getItem() instanceof ArmorItem armorItem)) return false;
            if (armorItem.getMaterial() != materialHolder) return false;
        }
        return true;
    }

    @SubscribeEvent
    public static void onAncientBreathAttack(LivingIncomingDamageEvent event) {
        if (event.getSource().getEntity() instanceof Player player) {
            if (player.hasEffect(ModEffects.ANCIENT_BREATH)) {
                event.getEntity().addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 200, 3));
            }
        }
    }

    @SubscribeEvent
    public static void onExperienceDrop(LivingExperienceDropEvent event) {
        Player player = event.getAttackingPlayer();
        if (player != null && player.hasEffect(ModEffects.ANCIENT_BREATH)) {
            event.setDroppedExperience(event.getDroppedExperience() * 2);
        }
    }

    @SubscribeEvent
    public static void onDropsUpdate(net.neoforged.neoforge.event.entity.living.LivingDropsEvent event) {
        if (event.getSource().getEntity() instanceof Player player && player.hasEffect(ModEffects.ANCIENT_BREATH)) {
            LivingEntity victim = event.getEntity();
            if (!victim.level().isClientSide && victim.level() instanceof ServerLevel serverLevel) {
                LootTable lootTable = serverLevel.getServer().reloadableRegistries().getLootTable(victim.getLootTable());
                LootParams params = new LootParams.Builder(serverLevel)
                        .withParameter(LootContextParams.THIS_ENTITY, victim)
                        .withParameter(LootContextParams.ORIGIN, victim.position())
                        .withParameter(LootContextParams.DAMAGE_SOURCE, event.getSource())
                        .withOptionalParameter(LootContextParams.ATTACKING_ENTITY, player)
                        .withOptionalParameter(LootContextParams.DIRECT_ATTACKING_ENTITY, player)
                        .create(LootContextParamSets.ENTITY);

                lootTable.getRandomItems(params).forEach(stack -> {
                    ItemEntity extraDrop = new ItemEntity(serverLevel, victim.getX(), victim.getY(), victim.getZ(), stack.copy());
                    extraDrop.setPickUpDelay(10);
                    event.getDrops().add(extraDrop);
                });

            }
        }
    }



//*********************************槟榔苹果合之醉逻辑
    @SubscribeEvent
    public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        Player player = event.getEntity();
        ItemStack stack = event.getItemStack();
        Entity target = event.getTarget();
        Level level = player.level();

    if (level.isClientSide) return;

    if (target instanceof ZombieVillager zombieVillager) {
        if (stack.is(ModItems.BINLANG_APPLE.get()) || stack.is(ModItems.ENCHANTED_BINLANG_APPLE.get())) {
            if (zombieVillager.hasEffect(MobEffects.WEAKNESS)) {
                if (!player.getAbilities().instabuild) stack.shrink(1);

                try {
                    java.lang.reflect.Method method = ZombieVillager.class.getDeclaredMethod("startConverting", UUID.class, int.class); method.setAccessible(true); method.invoke(zombieVillager, player.getUUID(), level.random.nextInt(2401) + 3600);
                } catch (Exception e) {
                    e.printStackTrace();
                }

                event.setCancellationResult(InteractionResult.SUCCESS);
                event.setCanceled(true);
            }
        }
    }

    if (target instanceof Villager villager && stack.is(ModItems.HE_ZHI_ZUI.get())) {
        if (villager.getData(ModAttachments.HAS_DRUNK_HE_ZHI_ZUI)) {
            player.sendSystemMessage(Component.literal("§c这个村民已经喝醉过了，再喝就吐了"));
            return;
        }
        villager.getGossips().add(player.getUUID(), GossipType.MINOR_POSITIVE, 75);

                level.playSound(null, villager.getX(), villager.getY(), villager.getZ(),
                SoundEvents.VILLAGER_CELEBRATE, SoundSource.NEUTRAL, 1.0F, 1.0F);

        villager.setData(ModAttachments.HAS_DRUNK_HE_ZHI_ZUI, true);

        if (!player.getAbilities().instabuild) stack.shrink(1);
        player.sendSystemMessage(Component.literal("§d那还说啥了兄弟，直接给你打个折呗！"));

        event.setCancellationResult(InteractionResult.SUCCESS);
        event.setCanceled(true);
    }
}


    @SubscribeEvent
    public static void onLivingHurt(LivingIncomingDamageEvent event) {
        LivingEntity target = event.getEntity();
        Entity directEntity = event.getSource().getDirectEntity();
        Entity attacker = event.getSource().getEntity();

        if (directEntity instanceof AbstractArrow arrow) {
            Entity shooter = arrow.getOwner();
            if (shooter instanceof LivingEntity livingShooter) {
                ItemStack weapon = livingShooter.getMainHandItem();

                boolean isDaguoArrow = arrow instanceof asia.zehao.arecadelight.block.entity.CompressedDaguoArrowEntity;

                if (weapon.getItem() instanceof ModItems.DaguoCrossbowItem) {
                    if (isDaguoArrow) {
                        event.setAmount(14.0F);
                        target.addEffect(new MobEffectInstance(MobEffects.WITHER, 100, 1));
                        target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 100, 0));
                    } else {
                        target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 100, 0));
                    }
                }

                else if (weapon.is(ModItems.COMPRESSED_BINLANG_BOW.get())) {
                    if (isDaguoArrow) {
                        event.setAmount(12.0F);
                        target.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 200, 0));
                        target.addEffect(new MobEffectInstance(MobEffects.WITHER, 100, 0));
                        target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 200, 0));
                    } else {
                        target.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 200, 0));
                    }
                }
            }
        }

        if (attacker instanceof Player player) {

            if (player.hasEffect(ModEffects.EXCITEMENT)) {
                player.heal(2.0F);
            }
            ItemStack heldItem = player.getMainHandItem();
            if (heldItem.is(ModItems.YASUO_DAGUO_SWORD.get())) {

            }
        }
    }


//********************************************************************

    @SubscribeEvent
    public static void onPlayerDeath(LivingDeathEvent event) {
        if (event.getEntity() instanceof Player player) {
                        boolean shouldPunish = player.getData(ModAttachments.DIED_BY_ADDICTION) ||
                    player.hasEffect(ModEffects.ULCER_V1) ||
                    player.hasEffect(ModEffects.ULCER_V2) ||
                    player.hasEffect(ModEffects.ADDICTION_V1) ||
                    player.hasEffect(ModEffects.ADDICTION_V2);

            player.setData(ModAttachments.RESPAWN_PUNISHMENT, shouldPunish);
            player.setData(ModAttachments.TOTAL_DAGUO_EATEN, 0);
            player.removeData(ModAttachments.DEATH_COUNTDOWN);
            player.removeData(ModAttachments.DIED_BY_ADDICTION);
        }
    }

    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event) {
        if (event.isWasDeath()) {
            CompoundTag oldData = event.getOriginal().getPersistentData();
            CompoundTag newData = event.getEntity().getPersistentData();

            if (oldData.contains("RespawnPunishment")) {
                newData.putBoolean("RespawnPunishment", event.getOriginal().getData(ModAttachments.RESPAWN_PUNISHMENT));
            }
            // 复制溃疡史，让复活后的成瘾计时继续
            if (oldData.contains("EverHadUlcer")) {
                newData.putBoolean("EverHadUlcer", event.getOriginal().getData(ModAttachments.EVER_HAD_ULCER));
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerRespawn(PlayerEvent.PlayerRespawnEvent event) {
        Player player = event.getEntity();
                if (player.getData(ModAttachments.RESPAWN_PUNISHMENT)) {

            player.addEffect(new MobEffectInstance(ModEffects.ULCER_V1, 6000, 0, false, true, true));
            player.sendSystemMessage(Component.literal("§c口腔的不适感还在折磨着你！"));

            player.setData(ModAttachments.EVER_HAD_ULCER, true);
            player.setData(ModAttachments.LAST_DAGUO_TIME, player.level().getGameTime());

            player.setData(ModAttachments.RESPAWN_PUNISHMENT, false);
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Pre event) {
        if (event.getEntity().level().isClientSide) return;
        Player player = event.getEntity();
                long currentTime = player.level().getGameTime();

        if (player.getData(ModAttachments.DEATH_COUNTDOWN) > 0L) {
            long timeLeft = player.getData(ModAttachments.DEATH_COUNTDOWN) - currentTime;
            if (timeLeft > 0) {

                player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 30, 4, false, false, true));
                player.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 30, 0, false, false, true));

                if (timeLeft % 20 == 0) {
                    player.displayClientMessage(Component.literal("§4§l生命体征正在消失... " + (timeLeft / 20) + "s"), true);
                }
            } else {
                player.removeData(ModAttachments.DEATH_COUNTDOWN);
                player.kill();
                return;
            }
        }
        if (player.getData(ModAttachments.HE_ZHI_ZUI_TIMER) > 0) {
            int hzTimer = player.getData(ModAttachments.HE_ZHI_ZUI_TIMER);
            if (hzTimer > 0) {
                if (hzTimer % 1200 == 0) {
                    player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, hzTimer, 15, false, false, true));
                }
                player.setData(ModAttachments.HE_ZHI_ZUI_TIMER, hzTimer - 1);
            } else {
                player.removeData(ModAttachments.HE_ZHI_ZUI_TIMER);
            }
        }

        // 成瘾逻辑
        if (player.getData(ModAttachments.EVER_HAD_ULCER) && player.getData(ModAttachments.LAST_DAGUO_TIME) > 0) {
            long lastEat = player.getData(ModAttachments.LAST_DAGUO_TIME);
            long diffSeconds = (currentTime - lastEat) / 20;

            boolean hasV1 = player.hasEffect(ModEffects.ADDICTION_V1);
            boolean hasV2 = player.hasEffect(ModEffects.ADDICTION_V2);

            if (diffSeconds > 100 && !hasV1 && !hasV2 && diffSeconds < 400) {
                player.addEffect(new MobEffectInstance(ModEffects.ADDICTION_V1, 6000, 0, false, true, true));
                player.sendSystemMessage(Component.literal("§5你感到浑身难受，想吃大果！"));
            }

            else if (diffSeconds > 400 && !player.hasEffect(ModEffects.ADDICTION_V2) && diffSeconds < 700) {
                player.addEffect(new MobEffectInstance(ModEffects.ADDICTION_V2, 6000, 0, false, true, true));
                player.sendSystemMessage(Component.literal("§4你的大果成瘾症状恶化了！"));
            }

            else if (diffSeconds > 700) {
                player.setData(ModAttachments.EVER_HAD_ULCER, false);
                player.setData(ModAttachments.LAST_DAGUO_TIME, 0L);
                player.sendSystemMessage(Component.literal("§a你感觉身体轻松了不少").withStyle(s -> s.withColor(0x00FF00)));
            }
        }
    }
//附加buff
    @SubscribeEvent
    public static void onPlayerUseItem(LivingEntityUseItemEvent.Start event) {
    if (event.getEntity() instanceof Player player) {
        if (player.hasEffect(ModEffects.THROAT_LOCK) && event.getItem().get(DataComponents.FOOD) != null) {
            player.displayClientMessage(Component.literal("§c你感觉喉咙被锁住了，无法进食！"), true);
            event.setCanceled(true);
        }
    }
}

    @SubscribeEvent
    public static void onEffectAdded(MobEffectEvent.Added event) {
        if (event.getEntity() instanceof Player player) {
            if (event.getEffectInstance().getEffect() == ModEffects.REFRESHED) {
                player.displayClientMessage(Component.literal("§6你感觉精神焕发，无所畏惧！"), true);
            }
        }
    }

    @SubscribeEvent
    public static void onEntityTick(LivingBreatheEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity.level().isClientSide) return;

        if (entity.hasEffect(ModEffects.REFRESHED)) {
            if (entity.hasEffect(MobEffects.BLINDNESS)) entity.removeEffect(MobEffects.BLINDNESS);
            if (entity.hasEffect(MobEffects.CONFUSION)) entity.removeEffect(MobEffects.CONFUSION);
            entity.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 300, 0, false, false, false));
        }
    }

    @SubscribeEvent
    public static void onCriticalHit(CriticalHitEvent event) {
        if (event.getEntity().hasEffect(ModEffects.REFRESHED)) {
            event.setCriticalHit(true);
            event.setDamageMultiplier(1.5F);
        }
    }


//大果武器附加buff
    @SubscribeEvent
    public static void onAttack(LivingIncomingDamageEvent event) {
        if (event.getSource().getEntity() instanceof Player player) {
            ItemStack weapon = player.getMainHandItem();
            net.minecraft.world.entity.LivingEntity target = event.getEntity();

            if (weapon.is(ModItems.YASUO_DAGUO_SWORD.get())) {
                target.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 100, 0));
                target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 100, 0));
            }
            else if (weapon.is(ModItems.DAGUO_ALLOY_SWORD.get())) {
                target.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 100, 0));
                target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 100, 1));
                target.addEffect(new MobEffectInstance(MobEffects.POISON, 100, 0));
            }
        }
    }
    @SubscribeEvent
    public static void onToolHolding(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
            ItemStack mainHand = player.getMainHandItem();
            Item item = mainHand.getItem();

            if (item == ModItems.COMPRESSED_BINLANG_AXE.get() || item == ModItems.COMPRESSED_BINLANG_PICKAXE.get() ||
                    item == ModItems.COMPRESSED_BINLANG_SHOVEL.get() || item == ModItems.COMPRESSED_BINLANG_HOE.get() ||
                    item == ModItems.DAGUO_ALLOY_AXE.get() || item == ModItems.DAGUO_ALLOY_PICKAXE.get() ||
                    item == ModItems.DAGUO_ALLOY_SHOVEL.get() || item == ModItems.DAGUO_ALLOY_HOE.get()) {
                player.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 20, 0, false, false));
            }
    }
//榔狗多多逻辑
    @SubscribeEvent
    public static void onWolfInteract(PlayerInteractEvent.EntityInteract event) {
        if (!(event.getTarget() instanceof Wolf wolf)) return;
        ItemStack stack = event.getItemStack();
        Player player = event.getEntity();
        Level level = event.getLevel();

        boolean isSpecial = stack.is(ModItems.DAGUO_200_BAG.get()) || stack.is(ModItems.DAGUO_1000_BAG.get()) || stack.is(ModItems.DAGUO_5000_BAG.get()) ||
                stack.is(ModItems.SANZHUANG_200.get()) || stack.is(ModItems.SANZHUANG_1000.get()) ||
                stack.is(ModItems.GOLDEN_BINLANG.get())||stack.is(ModItems.SANZHUANG_5000.get())||
                stack.is(ModItems.SANZHUANG_HECHENG_10000.get())|| stack.is(ModItems.BULK_YUANGU_HECHENG_TIANXIA_C.get()) || stack.is(ModItems.BULK_YUANGU_HECHENG_TIANXIA_B.get()) ||
                stack.is(ModItems.BULK_YUANGU_HECHENG_TIANXIA_A.get()) || stack.is(ModItems.BULK_YUANGU_HECHENG_TIANXIA_S.get()) ;
        boolean isNormal = stack.is(ModItems.SANZHUANG_HECHENG_TIANXIA.get()) || stack.is(ModItems.SANZHUANG_GOUJU_BINLANG.get()) ||
                stack.is(ModItems.SANZHUANG_JINGPIN_DAGUO.get()) || stack.is(ModItems.SANZHUANG_JINDAO.get())||
                stack.is(ModItems.JIANYI_DAGUO.get()) || stack.is(ModItems.SIMPLE_ANCIENT_DAGUO.get()) ||
                stack.is(ModItems.ANCIENT_SUGAR_COATED_DAGUO.get())||
                stack.is(ModItems.BULK_MINT.get()) || stack.is(ModItems.BULK_TEA.get()) ||
                stack.is(ModItems.BULK_REWEIWANG.get()) || stack.is(ModItems.BULK_SMOKE.get()) ||
                stack.is(ModItems.ANCIENT_POPPING_BEAD_DAGUO.get()) || stack.is(ModItems.CRUDE_ANCIENT_BINLANG.get())||
                stack.is(ModItems.EXPLOSIVE_DAGUO.get())||stack.is(ModItems.SUGAR_COATED_DAGUO.get())||
                stack.is(ModItems.PICKLED_DAGUO.get());

        if (stack.is(ModItems.DAGUO.get())) {
            if (!wolf.isTame()) {
                if (!level.isClientSide) {
                    stack.shrink(1);
                    if (level.random.nextInt(3) == 0) { wolf.tame(player); level.broadcastEntityEvent(wolf, (byte)7); }
                    else level.broadcastEntityEvent(wolf, (byte)6);
                }
                event.setCanceled(true);
                event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide));
            }
        } else if (isSpecial && wolf.isTame()) {
            if (!level.isClientSide) {
                stack.shrink(1);
                wolf.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 6000, 9));
                wolf.heal(20.0F);
                level.broadcastEntityEvent(wolf, (byte)7);
                player.displayClientMessage(Component.literal("§6榔狗获得了狂暴力量(300s)！"), true);
            }
            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide));
        } else if (isNormal && wolf.isTame()) {
            if (!level.isClientSide) {
                stack.shrink(1);
                wolf.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 6000, 2));
                wolf.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 6000, 0));
                wolf.heal(10.0F);
                level.broadcastEntityEvent(wolf, (byte)7);
                player.displayClientMessage(Component.literal("§b榔狗获得了敏捷与防御加成(300s)！"), true);
            }
            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide));
        }
    }

//村民交易逻辑表****************************
    @SubscribeEvent
    public static void onVillagerTrades(VillagerTradesEvent event) {
        if (event.getType() == ModVillagers.DAGUO_ARTISAN.get()) {
            Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();

// 等级 1
            trades.computeIfAbsent(1, k -> new ArrayList<>());
            trades.get(1).add((pEntity, pRandom) -> new MerchantOffer(
                    new ItemCost(ModItems.DAGUO.get(), 3 + pRandom.nextInt(9)),
                    new ItemStack(Items.EMERALD, 1), 12, 2, 0.05f));
            trades.get(1).add((pEntity, pRandom) -> new MerchantOffer(
                    new ItemCost(Items.EMERALD, 2 + pRandom.nextInt(5)),
                    Optional.of(new ItemCost(ModItems.DAGUO.get(), 7 + pRandom.nextInt(11))),
                    new ItemStack(ModItems.JINDAO.get(), 1), 12, 4, 0.05f));
            trades.get(1).add((pEntity, pRandom) -> new MerchantOffer(
                    new ItemCost(ModItems.SANZHUANG_JINDAO.get(), 6 + pRandom.nextInt(7)),
                    new ItemStack(Items.EMERALD, 1),
                    12, 5, 0.05f));
            trades.get(1).add((pEntity, pRandom) -> new MerchantOffer(
                    new ItemCost(Items.EMERALD, 5 + pRandom.nextInt(5)),
                    new ItemStack(ModItems.PACK_MINT.get(), 1),
                    12, 5, 0.05f));

// 等级 2
        trades.computeIfAbsent(2, k -> new ArrayList<>());
        List<VillagerTrades.ItemListing> level2 = trades.get(2);
        level2.add((pEntity, pRandom) -> new MerchantOffer(
                new ItemCost(ModItems.JIANYI_DAGUO.get(), 2 + pRandom.nextInt(6)),
                new ItemStack(Items.EMERALD, 1), 8, 5, 0.05f));

        level2.add((pEntity, pRandom) -> new MerchantOffer(
                new ItemCost(Items.EMERALD, 4 + pRandom.nextInt(12)),
                Optional.of(new ItemCost(ModItems.DAGUO.get(), 8 + pRandom.nextInt(14))),
                new ItemStack(ModItems.GOUJU_BINLANG.get(), 1), 8, 8, 0.05f));

        level2.add((pEntity, pRandom) -> new MerchantOffer(
                new ItemCost(ModItems.SANZHUANG_JINGPIN_DAGUO.get(), 5 + pRandom.nextInt(5)),
                new ItemStack(Items.EMERALD, 1),
                8, 5, 0.05f));

        level2.add((pEntity, pRandom) -> {
            ItemStack gApple = new ItemStack(Items.GOLDEN_APPLE, 1);
            gApple.set(DataComponents.CUSTOM_NAME, Component.literal("§a§l润喉金苹果"));
            return new MerchantOffer(new ItemCost(Items.EMERALD, 12 + pRandom.nextInt(15)), gApple, 5, 10, 0.05f);
        });

 // 等级 3
            trades.computeIfAbsent(3, k -> new ArrayList<>());
            trades.get(3).add((pEntity, pRandom) -> new MerchantOffer(
                    new ItemCost(Items.EMERALD, 8 + pRandom.nextInt(17)),
                    Optional.of(new ItemCost(ModItems.DAGUO.get(), 15 + pRandom.nextInt(20))),
                    new ItemStack(ModItems.HECHENG_TIANXIA.get(), 1), 6, 12, 0.05f));
            trades.get(3).add((pEntity, pRandom) -> new MerchantOffer(
                    new ItemCost(Items.EMERALD, 8 + pRandom.nextInt(17)),
                    Optional.of(new ItemCost(ModItems.ANCIENT_BINLANG.get(), 15 + pRandom.nextInt(20))),
                    new ItemStack(ModItems.PACK_SMOKE.get(), 1), 6, 12, 0.05f));
            trades.get(3).add((pEntity, pRandom) -> new MerchantOffer(
                    new ItemCost(ModItems.JIANYI_DAGUO.get(), 2 + pRandom.nextInt(4)),
                    new ItemStack(Items.EMERALD, 1), 8, 12, 0.05f));
            trades.get(3).add((pEntity, pRandom) -> new MerchantOffer(
                    new ItemCost(ModItems.SANZHUANG_GOUJU_BINLANG.get(), 5 + pRandom.nextInt(5)),
                    new ItemStack(Items.EMERALD, 1),
                    8, 5, 0.05f));

// 等级 4
            trades.computeIfAbsent(4, k -> new ArrayList<>());
            trades.get(4).add((pEntity, pRandom) -> {
                ItemStack eApple = new ItemStack(Items.ENCHANTED_GOLDEN_APPLE, 1);
                eApple.set(DataComponents.CUSTOM_NAME, Component.literal("§a§l润喉 附魔金苹果"));
                return new MerchantOffer(new ItemCost(Items.EMERALD_BLOCK, 5 + pRandom.nextInt(8)), eApple, 2, 20, 0.05f);
            });
            trades.get(4).add((pEntity, pRandom) -> new MerchantOffer(
                    new ItemCost(ModItems.SANZHUANG_HECHENG_TIANXIA.get(), 7 + pRandom.nextInt(10)),
                    Optional.of(new ItemCost(Items.EMERALD, 15 + pRandom.nextInt(22))),
                    new ItemStack(ModItems.DAGUO_200_BAG.get(), 1), 3, 20, 0.05f));
            trades.get(4).add((pEntity, pRandom) -> new MerchantOffer(
                    new ItemCost(ModItems.BULK_SMOKE.get(), 7 + pRandom.nextInt(10)),
                    Optional.of(new ItemCost(Items.EMERALD, 15 + pRandom.nextInt(22))),
                    new ItemStack(ModItems.PACK_YUANGU_HECHENG_TIANXIA_C.get(), 1), 3, 20, 0.05f));
            trades.get(4).add((pEntity, pRandom) -> new MerchantOffer(
                    new ItemCost(ModItems.BULK_YUANGU_HECHENG_TIANXIA_C.get(), 9 + pRandom.nextInt(10)),
                    Optional.of(new ItemCost(Items.EMERALD_BLOCK, 4 + pRandom.nextInt(7))),
                    new ItemStack(ModItems.PACK_YUANGU_HECHENG_TIANXIA_B.get(), 1), 3, 30, 0.05f));

// 等级 5
            trades.computeIfAbsent(5, k -> new ArrayList<>());
            trades.get(5).add((pEntity, pRandom) -> new MerchantOffer(
                    new ItemCost(ModItems.SANZHUANG_1000.get(), 6 + pRandom.nextInt(13)),
                    Optional.of(new ItemCost(Items.EMERALD_BLOCK, 9 + pRandom.nextInt(18))),
                    new ItemStack(ModItems.DAGUO_5000_BAG.get(), 1), 3, 30, 0.05f));
            trades.get(5).add((pEntity, pRandom) -> new MerchantOffer(
                    new ItemCost(ModItems.BULK_YUANGU_HECHENG_TIANXIA_B.get(), 6 + pRandom.nextInt(13)),
                    Optional.of(new ItemCost(Items.EMERALD_BLOCK, 9 + pRandom.nextInt(18))),
                    new ItemStack(ModItems.PACK_YUANGU_HECHENG_TIANXIA_A.get(), 1), 3, 30, 0.05f));
            trades.get(5).add((pEntity, pRandom) -> new MerchantOffer(
                    new ItemCost(ModItems.SANZHUANG_200.get(), 9 + pRandom.nextInt(10)),
                    Optional.of(new ItemCost(Items.EMERALD_BLOCK, 4 + pRandom.nextInt(7))),
                    new ItemStack(ModItems.DAGUO_1000_BAG.get(), 1), 3, 30, 0.05f));
            trades.get(5).add((pEntity, pRandom) -> new MerchantOffer(
                    new ItemCost(ModItems.SANZHUANG_5000.get(), 9 + pRandom.nextInt(10)),
                    Optional.of(new ItemCost(Items.EMERALD_BLOCK, 8 + pRandom.nextInt(14))),
                    new ItemStack(ModItems.HECHENG_10000.get(), 1),
                    1, 40, 0.05f));
            trades.get(5).add((pEntity, pRandom) -> new MerchantOffer(
                    new ItemCost(ModItems.BULK_YUANGU_HECHENG_TIANXIA_A.get(), 9 + pRandom.nextInt(10)),
                    Optional.of(new ItemCost(Items.EMERALD_BLOCK, 8 + pRandom.nextInt(14))),
                    new ItemStack(ModItems.PACK_YUANGU_HECHENG_TIANXIA_S.get(), 1),
                    1, 40, 0.05f));
    }
}


//拆包逻辑********************************添加新的拆包逻辑放到下方的拆包方法里，前面的四个为在其版本的，已被废弃
    //防止背包满的时候物品消失逻辑
    private static void giveItemToPlayer(Player player, ItemStack stack) {
    if (stack.isEmpty()) return;
    if (!player.getInventory().add(stack)) {
        player.drop(stack, false);
    }
}

    @SubscribeEvent
    public static void onItemRightClick(PlayerInteractEvent.RightClickItem event) {
        Player player = event.getEntity();
        ItemStack stack = event.getItemStack();
        Level level = event.getLevel();

        if (level.isClientSide || event.getHand() != net.minecraft.world.InteractionHand.MAIN_HAND) return;

        boolean handled = false;

        if (stack.is(ModItems.DAGUO_200_BAG.get())) {
            stack.shrink(1);
            giveItemToPlayer(player, new ItemStack(ModItems.SANZHUANG_200.get(), 8));
            giveItemToPlayer(player, new ItemStack(ModItems.CHOUJIANG_QUAN.get()));
            handled = true;
        } else if (stack.is(ModItems.DAGUO_1000_BAG.get())) {
            stack.shrink(1);
            giveItemToPlayer(player, new ItemStack(ModItems.SANZHUANG_1000.get(), 8));
            giveItemToPlayer(player, new ItemStack(ModItems.HIGH_LEVEL_TICKET.get()));
            handled = true;
        } else if (stack.is(ModItems.DAGUO_5000_BAG.get())) {
            stack.shrink(1);
            giveItemToPlayer(player, new ItemStack(ModItems.SANZHUANG_5000.get(), 8));
            giveItemToPlayer(player, new ItemStack(ModItems.HIGH_LEVEL_TICKET.get()));
            handled = true;
        } else if (stack.is(ModItems.HECHENG_10000.get())) {
            stack.shrink(1);
            giveItemToPlayer(player, new ItemStack(ModItems.HIGH_LEVEL_TICKET.get(), 1));
            giveItemToPlayer(player, new ItemStack(ModItems.SANZHUANG_HECHENG_10000.get(), 8));
            handled = true;
        } else if (stack.is(ModItems.GIFT_HECHENG_10000.get())) {
            stack.shrink(1);
            giveItemToPlayer(player, new ItemStack(ModItems.HECHENG_10000.get(), 2));
            giveItemToPlayer(player, new ItemStack(ModItems.HE_ZHI_ZUI.get(), 2));
            handled = true;
        } else if (stack.is(ModItems.HECHENG_TIANXIA.get())) {
            // 只有非创造模式才手动扣除，防止双重扣除
            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }
            giveItemToPlayer(player, new ItemStack(ModItems.SANZHUANG_HECHENG_TIANXIA.get(), 6));
            giveItemToPlayer(player, new ItemStack(ModItems.CHOUJIANG_QUAN.get()));
            handled = true;
        } else if (stack.is(ModItems.GOUJU_BINLANG.get())) {
            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }
            giveItemToPlayer(player, new ItemStack(ModItems.SANZHUANG_GOUJU_BINLANG.get(), 6));
            giveItemToPlayer(player, new ItemStack(ModItems.CHOUJIANG_QUAN.get()));
            handled = true;
        } else if (stack.is(ModItems.JINGPIN_DAGUO.get())) {
            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }
            giveItemToPlayer(player, new ItemStack(ModItems.SANZHUANG_JINGPIN_DAGUO.get(), 6));
            giveItemToPlayer(player, new ItemStack(ModItems.CHOUJIANG_QUAN.get()));
            handled = true;
        } else if (stack.is(ModItems.JINDAO.get())) {
            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }
            giveItemToPlayer(player, new ItemStack(ModItems.SANZHUANG_JINDAO.get(), 6));
            handled = true;
        } else if (stack.is(ModItems.PACK_MINT.get())) {
            stack.shrink(1);
            giveItemToPlayer(player, new ItemStack(ModItems.BULK_MINT.get(), 6));
            giveItemToPlayer(player, new ItemStack(ModItems.CHOUJIANG_QUAN.get()));
            handled = true;
        } else if (stack.is(ModItems.PACK_TEA.get())) {
            stack.shrink(1);
            giveItemToPlayer(player, new ItemStack(ModItems.BULK_TEA.get(), 6));
            giveItemToPlayer(player, new ItemStack(ModItems.CHOUJIANG_QUAN.get()));
            handled = true;
        } else if (stack.is(ModItems.PACK_REWEIWANG.get())) {
            stack.shrink(1);
            giveItemToPlayer(player, new ItemStack(ModItems.BULK_REWEIWANG.get(), 6));
            giveItemToPlayer(player, new ItemStack(ModItems.CHOUJIANG_QUAN.get()));
            handled = true;
        } else if (stack.is(ModItems.PACK_SMOKE.get())) {
            stack.shrink(1);
            giveItemToPlayer(player, new ItemStack(ModItems.BULK_SMOKE.get(), 6));
            giveItemToPlayer(player, new ItemStack(ModItems.CHOUJIANG_QUAN.get()));
            handled = true;
        } else if (stack.is(ModItems.PACK_YUANGU_HECHENG_TIANXIA_C.get())) {
            stack.shrink(1);
            giveItemToPlayer(player, new ItemStack(ModItems.BULK_YUANGU_HECHENG_TIANXIA_C.get(), 8));
            giveItemToPlayer(player, new ItemStack(ModItems.HIGH_LEVEL_TICKET.get()));
            handled = true;
        } else if (stack.is(ModItems.PACK_YUANGU_HECHENG_TIANXIA_B.get())) {
            stack.shrink(1);
            giveItemToPlayer(player, new ItemStack(ModItems.BULK_YUANGU_HECHENG_TIANXIA_B.get(), 8));
            giveItemToPlayer(player, new ItemStack(ModItems.HIGH_LEVEL_TICKET.get()));
            handled = true;
        } else if (stack.is(ModItems.PACK_YUANGU_HECHENG_TIANXIA_A.get())) {
            stack.shrink(1);
            giveItemToPlayer(player, new ItemStack(ModItems.BULK_YUANGU_HECHENG_TIANXIA_A.get(), 8));
            giveItemToPlayer(player, new ItemStack(ModItems.HIGH_LEVEL_TICKET.get()));
            handled = true;
        } else if (stack.is(ModItems.PACK_YUANGU_HECHENG_TIANXIA_S.get())) {
            stack.shrink(1);
            giveItemToPlayer(player, new ItemStack(ModItems.BULK_YUANGU_HECHENG_TIANXIA_S.get(), 8));
            giveItemToPlayer(player, new ItemStack(ModItems.HIGH_LEVEL_TICKET.get()));
            handled = true;
        } else if (stack.is(ModItems.HUIWEIWANG_XINGHUANG.get())) {
            stack.shrink(1);
            giveItemToPlayer(player, new ItemStack(ModItems.BULK_XINGHUANG.get(), 6));
            giveItemToPlayer(player, new ItemStack(ModItems.CHOUJIANG_QUAN.get()));
            handled = true;
        } else if (stack.is(ModItems.HUIWEIWANG_NENLV.get())) {
            stack.shrink(1);
            giveItemToPlayer(player, new ItemStack(ModItems.BULK_NENLV.get(), 6));
            giveItemToPlayer(player, new ItemStack(ModItems.CHOUJIANG_QUAN.get()));
            handled = true;
        } else if (stack.is(ModItems.HUIWEIWANG_LIANGHUANG.get())) {
            stack.shrink(1);
            giveItemToPlayer(player, new ItemStack(ModItems.BULK_LIANGHUANG.get(), 6));
            giveItemToPlayer(player, new ItemStack(ModItems.CHOUJIANG_QUAN.get()));
            handled = true;
        } else if (stack.is(ModItems.HUIWEIWANG_DAILV.get())) {
            stack.shrink(1);
            giveItemToPlayer(player, new ItemStack(ModItems.BULK_DAILV.get(), 6));
            giveItemToPlayer(player, new ItemStack(ModItems.CHOUJIANG_QUAN.get()));
            handled = true;
        } else if (stack.is(ModItems.HUIWEIWANG_ZONGHENG.get())) {
            stack.shrink(1);
            giveItemToPlayer(player, new ItemStack(ModItems.BULK_ZONGHENG.get(), 8));
            giveItemToPlayer(player, new ItemStack(ModItems.HIGH_LEVEL_TICKET.get()));
            handled = true;
        } else if (stack.is(ModItems.HUIWEIWANG_SHANHE.get())) {
            stack.shrink(1);
            giveItemToPlayer(player, new ItemStack(ModItems.BULK_SHANHE.get(), 8));
            giveItemToPlayer(player, new ItemStack(ModItems.HIGH_LEVEL_TICKET.get()));
            handled = true;
        } else if (stack.is(ModItems.HUIWEIWANG_TIANXIA.get())) {
            stack.shrink(1);
            giveItemToPlayer(player, new ItemStack(ModItems.BULK_TIANXIA.get(), 8));
            giveItemToPlayer(player, new ItemStack(ModItems.HIGH_LEVEL_TICKET.get()));
            handled = true;
        } else if (stack.is(ModItems.HUIWEIWANG_QIANJUN.get())) {
            stack.shrink(1);
            giveItemToPlayer(player, new ItemStack(ModItems.BULK_QIANJUN.get(), 8));
            giveItemToPlayer(player, new ItemStack(ModItems.HIGH_LEVEL_TICKET.get()));
            handled = true;
        } else if (stack.is(ModItems.HUIWEIWANG_LONGXING.get())) {
            stack.shrink(1);
            giveItemToPlayer(player, new ItemStack(ModItems.BULK_LONGXING.get(), 8));
            giveItemToPlayer(player, new ItemStack(ModItems.HIGH_LEVEL_TICKET.get()));
            handled = true;
        }
        //新的大果拆包加在这里


        if (handled) {
            event.setCancellationResult(InteractionResult.SUCCESS);
            event.setCanceled(true);
        }
//抽奖券逻辑************************************
        if (stack.is(ModItems.HIGH_LEVEL_TICKET.get())) {
            stack.shrink(1);
            float chance = level.random.nextFloat();

            if (chance < 0.10f) {
                int amount = 5 + level.random.nextInt(8);
                giveItemToPlayer(player, new ItemStack(ModItems.DAGUO_ALLOY_NUGGET.get(), amount));
                player.sendSystemMessage(Component.literal("§d[高级抽奖] 恭喜获得 §b大果合金粒 x" + amount));
            }
            else if (chance < 0.12f) {
                int amount = 2 + level.random.nextInt(4);
                giveItemToPlayer(player, new ItemStack(ModItems.DAGUO_ALLOY_INGOT.get(), amount));
                player.sendSystemMessage(Component.literal("§d§l[高级抽奖] §6§l【稀有】§f大果合金锭 x" + amount));
            }
            else if (chance < 0.35f) {
                player.displayClientMessage(Component.literal("§7(遗憾，没中奖)"), true);
            }
            else if (chance < 0.65f) {
                int amount = (int) Math.ceil((1 + level.random.nextInt(5)) / 2.0);
                giveItemToPlayer(player, new ItemStack(Blocks.EMERALD_BLOCK, amount));
                player.sendSystemMessage(Component.literal("§d[高级抽奖] 获得 §a绿宝石块 x" + amount));
            }
            else if (chance < 0.80f) {
                giveItemToPlayer(player, new ItemStack(Blocks.EMERALD_BLOCK, 5));
                player.sendSystemMessage(Component.literal("§d[高级抽奖] 获得 §a绿宝石块 x5"));
                if (level.random.nextFloat() < 0.05f) {
                    giveItemToPlayer(player, new ItemStack(Items.NETHER_STAR));
                    player.sendSystemMessage(Component.literal("§d§l[高级抽奖] §b§l【极品】§f下界之星 x1"));
                }
            }
            else if (chance < 0.95f) {
                giveItemToPlayer(player, new ItemStack(Items.EMERALD, 32));
                player.sendSystemMessage(Component.literal("§d[高级抽奖] 获得 §a绿宝石 x32"));
            }
            else {
                int amount = 25;
                giveItemToPlayer(player, new ItemStack(Blocks.EMERALD_BLOCK, amount));
                player.sendSystemMessage(Component.literal("§d§l[高级抽奖] §e§l【大奖】§f绿宝石块 x" + amount));
            }
            handled = true;
        }
    }

    private static void handleLottery(Player player, ItemStack stack, Level level) {
        if (!player.getAbilities().instabuild) {
            stack.shrink(1);
        }

        int chance = level.random.nextInt(100);

        if (chance < 10) {
            int amount = 1 + level.random.nextInt(3);
            giveItemToPlayer(player, new ItemStack(ModItems.DAGUO_ALLOY_NUGGET.get(), amount));
            player.sendSystemMessage(Component.literal("§f[抽奖] 获得 §b大果合金粒 x" + amount));
        }
        else if (chance < 40) {
            player.sendSystemMessage(Component.literal("§7[抽奖] 很遗憾，这张奖券什么都没有。"));
        }
        else if (chance < 50) {
            int amount = 1 + level.random.nextInt(4);
            giveItemToPlayer(player, new ItemStack(Items.GHAST_TEAR, amount));
            player.sendSystemMessage(Component.literal("§f[抽奖] 获得 §b恶魂之泪 x" + amount));
        }
        else if (chance < 65) {
            int amount = (int) Math.ceil((3 + level.random.nextInt(8)) / 2.0);
            giveItemToPlayer(player, new ItemStack(Items.EMERALD, amount));
            player.sendSystemMessage(Component.literal("§f[抽奖] 获得 §a绿宝石 x" + amount));
        }
        else if (chance < 75) {
            int iron = (int) Math.ceil((7 + level.random.nextInt(8)) / 2.0);
            int gold = (int) Math.ceil((7 + level.random.nextInt(8)) / 2.0);
            giveItemToPlayer(player, new ItemStack(Items.IRON_INGOT, iron));
            giveItemToPlayer(player, new ItemStack(Items.GOLD_INGOT, gold));
            player.sendSystemMessage(Component.literal("§f[抽奖] 获得 §7铁锭 x" + iron + " §6金锭 x" + gold));
        }
        else if (chance < 85) {
            int amount = (int) Math.ceil((10 + level.random.nextInt(15)) / 2.0);
            giveItemToPlayer(player, new ItemStack(Items.EMERALD, amount));
            player.sendSystemMessage(Component.literal("§f[抽奖] 获得 §a绿宝石 x" + amount));
        }
        else if (chance < 95) {
            int amount = (int) Math.ceil((3 + level.random.nextInt(6)) / 2.0);
            giveItemToPlayer(player, new ItemStack(Items.DIAMOND, amount));
            player.sendSystemMessage(Component.literal("§f[抽奖] 获得 §b钻石 x" + amount));
        }
        else {
            int amount = (int) Math.ceil((25 + level.random.nextInt(40)) / 2.0);
            giveItemToPlayer(player, new ItemStack(Items.EMERALD, amount));
            player.sendSystemMessage(Component.literal("§d§l[抽奖] §b§l【特等奖】§f绿宝石 x" + amount));
        }
    }
}