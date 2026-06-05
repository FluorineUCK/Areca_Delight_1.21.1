package asia.zehao.arecadelight.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

public class BinlangLeavesBlock extends LeavesBlock {
    public static final BooleanProperty HAS_LEAF = BooleanProperty.create("has_leaf");
    public static final BooleanProperty FALL_PENDING = BooleanProperty.create("fall_pending");
    private static final int FALL_DELAY_TICKS = 20;

    @Override
    public MapCodec<? extends LeavesBlock> codec() {
        return simpleCodec(BinlangLeavesBlock::new);
    }

    public BinlangLeavesBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(BlockStateProperties.DISTANCE, 7)
                .setValue(BlockStateProperties.PERSISTENT, false)
                .setValue(BlockStateProperties.WATERLOGGED, false)
                .setValue(HAS_LEAF, true)
                .setValue(FALL_PENDING, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(BlockStateProperties.DISTANCE, BlockStateProperties.PERSISTENT,
                BlockStateProperties.WATERLOGGED, HAS_LEAF, FALL_PENDING);
    }

    @Override
    public boolean isRandomlyTicking(BlockState state) {
        return state.getValue(BlockStateProperties.DISTANCE) == 7 && !state.getValue(BlockStateProperties.PERSISTENT);
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (this.decaying(state)) {
            removeLeaf(level, pos, state);
        }
    }

    @Override
    public BlockState updateShape(BlockState state, Direction facing, BlockState facingState, LevelAccessor level, BlockPos currentPos, BlockPos facingPos) {
        int currentDistance = state.getValue(BlockStateProperties.DISTANCE);
        int fromNeighbor = getCustomDistanceAt(facingState) + 1;

        if (fromNeighbor < currentDistance) {
            BlockState newState = state.setValue(BlockStateProperties.DISTANCE, fromNeighbor);
            level.scheduleTick(currentPos, this, 1);
            return newState;
        }
        level.scheduleTick(currentPos, this, 1);
        return state;
    }

    @Override
    public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        // 如果已经标记为 pending fall，则直接凋落
        if (state.getValue(FALL_PENDING)) {
            if (state.getValue(BlockStateProperties.DISTANCE) >= 7 && !state.getValue(BlockStateProperties.PERSISTENT)) {
                removeLeaf(level, pos, state);
            }
            return;
        }

        // 正常更新距离
        int newDistance = 7;
        for (Direction dir : Direction.values()) {
            BlockState neighbor = level.getBlockState(pos.relative(dir));
            int fromNeighbor = getCustomDistanceAt(neighbor) + 1;
            newDistance = Math.min(newDistance, fromNeighbor);
        }

        BlockState current = state;
        if (newDistance != state.getValue(BlockStateProperties.DISTANCE)) {
            current = state.setValue(BlockStateProperties.DISTANCE, newDistance);
            level.setBlock(pos, current, 2);
        }

        // 如果距离达到 7 且不是持久叶子，且尚未标记 pending fall，则标记并延迟凋落
        if (!current.getValue(BlockStateProperties.PERSISTENT)
                && current.getValue(BlockStateProperties.DISTANCE) >= 7
                && !current.getValue(FALL_PENDING)) {
            level.setBlock(pos, current.setValue(FALL_PENDING, true), 2);
            level.scheduleTick(pos, this, FALL_DELAY_TICKS);
        }
    }

    private static int getCustomDistanceAt(BlockState state) {
        Block block = state.getBlock();
        ResourceLocation blockId = BuiltInRegistries.BLOCK.getKey(block);
        String blockName = blockId != null ? blockId.toString() : "";

        if (state.is(net.minecraft.tags.BlockTags.LOGS)) {
            return 0;
        }
        if (blockName.equals("arecadelight:binlang_stage4_bottom")
                || blockName.equals("arecadelight:binlang_stage4_middle")
                || blockName.equals("arecadelight:binlang_stage4_top")
                || blockName.equals("arecadelight:ancient_log_bottom")
                || blockName.equals("arecadelight:ancient_log_middle")
                || blockName.equals("arecadelight:ancient_log_full")
                || blockName.equals("arecadelight:nether_binlang_stem_middle")
                || blockName.equals("arecadelight:nether_binlang_stem_bottom"))
        {
            return 0;
        }
        return block instanceof LeavesBlock ? state.getValue(BlockStateProperties.DISTANCE) : 7;
    }

    private void removeLeaf(ServerLevel level, BlockPos pos, BlockState state) {
        dropResources(state, level, pos);
        level.removeBlock(pos, false);
    }
}