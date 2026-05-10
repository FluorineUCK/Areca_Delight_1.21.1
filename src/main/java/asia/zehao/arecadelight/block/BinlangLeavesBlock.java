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
                .setValue(HAS_LEAF, true));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(BlockStateProperties.DISTANCE, BlockStateProperties.PERSISTENT, BlockStateProperties.WATERLOGGED, HAS_LEAF);
    }

    @Override
    public boolean isRandomlyTicking(BlockState state) {
        return state.getValue(BlockStateProperties.DISTANCE) == 7 && !state.getValue(BlockStateProperties.PERSISTENT);
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (this.decaying(state)) {
            dropResources(state, level, pos);
            level.removeBlock(pos, false);
        }
    }

    @Override
    public BlockState updateShape(BlockState state, Direction facing, BlockState facingState, LevelAccessor level, BlockPos currentPos, BlockPos facingPos) {
        int currentDistance = state.getValue(BlockStateProperties.DISTANCE);
        int fromNeighbor = getCustomDistanceAt(facingState) + 1;

        // 如果邻居提供了更近的距离，更新并调度 tick
        if (fromNeighbor < currentDistance) {
            BlockState newState = state.setValue(BlockStateProperties.DISTANCE, fromNeighbor);
            level.scheduleTick(currentPos, this, 1);
            return newState;
        }

        // 仍然调度 tick 以确保重新检查所有邻居
        level.scheduleTick(currentPos, this, 1);
        return state;
    }

    // 处理调度的 tick - 根据所有邻居更新 DISTANCE
    @Override
    public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        int newDistance = 7;
        for (Direction dir : Direction.values()) {
            BlockState neighbor = level.getBlockState(pos.relative(dir));
            int fromNeighbor = getCustomDistanceAt(neighbor) + 1;
            newDistance = Math.min(newDistance, fromNeighbor);
        }
        if (newDistance != state.getValue(BlockStateProperties.DISTANCE)) {
            level.setBlock(pos, state.setValue(BlockStateProperties.DISTANCE, newDistance), 2);
        }
    }

    // 自定义距离计算方法
    private static int getCustomDistanceAt(BlockState state) {
        Block block = state.getBlock();
        ResourceLocation blockId = BuiltInRegistries.BLOCK.getKey(block);
        String blockName = blockId != null ? blockId.toString() : "";

        // 检查是否是原木标签中的方块
        if (state.is(net.minecraft.tags.BlockTags.LOGS)) {
            return 0;
        }
        // 检查是否是自定义树干方块（通过方块ID直接检查）
        if (blockName.equals("arecadelight:binlang_stage4_bottom")
                || blockName.equals("arecadelight:binlang_stage4_middle")
                || blockName.equals("arecadelight:binlang_stage4_top")
                || blockName.equals("arecadelight:ancient_log_bottom")
                || blockName.equals("arecadelight:ancient_log_middle")
                || blockName.equals("arecadelight:ancient_log_full")) {
            return 0;
        }
        // 如果相邻方块是叶子块，返回其距离值；否则返回7
        return block instanceof LeavesBlock ? state.getValue(BlockStateProperties.DISTANCE) : 7;
    }
}
