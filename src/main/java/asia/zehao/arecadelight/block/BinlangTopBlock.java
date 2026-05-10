package asia.zehao.arecadelight.block;

import asia.zehao.arecadelight.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;

public class BinlangTopBlock extends Block implements BonemealableBlock {
    public static final BooleanProperty MATURE = BooleanProperty.create("mature");

    @Override
    public MapCodec<? extends Block> codec() {
        return simpleCodec(BinlangTopBlock::new);
    }

    public BinlangTopBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(MATURE, false));
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (state.getValue(MATURE)) {
            if (!level.isClientSide) {
                popResource(level, pos, new ItemStack(ModItems.QING_BINLANG.get(), 1));
                level.setBlock(pos, state.setValue(MATURE, false), 3);
                level.scheduleTick(pos, this, getMatureTime(level.random));
            }
            return ItemInteractionResult.sidedSuccess(level.isClientSide);
        }

        ItemStack itemInHand = player.getItemInHand(hand);
        if (itemInHand.getItem() == Items.BONE_MEAL && !state.getValue(MATURE)) {
            if (!level.isClientSide) {
                level.setBlock(pos, state.setValue(MATURE, true), 3);
                itemInHand.shrink(1);
                level.levelEvent(1505, pos, 0);
            }
            return ItemInteractionResult.sidedSuccess(level.isClientSide);
        }

        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!state.getValue(MATURE)) {
            level.setBlock(pos, state.setValue(MATURE, true), 3);
        }
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean isMoving) {
        if (!level.isClientSide && !state.getValue(MATURE)) {
            level.scheduleTick(pos, this, getMatureTime(level.random));
        }
    }

    private int getMatureTime(RandomSource random) {
        return 12000 + random.nextInt(6000);
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state) {
        return !state.getValue(MATURE);
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        if (!state.getValue(MATURE)) {
            level.setBlock(pos, state.setValue(MATURE, true), 3);
        }
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(MATURE);
    }
}
