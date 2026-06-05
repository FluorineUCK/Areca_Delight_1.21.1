package asia.zehao.arecadelight.recipe;

import asia.zehao.arecadelight.ArecaDelight;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class DaguoWorkstationRecipe implements Recipe<DaguoWorkstationRecipe.DaguoInput> {
    private final ItemStack output;
    private final NonNullList<Ingredient> recipeItems;
    public final int cookingTime;

    public DaguoWorkstationRecipe(ItemStack output, NonNullList<Ingredient> recipeItems, int cookingTime) {
        this.output = output;
        this.recipeItems = recipeItems;
        this.cookingTime = cookingTime;
    }

    public int getCookingTime() { return this.cookingTime; }

    public Ingredient getInput1() { return recipeItems.get(0); }
    public Ingredient getInput2() { return recipeItems.get(1); }
    public Ingredient getInput3() { return recipeItems.get(2); }

    @Override
    public boolean matches(DaguoInput input, Level level) {
        if (level.isClientSide()) return false;
        return recipeItems.get(0).test(input.getItem(0)) &&
                recipeItems.get(1).test(input.getItem(1)) &&
                recipeItems.get(2).test(input.getItem(2));
    }

    @Override
    public ItemStack assemble(DaguoInput input, HolderLookup.Provider registries) {
        return output.copy();
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return true;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries) {
        return output.copy();
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return Serializer.INSTANCE;
    }

    @Override
    public RecipeType<?> getType() {
        return Type.INSTANCE;
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        return recipeItems;
    }

    public record DaguoInput(ItemStack input1, ItemStack input2, ItemStack input3) implements RecipeInput {
        @Override
        public ItemStack getItem(int index) {
            return switch (index) {
                case 0 -> input1;
                case 1 -> input2;
                case 2 -> input3;
                default -> ItemStack.EMPTY;
            };
        }

        @Override
        public int size() {
            return 3;
        }

        @Override
        public boolean isEmpty() {
            return input1.isEmpty() && input2.isEmpty() && input3.isEmpty();
        }
    }

    public static class Type implements RecipeType<DaguoWorkstationRecipe> {
        public static final Type INSTANCE = new Type();
        public static final String ID = "daguo_workstation";
    }

    public static class Serializer implements RecipeSerializer<DaguoWorkstationRecipe> {
        public static final Serializer INSTANCE = new Serializer();

        private static final MapCodec<DaguoWorkstationRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
                ItemStack.CODEC.fieldOf("output").forGetter(r -> r.output),
                Ingredient.CODEC_NONEMPTY.listOf().fieldOf("ingredients").forGetter(r -> r.recipeItems.stream().toList()),
                Codec.INT.optionalFieldOf("cookingTime", 200).forGetter(r -> r.cookingTime)
        ).apply(inst, (output, ingredients, cookingTime) -> {
            NonNullList<Ingredient> list = NonNullList.withSize(ingredients.size(), Ingredient.EMPTY);
            for (int i = 0; i < ingredients.size(); i++) list.set(i, ingredients.get(i));
            return new DaguoWorkstationRecipe(output, list, cookingTime);
        }));

        @Override
        public MapCodec<DaguoWorkstationRecipe> codec() {
            return CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, DaguoWorkstationRecipe> streamCodec() {
            return StreamCodec.of(
                    (buf, recipe) -> {
                        buf.writeInt(recipe.getIngredients().size());
                        for (Ingredient ing : recipe.getIngredients()) {
                            Ingredient.CONTENTS_STREAM_CODEC.encode(buf, ing);
                        }
                        ItemStack.STREAM_CODEC.encode(buf, recipe.getResultItem(null));
                        buf.writeVarInt(recipe.cookingTime);
                    },
                    buf -> {
                        int size = buf.readInt();
                        NonNullList<Ingredient> inputs = NonNullList.withSize(size, Ingredient.EMPTY);
                        for (int i = 0; i < size; i++) {
                            inputs.set(i, Ingredient.CONTENTS_STREAM_CODEC.decode(buf));
                        }
                        ItemStack output = ItemStack.STREAM_CODEC.decode(buf);
                        int cookingTime = buf.readVarInt();
                        return new DaguoWorkstationRecipe(output, inputs, cookingTime);
                    }
            );
        }
    }
}
