package asia.zehao.arecadelight;

import asia.zehao.arecadelight.recipe.DaguoWorkstationRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModRecipeSerializers {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, ArecaDelight.MODID);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<DaguoWorkstationRecipe>> DAGUO_WORKSTATION_SERIALIZER =
            SERIALIZERS.register("daguo_workstation", () -> DaguoWorkstationRecipe.Serializer.INSTANCE);
}
