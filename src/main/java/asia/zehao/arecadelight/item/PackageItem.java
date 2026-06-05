package asia.zehao.arecadelight.item;

import asia.zehao.arecadelight.ModItems;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.function.Supplier;

public class PackageItem extends Item {
    private final Supplier<ItemStack> containedItemSupplier;

    public PackageItem(Properties properties, Supplier<ItemStack> containedItemSupplier) {
        super(properties);
        this.containedItemSupplier = containedItemSupplier;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);

        if (!level.isClientSide) {
            itemStack.shrink(1);

            ItemStack containedItem = containedItemSupplier.get();
            if (!player.getInventory().add(containedItem)) {
                player.drop(containedItem, false);
            }

            if (itemStack.getItem() != ModItems.JINDAO.get()) {
                ItemStack lotteryTicket = new ItemStack(ModItems.CHOUJIANG_QUAN.get());
                if (!player.getInventory().add(lotteryTicket)) {
                    player.drop(lotteryTicket, false);
                }
            }
        }

        return InteractionResultHolder.sidedSuccess(itemStack, level.isClientSide());
    }
}
