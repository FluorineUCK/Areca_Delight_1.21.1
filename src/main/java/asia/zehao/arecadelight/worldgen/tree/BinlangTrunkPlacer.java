package asia.zehao.arecadelight.worldgen.tree;

import asia.zehao.arecadelight.ModBlocks;
import asia.zehao.arecadelight.block.BinlangTopBlock;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;

import java.util.Collections;
import java.util.List;
import java.util.function.BiConsumer;

public class BinlangTrunkPlacer extends TrunkPlacer {
    public static final MapCodec<BinlangTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec(instance ->
            trunkPlacerParts(instance).apply(instance, BinlangTrunkPlacer::new));

    public BinlangTrunkPlacer(int baseHeight, int heightRandA, int heightRandB) {
        super(baseHeight, heightRandA, heightRandB);
    }

    @Override
    protected TrunkPlacerType<?> type() {
        return ModTrunkPlacerTypes.BINLANG_TRUNK_PLACER.get();
    }

    @Override
    public List<FoliagePlacer.FoliageAttachment> placeTrunk(LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> setter, RandomSource random, int height, BlockPos pos, TreeConfiguration config) {
        setDirtAt(level, setter, random, pos.below(), config);

        setter.accept(pos, ModBlocks.BINLANG_STAGE4_BOTTOM.get().defaultBlockState());

        for (int i = 1; i < height - 1; i++) {
            setter.accept(pos.above(i), ModBlocks.BINLANG_STAGE4_MIDDLE.get().defaultBlockState());
        }

        BlockPos topPos = pos.above(height - 1);
        setter.accept(topPos, ModBlocks.BINLANG_STAGE4_TOP.get().defaultBlockState().setValue(BinlangTopBlock.MATURE, false));

        return Collections.singletonList(new FoliagePlacer.FoliageAttachment(topPos, 0, false));
    }
}
