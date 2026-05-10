package asia.zehao.arecadelight.block.entity;

import asia.zehao.arecadelight.ArecaDelight;
import asia.zehao.arecadelight.init.ModIDs;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(Registries.ENTITY_TYPE, ArecaDelight.MODID);

    public static final DeferredHolder<EntityType<?>, EntityType<CompressedDaguoArrowEntity>> COMPRESSED_DAGUO_ARROW =
            ENTITIES.register(ModIDs.ID_COMPRESSED_DAGUO_ARROW,
                    () -> EntityType.Builder.<CompressedDaguoArrowEntity>of(CompressedDaguoArrowEntity.FACTORY, MobCategory.MISC)
                            .sized(0.5F, 0.5F)
                            .clientTrackingRange(4)
                            .updateInterval(20)
                            .setShouldReceiveVelocityUpdates(true)
                            .build(ModIDs.ID_COMPRESSED_DAGUO_ARROW));
}
