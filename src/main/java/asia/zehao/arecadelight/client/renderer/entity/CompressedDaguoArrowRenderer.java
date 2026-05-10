package asia.zehao.arecadelight.client.renderer.entity;

import asia.zehao.arecadelight.ArecaDelight;
import asia.zehao.arecadelight.block.entity.CompressedDaguoArrowEntity;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class CompressedDaguoArrowRenderer extends ArrowRenderer<CompressedDaguoArrowEntity> {

    public static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(ArecaDelight.MODID, "textures/entity/projectiles/compressed_daguo_arrow.png");

    public CompressedDaguoArrowRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(CompressedDaguoArrowEntity entity) {
        return TEXTURE;
    }
}
