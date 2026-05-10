package asia.zehao.arecadelight;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class ModFluids {
    public static final DeferredRegister<FluidType> FLUID_TYPES = DeferredRegister.create(NeoForgeRegistries.Keys.FLUID_TYPES, ArecaDelight.MODID);
    public static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(Registries.FLUID, ArecaDelight.MODID);

    public static final DeferredHolder<FluidType, FluidType> BINLANG_OIL_TYPE = FLUID_TYPES.register("binlang_oil",
            () -> new FluidType(FluidType.Properties.create()
                    .descriptionId("fluid.arecadelight.binlang_oil")
                    .rarity(Rarity.COMMON)
                    .density(900)
                    .viscosity(1500)));

    public static final DeferredHolder<Fluid, BaseFlowingFluid.Source> SOURCE_BINLANG_OIL = FLUIDS.register("binlang_oil",
            () -> new BaseFlowingFluid.Source(makeProperties()));

    public static final DeferredHolder<Fluid, BaseFlowingFluid.Flowing> FLOWING_BINLANG_OIL = FLUIDS.register("binlang_oil_flowing",
            () -> new BaseFlowingFluid.Flowing(makeProperties()));

    private static BaseFlowingFluid.Properties makeProperties() {
        return new BaseFlowingFluid.Properties(BINLANG_OIL_TYPE, SOURCE_BINLANG_OIL, FLOWING_BINLANG_OIL)
                .bucket(ModItems.BINLANG_OIL_BUCKET)
                .slopeFindDistance(3)
                .levelDecreasePerBlock(2);
    }
}
