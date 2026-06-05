package asia.zehao.arecadelight.screen;

import asia.zehao.arecadelight.ModBlocks;
import asia.zehao.arecadelight.ModMenuTypes;
import asia.zehao.arecadelight.block.entity.CompressedBinlangZhaFurnaceBlockEntity;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.items.SlotItemHandler;

public class CompressedBinlangZhaFurnaceMenu extends AbstractContainerMenu {
    private final CompressedBinlangZhaFurnaceBlockEntity blockEntity;
    private final Level level;
    private final ContainerData data;

    // Required no-arg constructor for MenuType
    public CompressedBinlangZhaFurnaceMenu(int pContainerId, Inventory inv) {
        this(pContainerId, inv, (BlockEntity) null, new SimpleContainerData(4));
    }

    public CompressedBinlangZhaFurnaceMenu(int pContainerId, Inventory inv, FriendlyByteBuf extraData) {
        this(pContainerId, inv, inv.player.level().getBlockEntity(extraData.readBlockPos()), new SimpleContainerData(4));
    }

    public CompressedBinlangZhaFurnaceMenu(int pContainerId, Inventory inv, BlockEntity entity, ContainerData data) {
        super(ModMenuTypes.COMPRESSED_BINLANG_ZHA_FURNACE_MENU.get(), pContainerId);
        checkContainerSize(inv, 7);
        this.blockEntity = (CompressedBinlangZhaFurnaceBlockEntity) entity;
        this.level = inv.player.level();
        this.data = data;

        // Create a dummy handler when entity is null (client-side creation)
        net.neoforged.neoforge.items.IItemHandler handler;
        if (this.blockEntity != null) {
            handler = this.blockEntity.getItemHandler();
        } else {
            handler = new net.neoforged.neoforge.items.wrapper.InvWrapper(new SimpleContainer(7));
        }

        this.addSlot(new SlotItemHandler(handler, 0, 37, 17));
        this.addSlot(new SlotItemHandler(handler, 1, 55, 17));
        this.addSlot(new SlotItemHandler(handler, 2, 73, 17));
        this.addSlot(new SlotItemHandler(handler, 3, 55, 53));
        this.addSlot(new SlotItemHandler(handler, 4, 109, 35));
        this.addSlot(new SlotItemHandler(handler, 5, 127, 35));
        this.addSlot(new SlotItemHandler(handler, 6, 145, 35));

        addDataSlots(data);
        addPlayerInventory(inv);
        addPlayerHotbar(inv);
    }

    public boolean isLit() { return data.get(0) > 0; }

    public int getLitProgress() {
        int i = data.get(1);
        if (i == 0) i = 200;
        return data.get(0) * 13 / i;
    }

    public int getBurnProgress() {
        int i = data.get(2);
        int j = data.get(3);
        return j != 0 && i != 0 ? i * 24 / j : 0;
    }

    @Override
    public ItemStack quickMoveStack(Player playerIn, int pIndex) {
        Slot sourceSlot = slots.get(pIndex);
        if (sourceSlot == null || !sourceSlot.hasItem()) return ItemStack.EMPTY;
        ItemStack sourceStack = sourceSlot.getItem();
        ItemStack copyStack = sourceStack.copy();
        if (pIndex >= 36 && pIndex <= 42) {
            if (!moveItemStackTo(sourceStack, 0, 36, true)) return ItemStack.EMPTY;
        } else {
            if (sourceStack.getBurnTime(RecipeType.SMELTING) > 0) {
                if (!moveItemStackTo(sourceStack, 39, 40, false)) return ItemStack.EMPTY;
            } else {
                if (!moveItemStackTo(sourceStack, 36, 39, false)) return ItemStack.EMPTY;
            }
        }

        if (sourceStack.getCount() == copyStack.getCount()) return ItemStack.EMPTY;
        sourceSlot.onTake(playerIn, sourceStack);
        return copyStack;
    }

    @Override
    public boolean stillValid(Player pPlayer) {
        if (blockEntity == null) return false;
        return stillValid(ContainerLevelAccess.create(level, blockEntity.getBlockPos()), pPlayer, ModBlocks.COMPRESSED_BINLANG_ZHA_FURNACE.get());
    }

    private void addPlayerInventory(Inventory playerInventory) {
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.addSlot(new Slot(playerInventory, j + i * 9 + 9, 8 + j * 18, 84 + i * 18));
            }
        }
    }

    private void addPlayerHotbar(Inventory playerInventory) {
        for (int i = 0; i < 9; ++i) {
            this.addSlot(new Slot(playerInventory, i, 8 + i * 18, 142));
        }
    }
}
