package asia.zehao.arecadelight.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public class LotteryTicketItem extends Item {
    public LotteryTicketItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);

        if (!level.isClientSide) {
            itemStack.shrink(1);

            double random = level.random.nextDouble();
            int emeraldCount = 0;
            String message = "";

            if (random < 0.05) {
                emeraldCount = 30 + level.random.nextInt(26);
                message = "恭喜！获得头奖！";
            } else if (random < 0.20) {
                emeraldCount = 17 + level.random.nextInt(9);
                message = "恭喜！获得中等奖！";
            } else if (random < 0.50) {
                emeraldCount = 1 + level.random.nextInt(5);
                message = "恭喜！获得小奖！";
            } else {
                message = "很遗憾，没有中奖...";
            }

            if (emeraldCount > 0) {
                ItemStack emeralds = new ItemStack(Items.EMERALD, emeraldCount);
                if (!player.getInventory().add(emeralds)) {
                    player.drop(emeralds, false);
                }
            }

            player.displayClientMessage(net.minecraft.network.chat.Component.literal(message), true);
        }

        return InteractionResultHolder.sidedSuccess(itemStack, level.isClientSide());
    }
}
