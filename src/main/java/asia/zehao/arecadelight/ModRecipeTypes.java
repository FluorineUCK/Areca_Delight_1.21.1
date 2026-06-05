package asia.zehao.arecadelight;

import asia.zehao.arecadelight.recipe.DaguoWorkstationRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModRecipeTypes {
    public static final DeferredRegister<RecipeType<?>> RECIPE_TYPES =
            DeferredRegister.create(Registries.RECIPE_TYPE, ArecaDelight.MODID);

    public static final DeferredHolder<RecipeType<?>, RecipeType<DaguoWorkstationRecipe>> DAGUO_WORKSTATION =
            RECIPE_TYPES.register("daguo_workstation", () ->
                    new RecipeType<>() {
                        @Override
                        public String toString() {
                            return "arecadelight:daguo_workstation";
                        }
                    });
}
