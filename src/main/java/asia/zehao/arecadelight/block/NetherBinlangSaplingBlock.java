package asia.zehao.arecadelight.block;

import asia.zehao.arecadelight.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import com.mojang.serialization.MapCodec;

public class NetherBinlangSaplingBlock extends BinlangSaplingBlock {

    @Override
    public MapCodec<? extends BinlangSaplingBlock> codec() {
        return simpleCodec(NetherBinlangSaplingBlock::new);
    }

    public NetherBinlangSaplingBlock(Properties properties) {
        super(properties);
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockPos groundPos = pos.below();
        BlockState groundState = level.getBlockState(groundPos);
        return groundState.is(Blocks.NETHERRACK) ||
                groundState.is(Blocks.CRIMSON_NYLIUM) ||
                groundState.is(Blocks.WARPED_NYLIUM) ||
                groundState.is(Blocks.SOUL_SAND) ||
                groundState.is(Blocks.SOUL_SOIL);
    }

    @Override
    public void advanceTree(ServerLevel level, BlockPos pos, BlockState state, RandomSource random, boolean isInstant) {
        if (!isInstant && state.getValue(STAGE) == 0) {
            level.setBlock(pos, state.setValue(STAGE, 1), 4);
            return;
        }

        if (!level.isEmptyBlock(pos.above())) return;

        level.setBlock(pos, Blocks.AIR.defaultBlockState(), 4);
        if (!generateNetherTree(level, pos, random)) {
            level.setBlock(pos, state, 4);
        } else {
            level.levelEvent(2005, pos, 0);
        }
    }

    private boolean generateNetherTree(ServerLevel level, BlockPos pos, RandomSource random) {
        int height = 7 + random.nextInt(4);
        BlockPos.MutableBlockPos cursor = pos.mutable();
        BlockState leafState = ModBlocks.NETHER_BINLANG_LEAVES.get().defaultBlockState();

        // 放置树干底部
        level.setBlock(cursor, ModBlocks.NETHER_BINLANG_STEM_BOTTOM.get().defaultBlockState(), 3);
        cursor.move(Direction.UP);

        // 放置树干中部
        for (int i = 1; i < height; i++) {
            level.setBlock(cursor, ModBlocks.NETHER_BINLANG_STEM_MIDDLE.get().defaultBlockState(), 3);
            cursor.move(Direction.UP);
        }

        // 树冠中心方块（树顶）
        BlockPos crownCenter = cursor.immutable();
        level.setBlock(crownCenter, ModBlocks.NETHER_BINLANG_STEM_BOTTOM.get().defaultBlockState(), 3);

        // 水平方向树叶（半径为4）
        for (Direction dir : Direction.Plane.HORIZONTAL) {
            for (int i = 1; i <= 4; i++) {
                BlockPos leafPos = crownCenter.relative(dir, i);
                safePlaceLeaf(level, leafPos, leafState);

                if (i == 4) {
                    safePlaceLeaf(level, leafPos.below(), leafState);
                }
            }
        }

        // 顶层树叶（球形区域）
        BlockPos topLayer = crownCenter.above();
        for (int dx = -3; dx <= 3; dx++) {
            for (int dz = -3; dz <= 3; dz++) {
                if (Math.abs(dx) + Math.abs(dz) <= 3) {
                    BlockPos leafPos = topLayer.offset(dx, 0, dz);
                    safePlaceLeaf(level, leafPos, leafState);
                }
            }
        }

        return true;
    }

    protected void safePlaceLeaf(ServerLevel level, BlockPos pos, BlockState state) {
        if (level.isEmptyBlock(pos) || level.getBlockState(pos).canBeReplaced()) {
            if (state.hasProperty(BlockStateProperties.PERSISTENT)) {
                state = state.setValue(BlockStateProperties.PERSISTENT, false);
            }
            if (state.hasProperty(BlockStateProperties.DISTANCE)) {
                state = state.setValue(BlockStateProperties.DISTANCE, 7);
            }
            level.setBlock(pos, state, 3);
        }
    }
}