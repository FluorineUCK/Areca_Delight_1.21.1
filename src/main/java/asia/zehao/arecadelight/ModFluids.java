package asia.zehao.arecadelight;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Consumer;

import static net.minecraft.client.resources.model.ModelBakery.WATER_FLOW;

public class ModFluids {
    public static final DeferredRegister<FluidType> FLUID_TYPES = DeferredRegister.create(NeoForgeRegistries.Keys.FLUID_TYPES, ArecaDelight.MODID);
    public static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(Registries.FLUID, ArecaDelight.MODID);

    public static final DeferredHolder<FluidType, FluidType> BINLANG_OIL_TYPE = FLUID_TYPES.register("binlang_oil",
            () -> new FluidType(FluidType.Properties.create()
                    .descriptionId("fluid.arecadelight.binlang_oil")
                    .rarity(Rarity.COMMON)
                    .density(900)
                    .viscosity(1500)) {

                @Override
                public void initializeClient(Consumer<IClientFluidTypeExtensions> consumer) {
                    consumer.accept(new IClientFluidTypeExtensions() {
                        @Override
                        public ResourceLocation getStillTexture() {
                            return ResourceLocation.withDefaultNamespace("block/water_still");
                        }

                        @Override
                        public ResourceLocation getFlowingTexture() {
                            return ResourceLocation.withDefaultNamespace("block/water_flow");
                        }

                        @Override
                        public int getTintColor() {
                            return 0xFF6F4E37;
                        }
                    });
                }
            });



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

    public static final DeferredHolder<FluidType, FluidType> NETHER_BLAZING_FLUID_TYPE = FLUID_TYPES.register("nether_blazing_fluid",
            () -> new FluidType(FluidType.Properties.create()
                    .descriptionId("fluid.arecadelight.nether_blazing_fluid")
                    .rarity(Rarity.RARE)
                    .density(1200)
                    .viscosity(2000)) {
                @Override
                public void initializeClient(Consumer<IClientFluidTypeExtensions> consumer) {
                    consumer.accept(new IClientFluidTypeExtensions() {
                        @Override
                        public ResourceLocation getStillTexture() {
                            return ResourceLocation.withDefaultNamespace("block/water_still");
                        }
                        @Override
                        public ResourceLocation getFlowingTexture() {
                            return ResourceLocation.withDefaultNamespace("block/water_flow");
                        }
                        @Override
                        public int getTintColor() {
                            return 0xFFFF0000;
                        }
                    });
                }
            });

    public static final DeferredHolder<Fluid, BaseFlowingFluid.Source> SOURCE_NETHER_BLAZING = FLUIDS.register("nether_blazing_fluid",
            () -> new BaseFlowingFluid.Source(makeNetherProperties()));

    public static final DeferredHolder<Fluid, BaseFlowingFluid.Flowing> FLOWING_NETHER_BLAZING = FLUIDS.register("nether_blazing_fluid_flowing",
            () -> new BaseFlowingFluid.Flowing(makeNetherProperties()));

    private static BaseFlowingFluid.Properties makeNetherProperties() {
        return new BaseFlowingFluid.Properties(NETHER_BLAZING_FLUID_TYPE, SOURCE_NETHER_BLAZING, FLOWING_NETHER_BLAZING)
                .bucket(ModItems.NETHER_BLAZING_BUCKET)
                .slopeFindDistance(3)
                .levelDecreasePerBlock(2);
    }
}
