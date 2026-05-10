package asia.zehao.arecadelight.event;

import asia.zehao.arecadelight.ArecaDelight;
import asia.zehao.arecadelight.ModBlocks;
import asia.zehao.arecadelight.ModMenuTypes;
import asia.zehao.arecadelight.block.entity.ModEntities;
import asia.zehao.arecadelight.client.renderer.WolfEyesLayer;
import asia.zehao.arecadelight.client.renderer.entity.CompressedDaguoArrowRenderer;
import asia.zehao.arecadelight.screen.CompressedBinlangZhaFurnaceScreen;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.WolfRenderer;
import net.minecraft.world.entity.EntityType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = ArecaDelight.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientEvents {

    @SubscribeEvent
    public static void onAddLayers(EntityRenderersEvent.AddLayers event) {
        EntityRenderer<?> renderer = event.getRenderer(EntityType.WOLF);
        if (renderer instanceof WolfRenderer wolfRenderer) {
            wolfRenderer.addLayer(new WolfEyesLayer(wolfRenderer));
        }
    }

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.COMPRESSED_DAGUO_ARROW.get(),
                context -> new CompressedDaguoArrowRenderer(context));
    }
}
