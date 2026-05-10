package asia.zehao.arecadelight.villager;

import asia.zehao.arecadelight.ArecaDelight;
import asia.zehao.arecadelight.ModBlocks;
import com.google.common.collect.ImmutableSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Set;

public class ModVillagers {
    public static final DeferredRegister<PoiType> POI_TYPES =
            DeferredRegister.create(Registries.POINT_OF_INTEREST_TYPE, ArecaDelight.MODID);
    public static final DeferredRegister<VillagerProfession> VILLAGER_PROFESSIONS =
            DeferredRegister.create(Registries.VILLAGER_PROFESSION, ArecaDelight.MODID);

    public static final DeferredHolder<PoiType, PoiType> DAGUO_ARTISAN_POI = POI_TYPES.register("daguo_artisan_poi",
            () -> {
                Set<BlockState> states = ImmutableSet.copyOf(ModBlocks.DAGUO_WORKSTATION.get().getStateDefinition().getPossibleStates());
                return new PoiType(states, 1, 1);
            });

    public static final DeferredHolder<VillagerProfession, VillagerProfession> DAGUO_ARTISAN = VILLAGER_PROFESSIONS.register("daguo_artisan",
            () -> new VillagerProfession(
                    "daguo_artisan",
                    holder -> holder.value() == DAGUO_ARTISAN_POI.value(),
                    holder -> holder.value() == DAGUO_ARTISAN_POI.value(),
                    ImmutableSet.of(),
                    ImmutableSet.of(),
                    SoundEvents.VILLAGER_WORK_TOOLSMITH
            ));

    public static void register(IEventBus eventBus) {
        POI_TYPES.register(eventBus);
        VILLAGER_PROFESSIONS.register(eventBus);
    }
}
