package asia.zehao.arecadelight;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

// 配置类
public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue LOG_DIRT_BLOCK;
    public static final ModConfigSpec.IntValue MAGIC_NUMBER;
    public static final ModConfigSpec.ConfigValue<String> MAGIC_NUMBER_INTRODUCTION;
    public static final ModConfigSpec.ConfigValue<List<? extends String>> ITEM_STRINGS;

    // ==================== 抽奖配置 ====================
    public static final ModConfigSpec.ConfigValue<List<? extends String>> NORMAL_REWARDS;
    public static final ModConfigSpec.ConfigValue<List<? extends String>> HIGH_LEVEL_REWARDS;

    static {
        LOG_DIRT_BLOCK = BUILDER
                .comment("Whether to log the dirt block on common setup")
                .define("logDirtBlock", true);

        MAGIC_NUMBER = BUILDER
                .comment("A magic number")
                .defineInRange("magicNumber", 42, 0, Integer.MAX_VALUE);

        MAGIC_NUMBER_INTRODUCTION = BUILDER
                .comment("What you want the introduction message to be for the magic number")
                .define("magicNumberIntroduction", "The magic number is... ");

        ITEM_STRINGS = BUILDER
                .comment("A list of items to log on common setup.")
                .defineListAllowEmpty("items", List.of("minecraft:iron_ingot"), () -> "", Config::validateItemName);

        // ==================== 抽奖配置 ====================
        BUILDER.push("lottery");
        BUILDER.comment("========================================");
        BUILDER.comment("抽奖系统配置");
        BUILDER.comment("========================================");
        BUILDER.pop();

        // 普通抽奖池配置
        BUILDER.comment("========================================");
        BUILDER.comment("普通抽奖池配置 (lottery.normal)");
        BUILDER.comment("========================================");
        BUILDER.comment("奖品格式: 名称,权重,物品ID,最小数量,最大数量,消息,稀有度");
        BUILDER.comment("稀有度可选: COMMON, UNCOMMON, RARE, EPIC");
        BUILDER.comment("示例: head_prize,0.05,minecraft:emerald,30,55,§6恭喜！获得头奖！,EPIC");
        BUILDER.push("lottery.normal");
        
        NORMAL_REWARDS = BUILDER
                .comment("普通抽奖奖品列表")
                .defineListAllowEmpty("rewards", 
                    List.of(
                        "head_prize,0.05,minecraft:emerald,30,55,§6恭喜！获得头奖！,EPIC",
                        "medium_prize,0.15,minecraft:emerald,17,25,§a恭喜！获得中等奖！,RARE",
                        "small_prize,0.30,minecraft:emerald,1,5,§e恭喜！获得小奖！,UNCOMMON",
                        "consolation,0.50,,0,0,§7很遗憾，没有中奖...,COMMON"
                    ), 
                    () -> "", 
                    Config::validateRewardString);
        
        BUILDER.pop();

        // 高级抽奖池配置
        BUILDER.comment("========================================");
        BUILDER.comment("高级抽奖池配置 (lottery.high_level)");
        BUILDER.comment("========================================");
        BUILDER.push("lottery.high_level");
        
        HIGH_LEVEL_REWARDS = BUILDER
                .comment("高级抽奖奖品列表")
                .defineListAllowEmpty("rewards", 
                    List.of(
                        "epic_prize,0.10,arecadelight:daguo_alloy_ingot,1,3,§5恭喜！获得史诗大奖！,EPIC",
                        "rare_prize,0.25,minecraft:diamond,5,15,§b恭喜！获得稀有奖励！,RARE",
                        "uncommon_prize,0.35,minecraft:gold_ingot,10,30,§a恭喜！获得不错的奖励！,UNCOMMON",
                        "common_prize,0.30,minecraft:emerald,10,20,§e恭喜！获得奖励！,COMMON"
                    ), 
                    () -> "", 
                    Config::validateRewardString);
        
        BUILDER.pop();

        SPEC = BUILDER.build();
    }

    public static ModConfigSpec SPEC;

    private static boolean validateItemName(final Object obj) {
        return obj instanceof String itemName && BuiltInRegistries.ITEM.containsKey(ResourceLocation.parse(itemName));
    }

    private static boolean validateRewardString(final Object obj) {
        if (!(obj instanceof String)) return false;
        String[] parts = ((String) obj).split(",");
        if (parts.length != 7) return false;
        // 验证物品ID（如果不是空的）
        if (!parts[2].isEmpty() && !BuiltInRegistries.ITEM.containsKey(ResourceLocation.parse(parts[2]))) {
            return false;
        }
        try {
            Double.parseDouble(parts[1]); // 权重
            Integer.parseInt(parts[3]); // 最小数量
            Integer.parseInt(parts[4]); // 最大数量
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // 解析奖励字符串的方法
    public static List<RewardConfig> parseNormalRewards() {
        return parseRewards(NORMAL_REWARDS.get());
    }

    public static List<RewardConfig> parseHighLevelRewards() {
        return parseRewards(HIGH_LEVEL_REWARDS.get());
    }

    private static List<RewardConfig> parseRewards(List<? extends String> rewardStrings) {
        List<RewardConfig> rewards = new ArrayList<>();
        for (String s : rewardStrings) {
            String[] parts = s.split(",");
            if (parts.length == 7) {
                try {
                    RewardConfig config = new RewardConfig();
                    config.name = parts[0];
                    config.weight = Double.parseDouble(parts[1]);
                    config.itemId = parts[2];
                    config.minCount = Integer.parseInt(parts[3]);
                    config.maxCount = Integer.parseInt(parts[4]);
                    config.message = parts[5];
                    config.rarity = parts[6];
                    rewards.add(config);
                } catch (Exception e) {
                    // 忽略无效的配置项
                }
            }
        }
        return rewards;
    }

    public static class RewardConfig {
        public String name;
        public double weight;
        public String itemId;
        public int minCount;
        public int maxCount;
        public String message;
        public String rarity;
    }

    @EventBusSubscriber(modid = ArecaDelight.MODID, bus = EventBusSubscriber.Bus.MOD)
    public static class ConfigEvents {
        @SubscribeEvent
        public static void onConfigReload(ModConfigEvent.Reloading event) {
            if (event.getConfig().getModId().equals(ArecaDelight.MODID)) {
                asia.zehao.arecadelight.item.lottery.LotteryManager.reloadFromConfig();
            }
        }

        @SubscribeEvent
        public static void onConfigLoad(ModConfigEvent.Loading event) {
            if (event.getConfig().getModId().equals(ArecaDelight.MODID)) {
                asia.zehao.arecadelight.item.lottery.LotteryManager.reloadFromConfig();
            }
        }
    }
}
