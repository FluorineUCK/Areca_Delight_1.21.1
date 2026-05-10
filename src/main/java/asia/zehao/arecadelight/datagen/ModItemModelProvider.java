package asia.zehao.arecadelight.datagen;

import asia.zehao.arecadelight.ArecaDelight;
import asia.zehao.arecadelight.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper fileHelper) {
        super(output, ArecaDelight.MODID, fileHelper);
    }

    @Override
    protected void registerModels() {

        basicItem(ModItems.QING_BINLANG.get());
        basicItem(ModItems.BINLANG.get());
        basicItem(ModItems.DAGUO.get());
        basicItem(ModItems.BINLANG_LEAVES_ITEM.get());
        // BINLANG_OIL_BUCKET 暂未启用，等待 NeoForge 1.21.1 流体 API 稳定
        basicItem(ModItems.PACKAGING_PAPER.get());
        basicItem(ModItems.BINLANG_LOG.get());
        basicItem(ModItems.CHOUJIANG_QUAN.get());

        basicItem(ModItems.SANZHUANG_JINDAO.get());
        basicItem(ModItems.SANZHUANG_HECHENG_TIANXIA.get());
        basicItem(ModItems.SANZHUANG_GOUJU_BINLANG.get());
        basicItem(ModItems.SANZHUANG_JINGPIN_DAGUO.get());
        basicItem(ModItems.JINDAO.get());
        basicItem(ModItems.HECHENG_TIANXIA.get());
        basicItem(ModItems.GOUJU_BINLANG.get());
        basicItem(ModItems.JINGPIN_DAGUO.get());

        withExistingParent("binlang_shumiao", modLoc("block/binlang_shumiao"));
        withExistingParent("binlang_stage2", modLoc("block/binlang_stage2"));
        withExistingParent("binlang_stage3_bottom", modLoc("block/binlang_stage3_bottom"));
        withExistingParent("binlang_stage3_top", modLoc("block/binlang_stage3_top"));
        withExistingParent("binlang_stage4_bottom", modLoc("block/binlang_stage4_bottom"));
        withExistingParent("binlang_stage4_middle", modLoc("block/binlang_stage4_middle"));
        withExistingParent("binlang_stage4_top", modLoc("block/binlang_stage4_top"));
        withExistingParent("binlang_leaves", modLoc("block/binlang_leaves"));
        withExistingParent("daguo_workstation", modLoc("block/daguo_workstation"));
    }
}
