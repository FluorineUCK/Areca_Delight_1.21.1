package asia.zehao.arecadelight.block.entity;

import asia.zehao.arecadelight.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import static net.neoforged.neoforge.internal.versions.neoforge.NeoForgeVersion.MOD_ID;

public class CompressedDaguoArrowEntity extends AbstractArrow {

    public static final EntityType.EntityFactory<CompressedDaguoArrowEntity> FACTORY = CompressedDaguoArrowEntity::new;

    public CompressedDaguoArrowEntity(EntityType<? extends CompressedDaguoArrowEntity> type, Level level) {
        super(type, level);
        this.setPickupItemStack(new ItemStack(ModItems.COMPRESSED_DAGUO_ARROW.get()));
        this.setBaseDamage(4.0D);
    }

    public CompressedDaguoArrowEntity(Level level, LivingEntity shooter) {
        super(ModEntities.COMPRESSED_DAGUO_ARROW.get(), level);   // 只有实体类型和世界
        this.setOwner(shooter);
        this.setPos(shooter.getX(), shooter.getEyeY() - 0.1, shooter.getZ());
        this.setPickupItemStack(new ItemStack(ModItems.COMPRESSED_DAGUO_ARROW.get()));
        this.setBaseDamage(4.0D);
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return new ItemStack(ModItems.COMPRESSED_DAGUO_ARROW.get());
    }
}