package asia.zehao.arecadelight.event;

import asia.zehao.arecadelight.ArecaDelight;
import asia.zehao.arecadelight.ModItems;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.LootTableLoadEvent;

@EventBusSubscriber(modid = ArecaDelight.MODID)
public class ModLootEvents {

    private static final ResourceLocation SCULK_BLOCK = ResourceLocation.fromNamespaceAndPath("minecraft", "blocks/sculk");
    private static final ResourceLocation SCULK_VEIN = ResourceLocation.fromNamespaceAndPath("minecraft", "blocks/sculk_vein");
    private static final ResourceLocation SCULK_SENSOR = ResourceLocation.fromNamespaceAndPath("minecraft", "blocks/sculk_sensor");

    @SubscribeEvent
    public static void onLootTableLoad(LootTableLoadEvent event) {
        ResourceLocation name = event.getName();
        if (name.equals(SCULK_BLOCK)) {
            event.getTable().addPool(createAncientDropPool(0.10f));
        }
        else if (name.equals(SCULK_VEIN)) {
            event.getTable().addPool(createAncientDropPool(0.05f));
        }
        else if (name.equals(SCULK_SENSOR)) {
            event.getTable().addPool(createAncientDropPool(0.25f));
        }
    }
    private static LootPool createAncientDropPool(float chance) {
        return LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1.0f))
                .when(LootItemRandomChanceCondition.randomChance(chance))
                .add(LootItem.lootTableItem(ModItems.ANCIENT_DAGUO.get()))
                .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0f)))
                .build();
    }
}
