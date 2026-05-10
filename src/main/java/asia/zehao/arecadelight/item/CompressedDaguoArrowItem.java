package asia.zehao.arecadelight.item;

import asia.zehao.arecadelight.block.entity.CompressedDaguoArrowEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class CompressedDaguoArrowItem extends ArrowItem {
    public CompressedDaguoArrowItem(Properties properties) {
        super(properties);
    }

    @Override
    public AbstractArrow createArrow(Level level, ItemStack stack, LivingEntity shooter, @Nullable ItemStack weapon) {
        return new CompressedDaguoArrowEntity(level, shooter);
    }
}
