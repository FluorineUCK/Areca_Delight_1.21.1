package asia.zehao.arecadelight;

import asia.zehao.arecadelight.block.*;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import com.mojang.serialization.MapCodec;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(ArecaDelight.MODID);

    public static final DeferredBlock<Block> BINLANG_SAPLING = registerBlock("binlang_shumiao",
            () -> new BinlangSaplingBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING).noOcclusion()));
    public static final DeferredBlock<Block> BINLANG_STAGE4_BOTTOM = BLOCKS.register("binlang_stage4_bottom",
            () -> new BinlangBottomBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(2.0f).noOcclusion()));
    public static final DeferredBlock<Block> BINLANG_STAGE4_MIDDLE = registerBlock("binlang_stage4_middle",
            () -> new BinlangMiddleBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(2.0F).noOcclusion()));
    public static final DeferredBlock<Block> BINLANG_STAGE4_TOP = registerBlock("binlang_stage4_top",
            () -> new BinlangTopBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(0.2F).sound(SoundType.GRASS).noOcclusion()));
    public static final DeferredBlock<Block> BINLANG_LEAVES = registerBlock("binlang_leaves",
            () -> new BinlangLeavesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(0.2F).sound(SoundType.GRASS).noOcclusion()));
    public static final DeferredBlock<Block> DAGUO_ALLOY_BLOCK = registerBlock("daguo_alloy_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(MapColor.COLOR_PURPLE).requiresCorrectToolForDrops().strength(5.0f, 6.0f).sound(SoundType.METAL)));
    public static final DeferredBlock<Block> BINLANG_ZHA_COMPRESSED_BLOCK = registerBlock("binlang_zha_compressed_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT).strength(2.0f).sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> DAGUO_WORKSTATION = registerBlock("daguo_workstation",
            () -> new DaguoWorkstationBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRAFTING_TABLE)));
    public static final DeferredBlock<Block> COMPRESSED_BINLANG_ZHA_FURNACE = BLOCKS.register("compressed_binlang_zha_furnace",
            () -> new CompressedBinlangZhaFurnaceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.FURNACE).strength(3.5f)));
    public static final DeferredBlock<Block> ANCIENT_DAGUO_SAPLING = BLOCKS.register("ancient_daguo_sapling",
            () -> new AncientBinlangSaplingBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING).noOcclusion()));
    public static final DeferredBlock<Block> ANCIENT_LOG_BOTTOM = BLOCKS.register("ancient_log_bottom",
            () -> new BinlangBottomBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(2.0f).sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> ANCIENT_LOG_MIDDLE = BLOCKS.register("ancient_log_middle",
            () -> new BinlangMiddleBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(2.0f).sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> ANCIENT_LOG_FULL = BLOCKS.register("ancient_log_full",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(2.0f).sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> COMPRESSED_ANCIENT_ZHA_BLOCK = BLOCKS.register("compressed_ancient_zha_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(2.0f, 3.0f)));
    public static final DeferredBlock<Block> ANCIENT_LEAVES = BLOCKS.register("ancient_leaves",
            () -> new BinlangLeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).noOcclusion()));
    public static final DeferredBlock<Block> NETHER_BINLANG_SAPLING = registerBlock("nether_binlang_sapling",
            () -> new NetherBinlangSaplingBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING).noOcclusion().sound(SoundType.GRASS)));
    public static final DeferredBlock<Block> NETHER_BINLANG_LEAVES = registerBlock("nether_binlang_leaves",
            () -> new BinlangLeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).strength(0.2F).sound(SoundType.GRASS).noOcclusion()));
    public static final DeferredBlock<Block> NETHER_BINLANG_STEM_BOTTOM = registerBlock("nether_binlang_stem_bottom",
            () -> new NetherBinlangStemBottomBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WARPED_NYLIUM).strength(2.0F).sound(SoundType.NETHER_WOOD).noOcclusion()));
    public static final DeferredBlock<Block> NETHER_BINLANG_STEM_MIDDLE = registerBlock("nether_binlang_stem_middle",
            () -> new NetherBinlangStemMiddleBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WARPED_NYLIUM).strength(2.0F).sound(SoundType.NETHER_WOOD).noOcclusion()));
    public static final DeferredBlock<Block> COMPRESSED_NETHER_BINLANG_ZHA_BLOCK = registerBlock("compressed_nether_binlang_zha_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(MapColor.NETHER).sound(SoundType.WOOD).strength(3.0f)));
    public static final DeferredBlock<Block> NETHER_ESSENCE_BLOCK = registerBlock("nether_essence_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).strength(5.0f, 6.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> ANCIENT_ESSENCE_BLOCK = BLOCKS.register("ancient_essence_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.NETHERITE_BLOCK)
                    .strength(50.0f, 1200.0f)
                    .requiresCorrectToolForDrops()
                    .mapColor(MapColor.COLOR_BLUE)
                    .sound(SoundType.NETHERITE_BLOCK)));
    public static final DeferredBlock<Block> BINLANG_PIE_BLOCK = BLOCKS.register("binlang_pie_block",
            () -> new BinlangPieBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CAKE)
                    .mapColor(MapColor.WOOD)
                    .strength(2.0F)
                    .noOcclusion()));
    public static final DeferredBlock<Block> BINLANG_PLATTER_BLOCK = BLOCKS.register("binlang_platter_block",
            () -> new BinlangPlatterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CAKE).noOcclusion()));
    public static final DeferredBlock<Block> SUSHILANG_PLATE_BLOCK = BLOCKS.register("sushilang_plate_block",
            () -> new SushiLangPlateBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CAKE)
                    .strength(0.5f)
                    .noOcclusion()));

    //农夫乐事联动模型
    public static final DeferredBlock<Block> BINLANG_FRIED_EGG_BLOCK = BLOCKS.register("binlang_fried_egg_block",
            () -> new BinlangFriedEggBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CAKE)
                    .strength(0.0f)
                    .instabreak()
                    .noOcclusion()));

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        return BLOCKS.register(name, block);
    }
}
