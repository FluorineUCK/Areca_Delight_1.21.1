package asia.zehao.arecadelight.recipe;

import asia.zehao.arecadelight.ArecaDelight;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, ArecaDelight.MODID);

    public static final DeferredRegister<RecipeType<?>> TYPES =
            DeferredRegister.create(Registries.RECIPE_TYPE, ArecaDelight.MODID);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<DaguoWorkstationRecipe>> DAGUO_SERIALIZER =
            SERIALIZERS.register("daguo_workstation", () -> DaguoWorkstationRecipe.Serializer.INSTANCE);

    public static final DeferredHolder<RecipeType<?>, RecipeType<DaguoWorkstationRecipe>> DAGUO_TYPE =
            TYPES.register("daguo_workstation", () -> DaguoWorkstationRecipe.Type.INSTANCE);

    public static void register(IEventBus eventBus) {
        SERIALIZERS.register(eventBus);
        TYPES.register(eventBus);
    }
}
