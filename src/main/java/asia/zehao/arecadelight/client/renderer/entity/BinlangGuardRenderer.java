package asia.zehao.arecadelight.client.renderer.entity;

import asia.zehao.arecadelight.ArecaDelight;
import asia.zehao.arecadelight.entity.BinlangGuardEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.IronGolemModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class BinlangGuardRenderer extends MobRenderer<BinlangGuardEntity, IronGolemModel<BinlangGuardEntity>> {

    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(ArecaDelight.MODID, "textures/entity/binlang_guard.png");

    public BinlangGuardRenderer(EntityRendererProvider.Context context) {
        super(context, new IronGolemModel<>(context.bakeLayer(ModelLayers.IRON_GOLEM)), 0.7F);
    }

    @Override
    public ResourceLocation getTextureLocation(BinlangGuardEntity entity) {
        return TEXTURE;
    }

    @Override
    protected void scale(BinlangGuardEntity entity, PoseStack poseStack, float partialTickTime) {
        poseStack.scale(2.0F, 2.0F, 2.0F);
    }
}