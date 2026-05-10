package asia.zehao.arecadelight.datagen;

import asia.zehao.arecadelight.ArecaDelight;
import asia.zehao.arecadelight.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {
    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper fileHelper) {
        super(output, lookupProvider, ArecaDelight.MODID, fileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.LOGS).add(
                ModBlocks.BINLANG_STAGE4_BOTTOM.get(),
                ModBlocks.BINLANG_STAGE4_MIDDLE.get(),
                ModBlocks.BINLANG_STAGE4_TOP.get(),
                ModBlocks.ANCIENT_LOG_BOTTOM.get(),
                ModBlocks.ANCIENT_LOG_MIDDLE.get(),
                ModBlocks.ANCIENT_LOG_FULL.get()
        );

        tag(BlockTags.LEAVES).add(
                ModBlocks.BINLANG_LEAVES.get(),
                ModBlocks.ANCIENT_LEAVES.get()
        );

        tag(BlockTags.MINEABLE_WITH_AXE).add(
                ModBlocks.BINLANG_STAGE4_BOTTOM.get(),
                ModBlocks.BINLANG_STAGE4_MIDDLE.get(),
                ModBlocks.BINLANG_STAGE4_TOP.get(),
                ModBlocks.ANCIENT_LOG_BOTTOM.get(),
                ModBlocks.ANCIENT_LOG_MIDDLE.get(),
                ModBlocks.ANCIENT_LOG_FULL.get()
        );

        tag(BlockTags.MINEABLE_WITH_AXE).add(
                ModBlocks.BINLANG_ZHA_COMPRESSED_BLOCK.get()
        );

        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(
                ModBlocks.DAGUO_ALLOY_BLOCK.get(),
                ModBlocks.ANCIENT_ESSENCE_BLOCK.get()
        );

        tag(BlockTags.NEEDS_DIAMOND_TOOL).add(
                ModBlocks.DAGUO_ALLOY_BLOCK.get()
        );

        tag(Tags.Blocks.NEEDS_NETHERITE_TOOL).add(
                ModBlocks.ANCIENT_ESSENCE_BLOCK.get()
        );

    }
}
