package asia.zehao.arecadelight;

import asia.zehao.arecadelight.block.entity.DaguoWorkstationScreen;
import asia.zehao.arecadelight.event.ModItemProperties;
import asia.zehao.arecadelight.screen.CompressedBinlangZhaFurnaceScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = ArecaDelight.MODID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = ArecaDelight.MODID, value = Dist.CLIENT)
public class ArecaDelightClient {
    public ArecaDelightClient(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            ModItemProperties.addCustomItemProperties();
        });
    }

    @SubscribeEvent
    static void onRegisterScreens(RegisterMenuScreensEvent event) {
        event.register(ModMenuTypes.DAGUO_WORKSTATION_MENU.get(), DaguoWorkstationScreen::new);
        event.register(ModMenuTypes.COMPRESSED_BINLANG_ZHA_FURNACE_MENU.get(), CompressedBinlangZhaFurnaceScreen::new);
    }
}
