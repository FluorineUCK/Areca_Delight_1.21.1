package asia.zehao.arecadelight.item.lottery;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.network.chat.Component;

public class LotteryReward {
    private final String name;
    private final double weight;
    private final Item item;
    private final int minCount;
    private final int maxCount;
    private final Component displayMessage;
    private final Rarity rarity;

    public enum Rarity {
        COMMON,
        UNCOMMON,
        RARE,
        EPIC
    }

    public LotteryReward(String name, double weight, Item item, int minCount, int maxCount, Component displayMessage, Rarity rarity) {
        this.name = name;
        this.weight = weight;
        this.item = item;
        this.minCount = minCount;
        this.maxCount = maxCount;
        this.displayMessage = displayMessage;
        this.rarity = rarity;
    }

    public ItemStack generateReward(java.util.Random random) {
        int count = minCount + random.nextInt(maxCount - minCount + 1);
        return new ItemStack(item, count);
    }

    public String getName() { return name; }
    public double getWeight() { return weight; }
    public Item getItem() { return item; }
    public Component getDisplayMessage() { return displayMessage; }
    public Rarity getRarity() { return rarity; }
}
