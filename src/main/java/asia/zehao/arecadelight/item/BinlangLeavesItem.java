package asia.zehao.arecadelight.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public class BinlangLeavesItem extends Item {
    public BinlangLeavesItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);

        if (!level.isClientSide) {
            ItemStack shears = findShears(player);
            if (!shears.isEmpty()) {
                shears.hurtAndBreak(1, player, EquipmentSlot.MAINHAND);

                itemStack.shrink(1);

                ItemStack string = new ItemStack(Items.STRING, 2);
                if (!player.getInventory().add(string)) {
                    player.drop(string, false);
                }

                return InteractionResultHolder.sidedSuccess(itemStack, level.isClientSide());
            }
        }

        return InteractionResultHolder.pass(itemStack);
    }

    private ItemStack findShears(Player player) {
        if (player.getMainHandItem().getItem() == Items.SHEARS) {
            return player.getMainHandItem();
        }
        if (player.getOffhandItem().getItem() == Items.SHEARS) {
            return player.getOffhandItem();
        }

        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            ItemStack stack = player.getInventory().getItem(i);
            if (stack.getItem() == Items.SHEARS) {
                return stack;
            }
        }
        return ItemStack.EMPTY;
    }
}
