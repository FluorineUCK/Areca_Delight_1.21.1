package asia.zehao.arecadelight.block.entity;

import asia.zehao.arecadelight.ModBlockEntities;
import asia.zehao.arecadelight.recipe.DaguoWorkstationRecipe;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public class DaguoWorkstationBlockEntity extends BlockEntity implements MenuProvider {
    private final ItemStackHandler itemHandler = new ItemStackHandler(3) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }
    };

    protected final ContainerData data;
    private int progress = 0;
    private int maxProgress = 72;

    public DaguoWorkstationBlockEntity(BlockPos pPos, BlockState pBlockState) {
        super(ModBlockEntities.DAGUO_WORKSTATION.get(), pPos, pBlockState);
        this.data = new ContainerData() {
            @Override
            public int get(int pIndex) {
                return switch (pIndex) {
                    case 0 -> DaguoWorkstationBlockEntity.this.progress;
                    case 1 -> DaguoWorkstationBlockEntity.this.maxProgress;
                    default -> 0;
                };
            }

            @Override
            public void set(int pIndex, int pValue) {
                switch (pIndex) {
                    case 0 -> DaguoWorkstationBlockEntity.this.progress = pValue;
                    case 1 -> DaguoWorkstationBlockEntity.this.maxProgress = pValue;
                }
            }

            @Override
            public int getCount() {
                return 2;
            }
        };
    }

    public IItemHandler getItemHandler() {
        return itemHandler;
    }

    public ContainerData getContainerData() {
        return data;
    }

    @Override
    public Component getDisplayName() {
        return Component.literal("大果工作台");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int pContainerId, Inventory pPlayerInventory, Player pPlayer) {
        return new DaguoWorkstationMenu(pContainerId, pPlayerInventory, this, this.data);
    }

    @Override
    protected void saveAdditional(CompoundTag pTag, HolderLookup.Provider registries) {
        pTag.put("inventory", itemHandler.serializeNBT(registries));
        pTag.putInt("daguo_workstation.progress", progress);
        super.saveAdditional(pTag, registries);
    }

    @Override
    protected void loadAdditional(CompoundTag pTag, HolderLookup.Provider registries) {
        super.loadAdditional(pTag, registries);
        itemHandler.deserializeNBT(registries, pTag.getCompound("inventory"));
        progress = pTag.getInt("daguo_workstation.progress");
    }

    public static void tick(Level pLevel, BlockPos pPos, BlockState pState, DaguoWorkstationBlockEntity pBlockEntity) {
        if (pLevel.isClientSide()) return;

        if (hasRecipe(pBlockEntity)) {
            pBlockEntity.progress++;
            setChanged(pLevel, pPos, pState);

            if (pBlockEntity.progress >= pBlockEntity.maxProgress) {
                craftItem(pBlockEntity);
            }
        } else {
            pBlockEntity.progress = 0;
            setChanged(pLevel, pPos, pState);
        }
    }

    private static void craftItem(DaguoWorkstationBlockEntity pBlockEntity) {
        Level level = pBlockEntity.level;
        SimpleContainer inventory = new SimpleContainer(pBlockEntity.itemHandler.getSlots());
        for (int i = 0; i < pBlockEntity.itemHandler.getSlots(); i++) {
            inventory.setItem(i, pBlockEntity.itemHandler.getStackInSlot(i));
        }

        DaguoWorkstationRecipe.DaguoInput input = new DaguoWorkstationRecipe.DaguoInput(
                inventory.getItem(0), inventory.getItem(1), inventory.getItem(2));

        var recipeHolder = level.getRecipeManager()
                .getRecipeFor(DaguoWorkstationRecipe.Type.INSTANCE, input, level);

        if (recipeHolder.isPresent()) {
            DaguoWorkstationRecipe recipe = recipeHolder.get().value();
            pBlockEntity.itemHandler.extractItem(0, 1, false);
            pBlockEntity.itemHandler.extractItem(1, 1, false);
            pBlockEntity.itemHandler.setStackInSlot(2, new ItemStack(recipe.getResultItem(level.registryAccess()).getItem(),
                    pBlockEntity.itemHandler.getStackInSlot(2).getCount() + recipe.getResultItem(level.registryAccess()).getCount()));
            pBlockEntity.progress = 0;
        }
    }

    private static boolean hasRecipe(DaguoWorkstationBlockEntity entity) {
        Level level = entity.level;
        SimpleContainer inventory = new SimpleContainer(entity.itemHandler.getSlots());
        for (int i = 0; i < entity.itemHandler.getSlots(); i++) {
            inventory.setItem(i, entity.itemHandler.getStackInSlot(i));
        }

        DaguoWorkstationRecipe.DaguoInput input = new DaguoWorkstationRecipe.DaguoInput(
                inventory.getItem(0), inventory.getItem(1), inventory.getItem(2));

        var recipeHolder = level.getRecipeManager()
                .getRecipeFor(DaguoWorkstationRecipe.Type.INSTANCE, input, level);

        return recipeHolder.isPresent() && canInsertAmountIntoOutputSlot(inventory) &&
                canInsertItemIntoOutputSlot(inventory, recipeHolder.get().value().getResultItem(level.registryAccess()));
    }

    private static boolean canInsertItemIntoOutputSlot(SimpleContainer inventory, ItemStack stack) {
        return inventory.getItem(2).isEmpty() || inventory.getItem(2).is(stack.getItem());
    }

    private static boolean canInsertAmountIntoOutputSlot(SimpleContainer inventory) {
        return inventory.getItem(2).getMaxStackSize() > inventory.getItem(2).getCount();
    }
}
