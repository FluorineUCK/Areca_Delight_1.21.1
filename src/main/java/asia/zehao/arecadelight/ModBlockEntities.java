package asia.zehao.arecadelight;

import asia.zehao.arecadelight.block.entity.CompressedBinlangZhaFurnaceBlockEntity;
import asia.zehao.arecadelight.block.entity.DaguoWorkstationBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, ArecaDelight.MODID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<DaguoWorkstationBlockEntity>> DAGUO_WORKSTATION =
            BLOCK_ENTITIES.register("daguo_workstation", () ->
                    BlockEntityType.Builder.of(DaguoWorkstationBlockEntity::new,
                            ModBlocks.DAGUO_WORKSTATION.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CompressedBinlangZhaFurnaceBlockEntity>> COMPRESSED_BINLANG_ZHA_FURNACE =
            BLOCK_ENTITIES.register("compressed_binlang_zha_furnace", () ->
                    BlockEntityType.Builder.of(CompressedBinlangZhaFurnaceBlockEntity::new,
                            ModBlocks.COMPRESSED_BINLANG_ZHA_FURNACE.get()).build(null));
}
