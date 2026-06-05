package asia.zehao.arecadelight.loot;

import asia.zehao.arecadelight.ArecaDelight;
import asia.zehao.arecadelight.datagen.AncientDaguoDropModifier;
import asia.zehao.arecadelight.datagen.NetherDaguoDropModifier;
import com.mojang.serialization.MapCodec;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class ModLootModifiers {
    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> LOOT_MODIFIER_SERIALIZERS =
            DeferredRegister.create(NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, ArecaDelight.MODID);

    public static final DeferredHolder<MapCodec<? extends IGlobalLootModifier>, MapCodec<AddItemModifier>> ADD_ITEM =
            LOOT_MODIFIER_SERIALIZERS.register("add_item", () -> AddItemModifier.CODEC.get());

    public static final DeferredHolder<MapCodec<? extends IGlobalLootModifier>, MapCodec<AncientDaguoDropModifier>> ANCIENT_DAGUO_DROP =
            LOOT_MODIFIER_SERIALIZERS.register("ancient_daguo_drop", () -> AncientDaguoDropModifier.CODEC.get());

    public static final DeferredHolder<MapCodec<? extends IGlobalLootModifier>, MapCodec<NetherDaguoDropModifier>> NETHER_DAGUO_DROP =
            LOOT_MODIFIER_SERIALIZERS.register("nether_daguo_drop", () -> NetherDaguoDropModifier.CODEC.get());

    public static void register(IEventBus eventBus) {
        LOOT_MODIFIER_SERIALIZERS.register(eventBus);
    }
}
