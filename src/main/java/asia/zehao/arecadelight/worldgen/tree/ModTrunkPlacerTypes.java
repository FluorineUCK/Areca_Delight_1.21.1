package asia.zehao.arecadelight.worldgen.tree;

import asia.zehao.arecadelight.ArecaDelight;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModTrunkPlacerTypes {
    public static final DeferredRegister<TrunkPlacerType<?>> TRUNK_PLACERS =
            DeferredRegister.create(Registries.TRUNK_PLACER_TYPE, ArecaDelight.MODID);

    public static final DeferredHolder<TrunkPlacerType<?>, TrunkPlacerType<BinlangTrunkPlacer>> BINLANG_TRUNK_PLACER =
            TRUNK_PLACERS.register("binlang_trunk_placer", () -> new TrunkPlacerType<>(BinlangTrunkPlacer.CODEC));

    public static void register(IEventBus eventBus) {
        TRUNK_PLACERS.register(eventBus);
    }
}
