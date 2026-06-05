package asia.zehao.arecadelight.item;

import asia.zehao.arecadelight.item.lottery.LotteryManager;
import asia.zehao.arecadelight.item.lottery.LotteryManager.LotteryResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class HighLevelLotteryTicketItem extends Item {
    public HighLevelLotteryTicketItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);

        if (!level.isClientSide) {
            itemStack.shrink(1);

            LotteryResult result = LotteryManager.drawHighLevel();
            if (result.hasReward()) {
                ItemStack reward = result.getItemStack();
                if (!player.getInventory().add(reward)) {
                    player.drop(reward, false);
                }
            }

            // 统一使用聊天框消息
            player.sendSystemMessage(result.getReward().getDisplayMessage());
        }

        return InteractionResultHolder.sidedSuccess(itemStack, level.isClientSide);
    }
}
