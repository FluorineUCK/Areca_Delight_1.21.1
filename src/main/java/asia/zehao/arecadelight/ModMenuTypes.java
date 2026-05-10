package asia.zehao.arecadelight;

import asia.zehao.arecadelight.block.entity.DaguoWorkstationMenu;
import asia.zehao.arecadelight.screen.CompressedBinlangZhaFurnaceMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(Registries.MENU, ArecaDelight.MODID);

    public static final DeferredHolder<MenuType<?>, MenuType<DaguoWorkstationMenu>> DAGUO_WORKSTATION_MENU =
            MENUS.register("daguo_workstation_menu", () ->
                    new MenuType<>(DaguoWorkstationMenu::new, FeatureFlags.DEFAULT_FLAGS));

    public static final DeferredHolder<MenuType<?>, MenuType<CompressedBinlangZhaFurnaceMenu>> COMPRESSED_BINLANG_ZHA_FURNACE_MENU =
            MENUS.register("compressed_binlang_zha_furnace_menu", () ->
                    new MenuType<>(CompressedBinlangZhaFurnaceMenu::new, FeatureFlags.DEFAULT_FLAGS));
}
