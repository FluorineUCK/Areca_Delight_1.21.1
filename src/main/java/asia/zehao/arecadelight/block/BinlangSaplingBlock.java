package asia.zehao.arecadelight.block;

import asia.zehao.arecadelight.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealableBlock;
import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class BinlangSaplingBlock extends Block implements BonemealableBlock {
    public static final IntegerProperty STAGE = BlockStateProperties.STAGE;
    protected static final VoxelShape SHAPE = Block.box(2.0D, 0.0D, 2.0D, 14.0D, 12.0D, 14.0D);

    @Override
    public MapCodec<? extends Block> codec() {
        return simpleCodec(BinlangSaplingBlock::new);
    }

    public BinlangSaplingBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(STAGE, 0));
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockPos belowPos = pos.below();
        BlockState belowState = level.getBlockState(belowPos);
        return belowState.is(BlockTags.DIRT) || belowState.is(Blocks.FARMLAND);
    }

    @Override
    public BlockState updateShape(BlockState state, Direction facing, BlockState facingState, LevelAccessor level, BlockPos currentPos, BlockPos facingPos) {
        if (!state.canSurvive(level, currentPos)) {
            return Blocks.AIR.defaultBlockState();
        }
        return super.updateShape(state, facing, facingState, level, currentPos, facingPos);
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        if (random.nextInt(5) == 0) {
            this.advanceTree(level, pos, state, random, false);
        }
    }

    public void advanceTree(ServerLevel level, BlockPos pos, BlockState state, RandomSource random, boolean isInstant) {
        if (!isInstant && state.getValue(STAGE) == 0) {
            level.setBlock(pos, state.setValue(STAGE, 1), 4);
            return;
        }

        if (!level.getBlockState(pos.above()).isAir()) {
            return;
        }

        level.setBlock(pos, Blocks.AIR.defaultBlockState(), 4);
        if (!generateBinlangTree(level, pos, random)) {
            level.setBlock(pos, state, 4);
        } else {
            level.levelEvent(2005, pos, 0);
        }
    }

    private boolean generateBinlangTree(ServerLevel level, BlockPos pos, RandomSource random) {
        BlockPos.MutableBlockPos cursor = pos.mutable();
        BlockState leafState = ModBlocks.BINLANG_LEAVES.get().defaultBlockState();

        level.setBlock(cursor, ModBlocks.BINLANG_STAGE4_BOTTOM.get().defaultBlockState(), 3);
        cursor.move(Direction.UP);

        int height = 5 + random.nextInt(3);
        for (int i = 0; i < height; i++) {
            level.setBlock(cursor, ModBlocks.BINLANG_STAGE4_MIDDLE.get().defaultBlockState(), 3);
            cursor.move(Direction.UP);
        }

        BlockPos topLogPos = cursor.immutable();
        level.setBlock(topLogPos, ModBlocks.BINLANG_STAGE4_TOP.get().defaultBlockState(), 3);

        generateFoliagePattern(level, topLogPos, leafState);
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

        BlockPos aboveCenter = center.above();
        safePlaceLeaf(level, aboveCenter, leafState);
        for (Direction dir : Direction.Plane.HORIZONTAL) {
            for (int i = 1; i <= 2; i++) {
                BlockPos p = aboveCenter.relative(dir, i);
                safePlaceLeaf(level, p, leafState);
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

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (random.nextInt(7) == 0) {
            this.advanceTree(level, pos, state, random, false);
        }
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(STAGE);
    }
}
