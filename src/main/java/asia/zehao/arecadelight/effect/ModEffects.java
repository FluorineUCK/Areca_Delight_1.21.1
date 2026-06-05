package asia.zehao.arecadelight.effect;

import asia.zehao.arecadelight.ArecaDelight;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;



public class ModEffects {
    public static final DeferredRegister<MobEffect> EFFECTS =
            DeferredRegister.create(Registries.MOB_EFFECT, ArecaDelight.MODID);

    public static final DeferredHolder<MobEffect, MobEffect> BATHED_IN_FIRE = EFFECTS.register("bathed_in_fire",
            () -> new CustomDebuff.BathedInFireEffect(MobEffectCategory.BENEFICIAL, 0xFF4500));

    public static final DeferredHolder<MobEffect, MobEffect> ULCER_V1 = EFFECTS.register("ulcer_v1",
            () -> new CustomDebuff(MobEffectCategory.HARMFUL, 0x8B4513));

    public static final DeferredHolder<MobEffect, MobEffect> ULCER_V2 = EFFECTS.register("ulcer_v2",
            () -> new CustomDebuff(MobEffectCategory.HARMFUL, 0x4B0082));

    public static final DeferredHolder<MobEffect, MobEffect> ADDICTION_V1 = EFFECTS.register("addiction_v1",
            () -> new CustomDebuff(MobEffectCategory.HARMFUL, 0x708090));

    public static final DeferredHolder<MobEffect, MobEffect> EXCITEMENT = EFFECTS.register("excitement",
            () -> new ExcitementEffect(MobEffectCategory.BENEFICIAL, 0xFF4500)
                    .addAttributeModifier(Attributes.ATTACK_DAMAGE,
                            ResourceLocation.fromNamespaceAndPath(ArecaDelight.MODID, "excitement"),
                            3.0D, AttributeModifier.Operation.ADD_VALUE));

    public static final DeferredHolder<MobEffect, MobEffect> ADDICTION_V2 = EFFECTS.register("addiction_v2",
            () -> new CustomDebuff(MobEffectCategory.HARMFUL, 0x2F4F4F));

    public static final DeferredHolder<MobEffect, MobEffect> ANCIENT_BREATH = EFFECTS.register("ancient_breath",
            () -> new AncientBreathEffect(MobEffectCategory.BENEFICIAL, 0x00FFFF));

    public static final DeferredHolder<MobEffect, MobEffect> THROAT_LOCK = EFFECTS.register("throat_lock",
            () -> new MobEffect(MobEffectCategory.HARMFUL, 0x4B0082) {});

    public static final DeferredHolder<MobEffect, MobEffect> REFRESHED = EFFECTS.register("refreshed",
            () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xFFFFE0) {});

    public static final DeferredHolder<MobEffect, MobEffect> NOURISHMENT = DeferredHolder.create(
            Registries.MOB_EFFECT,
            ResourceLocation.parse("farmersdelight:nourishment"));

    public static final DeferredHolder<MobEffect, MobEffect> COMFORT = DeferredHolder.create(
            Registries.MOB_EFFECT,
            ResourceLocation.parse("farmersdelight:comfort"));

    public static class AncientBreathEffect extends MobEffect {
        public AncientBreathEffect(MobEffectCategory category, int color) {
            super(category, color);
        }
    }

    public static class ExcitementEffect extends MobEffect {
        public ExcitementEffect(MobEffectCategory category, int color) { super(category, color); }
    }

    public static class CustomDebuff extends MobEffect {
        public CustomDebuff(MobEffectCategory category, int color) {
            super(category, color);
        }

        public static class BathedInFireEffect extends MobEffect {
            public BathedInFireEffect(MobEffectCategory category, int color) {
                super(category, color);
            }

            @Override
            public boolean applyEffectTick(LivingEntity entity, int amplifier) {
                if (entity.isOnFire()) {
                    entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, false, false, true));
                }
                return true;
            }

            @Override
            public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
                return duration % 20 == 0;
            }

        }

        @Override
        public boolean applyEffectTick(LivingEntity entity, int amplifier) {
            if (entity instanceof Player player) {
                if (this == ModEffects.ADDICTION_V1.get()) {
                    player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, -1, false, false, false));
                    player.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 40, 0, false, false, false));
                } else if (this == ModEffects.ADDICTION_V2.get()) {
                    player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, -2, false, false, false));
                    player.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 40, 1, false, false, false));
                    player.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 40, 0, false, false, false));
                }
            }
            return true;
        }

        @Override
        public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
            return duration % 20 == 0;
        }
    }

}
