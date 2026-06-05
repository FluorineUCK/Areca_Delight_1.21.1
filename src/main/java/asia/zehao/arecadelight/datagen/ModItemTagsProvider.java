package asia.zehao.arecadelight.datagen;

import asia.zehao.arecadelight.ArecaDelight;
import asia.zehao.arecadelight.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {
    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags, ExistingFileHelper fileHelper) {
        super(output, lookupProvider, blockTags, ArecaDelight.MODID, fileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        var forgeAxes = ItemTags.create(ResourceLocation.fromNamespaceAndPath("forge", "tools/axes"));
        var forgePickaxes = ItemTags.create(ResourceLocation.fromNamespaceAndPath("forge", "tools/pickaxes"));

        this.tag(ItemTags.AXES)
                .add(ModItems.ANCIENT_ESSENCE_AXE.get())
                .add(ModItems.COMPRESSED_BINLANG_AXE.get())
                .add(ModItems.DAGUO_ALLOY_AXE.get());

        this.tag(ItemTags.PICKAXES)
                .add(ModItems.ANCIENT_ESSENCE_PICKAXE.get())
                .add(ModItems.COMPRESSED_BINLANG_PICKAXE.get())
                .add(ModItems.DAGUO_ALLOY_PICKAXE.get());
        this.tag(forgeAxes).addTag(ItemTags.AXES);
        this.tag(forgePickaxes).addTag(ItemTags.PICKAXES);
    }
}
