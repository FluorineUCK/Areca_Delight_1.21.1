package asia.zehao.arecadelight.datagen;

import asia.zehao.arecadelight.ArecaDelight;
import asia.zehao.arecadelight.ModBlocks;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.BlockModelBuilder;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper fileHelper) {
        super(output, ArecaDelight.MODID, fileHelper);
    }

    @Override
    protected void registerStatesAndModels() {

        simpleBlockWithItem(ModBlocks.BINLANG_SAPLING.get(),
                models().cross(blockTexture(ModBlocks.BINLANG_SAPLING.get()).getPath(), blockTexture(ModBlocks.BINLANG_SAPLING.get())));

        String bottomName = "binlang_stage4_bottom";
        models().withExistingParent(bottomName, "block/block")
                .texture("particle", modLoc("block/binlang_log_bottom"))
                .texture("side", modLoc("block/binlang_log_bottom"))
                .element().from(1.5f, 0.0f, 1.5f).to(14.5f, 16.0f, 14.5f)
                .allFaces((dir, builder) -> builder.texture("#side").uvs(1.5f, 0f, 14.5f, 16f).end()).end();
        simpleBlockWithItem(ModBlocks.BINLANG_STAGE4_BOTTOM.get(), models().getExistingFile(modLoc("block/" + bottomName)));

        String middleName = "binlang_stage4_middle";
        models().withExistingParent(middleName, "block/block")
                .texture("particle", modLoc("block/binlang_log_middle"))
                .texture("side", modLoc("block/binlang_log_middle"))
                .element().from(3.5f, 0.0f, 3.5f).to(12.5f, 16.0f, 12.5f)
                .allFaces((dir, builder) -> builder.texture("#side").uvs(3.0f, 0f, 13.0f, 16f).end()).end();
        simpleBlockWithItem(ModBlocks.BINLANG_STAGE4_MIDDLE.get(), models().getExistingFile(modLoc("block/" + middleName)));

        simpleBlockWithItem(ModBlocks.BINLANG_STAGE4_TOP.get(), models().cubeAll("binlang_stage4_top", modLoc("block/binlang_top_immature")));

        getVariantBuilder(ModBlocks.BINLANG_LEAVES.get())
                .partialState().with(asia.zehao.arecadelight.block.BinlangLeavesBlock.HAS_LEAF, true)
                .modelForState().modelFile(models().cubeAll("binlang_leaves_full", modLoc("block/binlang_leaves"))).addModel()
                .partialState().with(asia.zehao.arecadelight.block.BinlangLeavesBlock.HAS_LEAF, false)
                .modelForState().modelFile(models().getBuilder("binlang_leaves_empty")
                        .texture("particle", modLoc("block/binlang_leaves_empty"))
                        .texture("texture", modLoc("block/binlang_leaves_empty"))
                        .element().from(6, 0, 6).to(10, 4, 10)
                        .allFaces((dir, builder) -> builder.texture("#texture").end()).end()).addModel();

        simpleBlockWithItem(ModBlocks.DAGUO_WORKSTATION.get(),
                models().cubeBottomTop("daguo_workstation",
                        modLoc("block/daguo_workstation_side"),
                        modLoc("block/daguo_workstation_top"),
                        modLoc("block/daguo_workstation_top")));

        simpleBlockWithItem(ModBlocks.ANCIENT_DAGUO_SAPLING.get(),
                models().cross("ancient_daguo_sapling", modLoc("block/ancient_daguo_sapling")));

        String ancientBottomName = "ancient_log_bottom";
        BlockModelBuilder bottomModel = models().withExistingParent(ancientBottomName, "block/block")
                .texture("particle", modLoc("block/ancient_log_bottom"))
                .texture("all", modLoc("block/ancient_log_bottom"))
                .element().from(1.5f, 0.0f, 1.5f).to(14.5f, 16.0f, 14.5f)
                .allFaces((dir, builder) -> {
                    builder.texture("#all");
                    if (dir.getAxis().isHorizontal()) {
                        builder.uvs(1.5f, 0f, 14.5f, 16f);
                    } else {
                        builder.uvs(1.5f, 1.5f, 14.5f, 14.5f);
                    }
                }).end();
        getVariantBuilder(ModBlocks.ANCIENT_LOG_BOTTOM.get()).partialState().setModels(new ConfiguredModel(bottomModel));
        itemModels().withExistingParent("ancient_log_bottom", modLoc("block/ancient_log_bottom"));

        String ancientMiddleName = "ancient_log_middle";
        BlockModelBuilder middleModel = models().withExistingParent(ancientMiddleName, "block/block")
                .texture("particle", modLoc("block/ancient_log_middle"))
                .texture("all", modLoc("block/ancient_log_middle"))
                .element().from(3.0f, 0.0f, 3.0f).to(13.0f, 16.0f, 13.0f)
                .allFaces((dir, builder) -> {
                    builder.texture("#all");
                    if (dir.getAxis().isHorizontal()) {
                        builder.uvs(3.0f, 0f, 13.0f, 16f);
                    } else {
                        builder.uvs(3.0f, 3.0f, 13.0f, 13.0f);
                    }
                }).end();
        getVariantBuilder(ModBlocks.ANCIENT_LOG_MIDDLE.get()).partialState().setModels(new ConfiguredModel(middleModel));
        itemModels().withExistingParent("ancient_log_middle", modLoc("block/ancient_log_middle"));

        simpleBlockWithItem(ModBlocks.ANCIENT_LOG_FULL.get(),
                models().cubeAll("ancient_log_full", modLoc("block/ancient_log_full")));

        simpleBlockWithItem(ModBlocks.ANCIENT_LEAVES.get(),
                models().cubeAll("ancient_leaves", modLoc("block/ancient_leaves")));
    }
}
