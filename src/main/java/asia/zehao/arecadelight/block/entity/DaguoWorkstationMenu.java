package asia.zehao.arecadelight.block.entity;

import asia.zehao.arecadelight.ModBlocks;
import asia.zehao.arecadelight.ModMenuTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.items.SlotItemHandler;

public class DaguoWorkstationMenu extends AbstractContainerMenu {
    private final DaguoWorkstationBlockEntity blockEntity;
    private final Level level;
    private final ContainerData data;

    public DaguoWorkstationMenu(int pContainerId, Inventory inv, FriendlyByteBuf extraData) {
        this(pContainerId, inv, (DaguoWorkstationBlockEntity) inv.player.level().getBlockEntity(extraData.readBlockPos()), new SimpleContainerData(2));
    }

    public DaguoWorkstationMenu(int pContainerId, Inventory inv) {
        this(pContainerId, inv, (DaguoWorkstationBlockEntity) null, new SimpleContainerData(2));
    }

    protected DaguoWorkstationMenu(int pContainerId, Inventory inv, DaguoWorkstationBlockEntity entity, ContainerData data) {
        super(ModMenuTypes.DAGUO_WORKSTATION_MENU.get(), pContainerId);
        checkContainerDataCount(data, 2);
        this.blockEntity = entity;
        this.level = inv.player.level();
        this.data = data;

        addPlayerInventory(inv);
        addPlayerHotbar(inv);

        if (this.blockEntity != null) {
            var handler = this.blockEntity.getItemHandler();
            this.addSlot(new SlotItemHandler(handler, 0, 44, 33));
            this.addSlot(new SlotItemHandler(handler, 1, 66, 33));
            this.addSlot(new SlotItemHandler(handler, 2, 124, 33));
        }

        addDataSlots(data);
    }

    public static DaguoWorkstationMenu createServerMenu(int pContainerId, Inventory inv, DaguoWorkstationBlockEntity blockEntity) {
        return new DaguoWorkstationMenu(pContainerId, inv, blockEntity, blockEntity.getContainerData());
    }

    public boolean isCrafting() {
        return data.get(0) > 0;
    }

    public int getScaledProgress() {
        int progress = this.data.get(0);
        int maxProgress = this.data.get(1);
        int progressArrowSize = 26;
        return maxProgress != 0 && progress != 0 ? progress * progressArrowSize / maxProgress : 0;
    }

    @Override
    public ItemStack quickMoveStack(Player playerIn, int pIndex) {
        Slot sourceSlot = slots.get(pIndex);
        if (sourceSlot == null || !sourceSlot.hasItem()) return ItemStack.EMPTY;
        ItemStack sourceStack = sourceSlot.getItem();
        ItemStack copyStack = sourceStack.copy();

        if (pIndex < 36) {
            if (!moveItemStackTo(sourceStack, 36, 39, false)) return ItemStack.EMPTY;
        } else if (pIndex < 39) {
            if (!moveItemStackTo(sourceStack, 0, 36, false)) return ItemStack.EMPTY;
        } else {
            return ItemStack.EMPTY;
        }

        if (sourceStack.getCount() == 0) {
            sourceSlot.set(ItemStack.EMPTY);
        } else {
            sourceSlot.setChanged();
        }

        sourceSlot.onTake(playerIn, sourceStack);
        return copyStack;
    }

    @Override
    public boolean stillValid(Player pPlayer) {
        return stillValid(ContainerLevelAccess.create(level, blockEntity != null ? blockEntity.getBlockPos() : BlockPos.ZERO),
                pPlayer, ModBlocks.DAGUO_WORKSTATION.get());
    }

    private void addPlayerInventory(Inventory playerInventory) {
        for (int i = 0; i < 3; ++i) {
            for (int l = 0; l < 9; ++l) {
                this.addSlot(new Slot(playerInventory, l + i * 9 + 9, 8 + l * 18, 84 + i * 18));
            }
        }
    }

    private void addPlayerHotbar(Inventory playerInventory) {
        for (int i = 0; i < 9; ++i) {
            this.addSlot(new Slot(playerInventory, i, 8 + i * 18, 142));
        }
    }
}
