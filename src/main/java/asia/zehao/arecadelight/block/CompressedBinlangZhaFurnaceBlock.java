package asia.zehao.arecadelight.block;

import asia.zehao.arecadelight.ModBlockEntities;
import asia.zehao.arecadelight.block.entity.CompressedBinlangZhaFurnaceBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AbstractFurnaceBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class CompressedBinlangZhaFurnaceBlock extends AbstractFurnaceBlock {
    @Override
    protected MapCodec<? extends AbstractFurnaceBlock> codec() {
        return simpleCodec(CompressedBinlangZhaFurnaceBlock::new);
    }

    public CompressedBinlangZhaFurnaceBlock(Properties pProperties) {
        super(pProperties);
    }

    @Override
    protected void openContainer(Level pLevel, BlockPos pPos, Player pPlayer) {
        BlockEntity blockentity = pLevel.getBlockEntity(pPos);
        if (blockentity instanceof CompressedBinlangZhaFurnaceBlockEntity be) {
            pPlayer.openMenu(be, pPos);
        }
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pPos, BlockState pState) {
        return new CompressedBinlangZhaFurnaceBlockEntity(pPos, pState);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level pLevel, BlockState pState, BlockEntityType<T> pBlockType) {
        if (pLevel.isClientSide) return null;
        return createTickerHelper(pBlockType, ModBlockEntities.COMPRESSED_BINLANG_ZHA_FURNACE.get(),
                CompressedBinlangZhaFurnaceBlockEntity::tick);
    }
}
