package asia.zehao.arecadelight.block.entity;

import asia.zehao.arecadelight.ModBlockEntities;
import asia.zehao.arecadelight.screen.CompressedBinlangZhaFurnaceMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AbstractFurnaceBlock;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CompressedBinlangZhaFurnaceBlockEntity extends AbstractFurnaceBlockEntity {

    private final ItemStackHandler itemHandler = new ItemStackHandler(7) {
        @Override
        protected void onContentsChanged(int slot) { setChanged(); }

        @Override
        public boolean isItemValid(int slot, @NotNull ItemStack stack) {
            return switch (slot) {
                case 0, 1, 2 -> true;
                case 3 -> AbstractFurnaceBlockEntity.isFuel(stack);
                case 4, 5, 6 -> false;
                default -> super.isItemValid(slot, stack);
            };
        }
    };

    protected final ContainerData data;
    private int litTime;
    private int litDuration;
    private int cookingProgress;
    private int cookingTotalTime = 200;

    public CompressedBinlangZhaFurnaceBlockEntity(BlockPos pPos, BlockState pBlockState) {
        super(ModBlockEntities.COMPRESSED_BINLANG_ZHA_FURNACE.get(), pPos, pBlockState, RecipeType.SMELTING);

        this.data = new ContainerData() {
            @Override
            public int get(int index) {
                return switch (index) {
                    case 0 -> CompressedBinlangZhaFurnaceBlockEntity.this.litTime;
                    case 1 -> CompressedBinlangZhaFurnaceBlockEntity.this.litDuration;
                    case 2 -> CompressedBinlangZhaFurnaceBlockEntity.this.cookingProgress;
                    case 3 -> CompressedBinlangZhaFurnaceBlockEntity.this.cookingTotalTime;
                    default -> 0;
                };
            }

            @Override
            public void set(int index, int value) {
                switch (index) {
                    case 0 -> CompressedBinlangZhaFurnaceBlockEntity.this.litTime = value;
                    case 1 -> CompressedBinlangZhaFurnaceBlockEntity.this.litDuration = value;
                    case 2 -> CompressedBinlangZhaFurnaceBlockEntity.this.cookingProgress = value;
                    case 3 -> CompressedBinlangZhaFurnaceBlockEntity.this.cookingTotalTime = value;
                }
            }

            @Override
            public int getCount() { return 4; }
        };
    }

    public ItemStackHandler getItemHandler() { return itemHandler; }

    @Override
    protected Component getDefaultName() {
        return Component.translatable("container.arecadelight.compressed_binlang_zha_furnace");
    }

    @Override
    protected AbstractContainerMenu createMenu(int pContainerId, Inventory pPlayerInventory) {
        return new CompressedBinlangZhaFurnaceMenu(pContainerId, pPlayerInventory, this, this.data);
    }

    @Override
    public int getContainerSize() { return 7; }

    @Override
    public boolean isEmpty() {
        for (int i = 0; i < 7; i++) {
            if (!itemHandler.getStackInSlot(i).isEmpty()) return false;
        }
        return true;
    }

    @Override
    public ItemStack getItem(int pSlot) { return itemHandler.getStackInSlot(pSlot); }

    @Override
    public ItemStack removeItem(int pSlot, int pAmount) { return itemHandler.extractItem(pSlot, pAmount, false); }

    @Override
    public ItemStack removeItemNoUpdate(int pSlot) {
        ItemStack stack = itemHandler.getStackInSlot(pSlot);
        itemHandler.setStackInSlot(pSlot, ItemStack.EMPTY);
        return stack;
    }

    @Override
    public void setItem(int pSlot, ItemStack pStack) { itemHandler.setStackInSlot(pSlot, pStack); }

    @Override
    public boolean stillValid(Player pPlayer) {
        if (this.level.getBlockEntity(this.worldPosition) != this) return false;
        return pPlayer.distanceToSqr((double)this.worldPosition.getX() + 0.5D, (double)this.worldPosition.getY() + 0.5D, (double)this.worldPosition.getZ() + 0.5D) <= 64.0D;
    }

    @Override
    public void clearContent() {
        for (int i = 0; i < 7; i++) itemHandler.setStackInSlot(i, ItemStack.EMPTY);
    }

    @Override
    protected void saveAdditional(CompoundTag nbt, HolderLookup.Provider registries) {
        nbt.put("inventory", itemHandler.serializeNBT(registries));
        nbt.putInt("burnTime", litTime);
        nbt.putInt("burnDuration", litDuration);
        nbt.putInt("cookTime", cookingProgress);
        super.saveAdditional(nbt, registries);
    }

    @Override
    protected void loadAdditional(CompoundTag nbt, HolderLookup.Provider registries) {
        super.loadAdditional(nbt, registries);
        itemHandler.deserializeNBT(registries, nbt.getCompound("inventory"));
        litTime = nbt.getInt("burnTime");
        litDuration = nbt.getInt("burnDuration");
        cookingProgress = nbt.getInt("cookTime");
    }

    public static void tick(Level pLevel, BlockPos pPos, BlockState pState, CompressedBinlangZhaFurnaceBlockEntity pBlockEntity) {
        if (pLevel.isClientSide) return;

        boolean initialLitState = pBlockEntity.litTime > 0;
        boolean changed = false;

        if (pBlockEntity.litTime > 0) {
            pBlockEntity.litTime--;
        }

        ItemStack fuelStack = pBlockEntity.itemHandler.getStackInSlot(3);

        if (pBlockEntity.litTime <= 0 && pBlockEntity.canSmeltAny()) {
            int burnTime = fuelStack.getBurnTime(RecipeType.SMELTING);
            if (burnTime > 0) {
                pBlockEntity.litTime = burnTime;
                pBlockEntity.litDuration = burnTime;
                fuelStack.shrink(1);
                changed = true;
            }
        }

        if (pBlockEntity.litTime > 0 && pBlockEntity.canSmeltAny()) {
            pBlockEntity.cookingProgress++;
            if (pBlockEntity.cookingProgress >= pBlockEntity.cookingTotalTime) {
                pBlockEntity.cookingProgress = 0;
                pBlockEntity.smeltAllPossible();
                changed = true;
            }
        } else {
            pBlockEntity.cookingProgress = 0;
        }

        if (initialLitState != (pBlockEntity.litTime > 0)) {
            pState = pState.setValue(AbstractFurnaceBlock.LIT, pBlockEntity.litTime > 0);
            pLevel.setBlock(pPos, pState, 3);
            changed = true;
        }

        if (changed) {
            pBlockEntity.setChanged();
        }
    }

    private boolean canSmelt(int slot) {
        ItemStack input = itemHandler.getStackInSlot(slot);
        if (input.isEmpty()) return false;

        SingleRecipeInput recipeInput = new SingleRecipeInput(input);
        var recipeHolder = level.getRecipeManager().getRecipeFor(RecipeType.SMELTING, recipeInput, level);
        if (recipeHolder.isEmpty()) return false;

        ItemStack result = recipeHolder.get().value().getResultItem(level.registryAccess());
        ItemStack outputSlot = itemHandler.getStackInSlot(slot + 4);

        if (outputSlot.isEmpty()) return true;
        if (!ItemStack.isSameItem(outputSlot, result)) return false;
        return outputSlot.getCount() + result.getCount() <= outputSlot.getMaxStackSize();
    }

    private boolean canSmeltAny() {
        for (int i = 0; i < 3; i++) {
            if (canSmelt(i)) return true;
        }
        return false;
    }

    private void smeltAllPossible() {
        for (int i = 0; i < 3; i++) {
            if (canSmelt(i)) {
                ItemStack input = itemHandler.getStackInSlot(i);
                SingleRecipeInput recipeInput = new SingleRecipeInput(input);
                var recipeHolder = level.getRecipeManager().getRecipeFor(RecipeType.SMELTING, recipeInput, level);
                if (recipeHolder.isPresent()) {
                    ItemStack result = recipeHolder.get().value().getResultItem(level.registryAccess());
                    ItemStack outputStack = itemHandler.getStackInSlot(i + 4);
                    if (outputStack.isEmpty()) {
                        itemHandler.setStackInSlot(i + 4, result.copy());
                    } else if (ItemStack.isSameItem(outputStack, result)) {
                        outputStack.grow(result.getCount());
                    }
                    input.shrink(1);
                    this.setChanged();
                }
            }
        }
    }
}
