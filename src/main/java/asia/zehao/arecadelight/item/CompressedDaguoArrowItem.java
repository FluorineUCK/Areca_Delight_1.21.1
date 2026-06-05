package asia.zehao.arecadelight.item;

import asia.zehao.arecadelight.block.entity.CompressedDaguoArrowEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CompressedDaguoArrowItem extends ArrowItem {
    public CompressedDaguoArrowItem(Properties properties) {
        super(properties);
    }

    @Override
    public @NotNull AbstractArrow createArrow(@NotNull Level level, @NotNull ItemStack stack, @NotNull LivingEntity shooter, @Nullable ItemStack weapon) {
        System.out.println("createArrow called! shooter=" + shooter);
        return new CompressedDaguoArrowEntity(level, shooter);
    }
}