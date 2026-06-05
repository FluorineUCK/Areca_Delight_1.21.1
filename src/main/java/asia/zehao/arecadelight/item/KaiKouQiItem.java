package asia.zehao.arecadelight.item;

import asia.zehao.arecadelight.ModAttachments;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class KaiKouQiItem extends Item {
    public KaiKouQiItem(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        if (!level.isClientSide()) {
            int currentCount = player.getData(ModAttachments.TOTAL_DAGUO_EATEN);
            player.sendSystemMessage(Component.literal("目前大果死亡计数器数量为: ")
                    .append(Component.literal(currentCount + "/150").withStyle(ChatFormatting.YELLOW)));
        }
        return InteractionResultHolder.sidedSuccess(player.getItemInHand(hand), level.isClientSide());
    }

    @Override
    public void appendHoverText(ItemStack pStack, @Nullable TooltipContext pContext, List<Component> pTooltipComponents, TooltipFlag pIsAdvanced) {
        pTooltipComponents.add(Component.translatable("tooltip.arecadelight.kai_kou_qi")
                .withStyle(ChatFormatting.BLUE));
        super.appendHoverText(pStack, pContext, pTooltipComponents, pIsAdvanced);
    }
}
