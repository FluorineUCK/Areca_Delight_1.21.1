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

public class AncientBinlangSaplingBlock extends BinlangSaplingBlock {

    @Override
    public MapCodec<? extends BinlangSaplingBlock> codec() {
        return simpleCodec(AncientBinlangSaplingBlock::new);
    }

    public AncientBinlangSaplingBlock(Properties properties) {
        super(properties);
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockPos groundPos = pos.below();
        BlockState groundState = level.getBlockState(groundPos);
        return groundState.is(Blocks.GRASS_BLOCK) || groundState.is(Blocks.DIRT) || groundState.is(Blocks.FARMLAND);
    }

    @Override
    public void advanceTree(ServerLevel level, BlockPos pos, BlockState state, RandomSource random, boolean isInstant) {
        if (!isInstant && state.getValue(STAGE) == 0) {
            level.setBlock(pos, state.setValue(STAGE, 1), 4);
            return;
        }

        if (!level.isEmptyBlock(pos.above())) return;

        level.setBlock(pos, Blocks.AIR.defaultBlockState(), 4);
        if (!generateAncientTree(level, pos, random)) {
            level.setBlock(pos, state, 4);
        } else {
            level.levelEvent(2005, pos, 0);
        }
    }

    private boolean generateAncientTree(ServerLevel level, BlockPos pos, RandomSource random) {
        BlockPos.MutableBlockPos cursor = pos.mutable();
        BlockState leafState = ModBlocks.ANCIENT_LEAVES.get().defaultBlockState();

        level.setBlock(cursor, ModBlocks.ANCIENT_LOG_BOTTOM.get().defaultBlockState(), 3);
        cursor.move(Direction.UP);

        int height = 7 + random.nextInt(4);
        for (int i = 0; i < height; i++) {
            level.setBlock(cursor, ModBlocks.ANCIENT_LOG_MIDDLE.get().defaultBlockState(), 3);
            cursor.move(Direction.UP);
        }

        BlockPos mainTopLog = cursor.immutable();
        level.setBlock(mainTopLog, ModBlocks.ANCIENT_LOG_FULL.get().defaultBlockState(), 3);
        safePlaceLeaf(level, mainTopLog.above(), leafState);
        generateFoliagePattern(level, mainTopLog, leafState);

        Direction branchDir = Direction.Plane.HORIZONTAL.getRandomDirection(random);
        BlockPos branchStart = mainTopLog.relative(branchDir);
        level.setBlock(branchStart, ModBlocks.ANCIENT_LOG_FULL.get().defaultBlockState(), 3);

        cursor.set(branchStart).move(Direction.UP);
        int sideHeight = 3 + random.nextInt(3);
        for (int i = 0; i < sideHeight; i++) {
            level.setBlock(cursor, ModBlocks.ANCIENT_LOG_MIDDLE.get().defaultBlockState(), 3);
            cursor.move(Direction.UP);
        }

        BlockPos sideTopLog = cursor.immutable();
        level.setBlock(sideTopLog, ModBlocks.ANCIENT_LOG_FULL.get().defaultBlockState(), 3);
        safePlaceLeaf(level, sideTopLog.above(), leafState);
        generateFoliagePattern(level, sideTopLog, leafState);

        return true;
    }

    protected void generateFoliagePattern(ServerLevel level, BlockPos center, BlockState leafState) {
        for (Direction dir : Direction.Plane.HORIZONTAL) {
            for (int i = 1; i <= 3; i++) {
                BlockPos p = center.relative(dir, i);
                safePlaceLeaf(level, p, leafState);
                if (i == 3) {
                    safePlaceLeaf(level, p.below(), leafState);
                }
            }
        }

        BlockPos layerAbove = center.above();
        for (Direction dir : Direction.Plane.HORIZONTAL) {
            for (int i = 1; i <= 2; i++) {
                safePlaceLeaf(level, layerAbove.relative(dir, i), leafState);
            }
        }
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
