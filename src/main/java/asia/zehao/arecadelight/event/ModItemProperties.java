package asia.zehao.arecadelight.event;

import asia.zehao.arecadelight.ModItems;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ChargedProjectiles;


public class ModItemProperties {
    public static void addCustomItemProperties() {
        ItemProperties.register(ModItems.COMPRESSED_BINLANG_BOW.get(), ResourceLocation.parse("pull"), (stack, level, entity, seed) -> {
            if (entity == null) return 0.0F;
            return entity.getUseItem() != stack ? 0.0F : (float)(stack.getUseDuration(entity) - entity.getUseItemRemainingTicks()) / 20.0F;
        });

        ItemProperties.register(ModItems.COMPRESSED_BINLANG_BOW.get(), ResourceLocation.parse("pulling"), (stack, level, entity, seed) -> {
            return entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0F : 0.0F;
        });
        ItemProperties.register(ModItems.DAGUO_ALLOY_CROSSBOW.get(), ResourceLocation.parse("pull"), (stack, level, entity, seed) -> {
            if (entity == null) return 0.0F;
            return CrossbowItem.isCharged(stack) ? 0.0F : (float)(stack.getUseDuration(entity) - entity.getUseItemRemainingTicks()) / 13.0F;
        });

        ItemProperties.register(ModItems.DAGUO_ALLOY_CROSSBOW.get(), ResourceLocation.parse("pulling"), (stack, level, entity, seed) -> {
            return entity != null && entity.isUsingItem() && entity.getUseItem() == stack && !CrossbowItem.isCharged(stack) ? 1.0F : 0.0F;
        });

        ItemProperties.register(ModItems.DAGUO_ALLOY_CROSSBOW.get(), ResourceLocation.parse("charged"), (stack, level, entity, seed) -> {
            return entity != null && CrossbowItem.isCharged(stack) ? 1.0F : 0.0F;
        });

        ItemProperties.register(ModItems.DAGUO_ALLOY_CROSSBOW.get(), ResourceLocation.parse("firework"), (stack, level, entity, seed) -> {
            return entity != null && CrossbowItem.isCharged(stack) && hasFirework(stack) ? 1.0F : 0.0F;
        });
    }
    private static boolean hasFirework(ItemStack stack) {
        ChargedProjectiles projectiles = stack.get(DataComponents.CHARGED_PROJECTILES);
        if (projectiles != null) {
            for (ItemStack itemstack : projectiles.getItems()) {
                if (itemstack.is(Items.FIREWORK_ROCKET)) {
                    return true;
                }
            }
        }
        return false;
    }

}
