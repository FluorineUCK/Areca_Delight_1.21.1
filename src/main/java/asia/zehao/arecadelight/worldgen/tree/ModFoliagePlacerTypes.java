package asia.zehao.arecadelight.worldgen.tree;

import asia.zehao.arecadelight.ArecaDelight;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModFoliagePlacerTypes {
    public static final DeferredRegister<FoliagePlacerType<?>> FOLIAGE_PLACERS =
            DeferredRegister.create(Registries.FOLIAGE_PLACER_TYPE, ArecaDelight.MODID);

    public static final DeferredHolder<FoliagePlacerType<?>, FoliagePlacerType<BinlangFoliagePlacer>> BINLANG_FOLIAGE_PLACER =
            FOLIAGE_PLACERS.register("binlang_foliage_placer", () -> new FoliagePlacerType<>(BinlangFoliagePlacer.CODEC));

    public static void register(IEventBus eventBus) {
        FOLIAGE_PLACERS.register(eventBus);
    }
}
