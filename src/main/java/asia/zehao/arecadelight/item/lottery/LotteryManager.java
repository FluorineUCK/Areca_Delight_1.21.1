package asia.zehao.arecadelight.item.lottery;

import asia.zehao.arecadelight.ArecaDelight;
import asia.zehao.arecadelight.Config;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class LotteryManager {
    private static final Random RANDOM = new Random();
    private static List<LotteryReward> normalRewards = new ArrayList<>();
    private static List<LotteryReward> highLevelRewards = new ArrayList<>();

    static {
        reloadFromConfig();
    }

    public static void reloadFromConfig() {
        ArecaDelight.LOGGER.info("正在重新加载抽奖配置...");
        
        normalRewards = loadRewardsFromConfig(Config.parseNormalRewards(), "普通抽奖");
        highLevelRewards = loadRewardsFromConfig(Config.parseHighLevelRewards(), "高级抽奖");
        
        ArecaDelight.LOGGER.info("普通抽奖配置加载了 {} 个奖品", normalRewards.size());
        ArecaDelight.LOGGER.info("高级抽奖配置加载了 {} 个奖品", highLevelRewards.size());
        
        // 如果配置加载失败或为空，使用默认值
        if (normalRewards.isEmpty()) {
            ArecaDelight.LOGGER.warn("普通抽奖配置为空，使用默认配置");
            initDefaultNormalRewards();
        }
        if (highLevelRewards.isEmpty()) {
            ArecaDelight.LOGGER.warn("高级抽奖配置为空，使用默认配置");
            initDefaultHighLevelRewards();
        }
    }

    private static List<LotteryReward> loadRewardsFromConfig(List<Config.RewardConfig> configs, String poolName) {
        List<LotteryReward> rewards = new ArrayList<>();
        
        if (configs == null || configs.isEmpty()) {
            ArecaDelight.LOGGER.warn("{} 配置为空", poolName);
            return rewards;
        }
        
        for (Config.RewardConfig config : configs) {
            try {
                Item item = null;
                if (config.itemId != null && !config.itemId.isEmpty()) {
                    ResourceLocation itemId = ResourceLocation.parse(config.itemId);
                    if (BuiltInRegistries.ITEM.containsKey(itemId)) {
                        item = BuiltInRegistries.ITEM.get(itemId);
                        ArecaDelight.LOGGER.debug("{} 加载物品: {}", poolName, config.itemId);
                    } else {
                        ArecaDelight.LOGGER.warn("{} 物品不存在: {}", poolName, config.itemId);
                    }
                }
                
                LotteryReward.Rarity rarity = LotteryReward.Rarity.COMMON;
                try {
                    if (config.rarity != null && !config.rarity.isEmpty()) {
                        rarity = LotteryReward.Rarity.valueOf(config.rarity.toUpperCase());
                    }
                } catch (IllegalArgumentException e) {
                    ArecaDelight.LOGGER.warn("{} 无效的稀有度: {}, 使用 COMMON", poolName, config.rarity);
                }

                rewards.add(new LotteryReward(
                    config.name,
                    config.weight,
                    item,
                    config.minCount,
                    config.maxCount,
                    Component.literal(config.message),
                    rarity
                ));
                
                ArecaDelight.LOGGER.info("{} 加载奖品: {}, 权重: {}, 数量: {}-{}", 
                    poolName, config.name, config.weight, config.minCount, config.maxCount);
                    
            } catch (Exception e) {
                ArecaDelight.LOGGER.error("{} 加载奖品失败: {}", poolName, config.name, e);
            }
        }
        return rewards;
    }

    private static void initDefaultNormalRewards() {
        normalRewards = new ArrayList<>();
        normalRewards.add(new LotteryReward(
            "head_prize",
            0.05,
            net.minecraft.world.item.Items.EMERALD,
            30,
            55,
            Component.literal("§6恭喜！获得头奖！"),
            LotteryReward.Rarity.EPIC
        ));

        normalRewards.add(new LotteryReward(
            "medium_prize",
            0.15,
            net.minecraft.world.item.Items.EMERALD,
            17,
            25,
            Component.literal("§a恭喜！获得中等奖！"),
            LotteryReward.Rarity.RARE
        ));

        normalRewards.add(new LotteryReward(
            "small_prize",
            0.30,
            net.minecraft.world.item.Items.EMERALD,
            1,
            5,
            Component.literal("§e恭喜！获得小奖！"),
            LotteryReward.Rarity.UNCOMMON
        ));

        normalRewards.add(new LotteryReward(
            "consolation",
            0.50,
            null,
            0,
            0,
            Component.literal("§7很遗憾，没有中奖..."),
            LotteryReward.Rarity.COMMON
        ));
        
        ArecaDelight.LOGGER.info("已加载普通抽奖默认配置");
    }

    private static void initDefaultHighLevelRewards() {
        highLevelRewards = new ArrayList<>();
        highLevelRewards.add(new LotteryReward(
            "epic_prize",
            0.10,
            asia.zehao.arecadelight.ModItems.DAGUO_ALLOY_INGOT.get(),
            1,
            3,
            Component.literal("§5恭喜！获得史诗大奖！"),
            LotteryReward.Rarity.EPIC
        ));

        highLevelRewards.add(new LotteryReward(
            "rare_prize",
            0.25,
            net.minecraft.world.item.Items.DIAMOND,
            5,
            15,
            Component.literal("§b恭喜！获得稀有奖励！"),
            LotteryReward.Rarity.RARE
        ));

        highLevelRewards.add(new LotteryReward(
            "uncommon_prize",
            0.35,
            net.minecraft.world.item.Items.GOLD_INGOT,
            10,
            30,
            Component.literal("§a恭喜！获得不错的奖励！"),
            LotteryReward.Rarity.UNCOMMON
        ));

        highLevelRewards.add(new LotteryReward(
            "common_prize",
            0.30,
            net.minecraft.world.item.Items.EMERALD,
            10,
            20,
            Component.literal("§e恭喜！获得奖励！"),
            LotteryReward.Rarity.COMMON
        ));
        
        ArecaDelight.LOGGER.info("已加载高级抽奖默认配置");
    }

    public static LotteryResult drawNormal() {
        return draw(normalRewards);
    }

    public static LotteryResult drawHighLevel() {
        return draw(highLevelRewards);
    }

    private static LotteryResult draw(List<LotteryReward> rewards) {
        double value = RANDOM.nextDouble();
        double cumulativeWeight = 0;

        for (LotteryReward reward : rewards) {
            cumulativeWeight += reward.getWeight();
            if (value < cumulativeWeight) {
                ItemStack rewardStack = (reward.getItem() == null) 
                    ? ItemStack.EMPTY 
                    : reward.generateReward(RANDOM);
                return new LotteryResult(reward, rewardStack);
            }
        }

        LotteryReward lastReward = rewards.get(rewards.size() - 1);
        return new LotteryResult(lastReward, ItemStack.EMPTY);
    }

    public static class LotteryResult {
        private final LotteryReward reward;
        private final ItemStack itemStack;

        public LotteryResult(LotteryReward reward, ItemStack itemStack) {
            this.reward = reward;
            this.itemStack = itemStack;
        }

        public LotteryReward getReward() { return reward; }
        public ItemStack getItemStack() { return itemStack; }
        public boolean hasReward() { return !itemStack.isEmpty(); }
    }
}
