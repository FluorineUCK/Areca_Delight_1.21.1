package asia.zehao.arecadelight.block.entity;

import asia.zehao.arecadelight.ModItems;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class CompressedDaguoArrowEntity extends AbstractArrow {

    public static final EntityType.EntityFactory<CompressedDaguoArrowEntity> FACTORY = CompressedDaguoArrowEntity::new;

    public CompressedDaguoArrowEntity(EntityType<? extends CompressedDaguoArrowEntity> type, Level level) {
        super(type, level);
    }

    public CompressedDaguoArrowEntity(Level level, LivingEntity shooter) {
        super(ModEntities.COMPRESSED_DAGUO_ARROW.get(), shooter, level, new ItemStack(ModItems.COMPRESSED_DAGUO_ARROW.get()), ItemStack.EMPTY);
        this.setBaseDamage(4.0D);
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return new ItemStack(ModItems.COMPRESSED_DAGUO_ARROW.get());
    }
}
