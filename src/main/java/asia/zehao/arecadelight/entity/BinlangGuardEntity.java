package asia.zehao.arecadelight.entity;

import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.LargeFireball;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class BinlangGuardEntity extends IronGolem implements RangedAttackMob {
    private final ServerBossEvent bossEvent;

    private RangedAttackGoal rangedGoal;
    private MeleeAttackGoal meleeGoal;

    public BinlangGuardEntity(EntityType<? extends IronGolem> type, Level level) {
        super(type, level);
        this.bossEvent = new ServerBossEvent(this.getDisplayName(), BossEvent.BossBarColor.RED, BossEvent.BossBarOverlay.PROGRESS);
        this.bossEvent.setDarkenScreen(true);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return IronGolem.createAttributes()
                .add(Attributes.MAX_HEALTH, 1000.0D)
                .add(Attributes.ATTACK_DAMAGE, 35.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.3D)
                .add(Attributes.FOLLOW_RANGE, 40.0D);
    }

    @Override
    protected void registerGoals() {

        if (this.rangedGoal == null) {
            this.rangedGoal = new RangedAttackGoal(this, 1.25D, 30, 25.0F);
        }
        if (this.meleeGoal == null) {
            this.meleeGoal = new MeleeAttackGoal(this, 1.2D, false);
        }

        this.goalSelector.addGoal(0, new FloatGoal(this));

        this.goalSelector.addGoal(2, this.rangedGoal);

        this.goalSelector.addGoal(3, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!this.level().isClientSide) {
            this.bossEvent.setProgress(this.getHealth() / this.getMaxHealth());
            if (this.tickCount % 20 == 0) {
                float healthPercent = this.getHealth() / this.getMaxHealth();

                if (healthPercent > 0.5F) {
                    this.goalSelector.removeGoal(this.meleeGoal);
                    this.goalSelector.addGoal(2, this.rangedGoal);
                    this.bossEvent.setColor(BossEvent.BossBarColor.RED);
                    if (this.hasEffect(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE)) {
                        this.removeEffect(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE);
                    }
                } else {
                    this.goalSelector.removeGoal(this.rangedGoal);
                    this.goalSelector.addGoal(1, this.meleeGoal);
                    this.bossEvent.setColor(BossEvent.BossBarColor.YELLOW);

                    if (!this.hasEffect(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE)) {
                        this.addEffect(new net.minecraft.world.effect.MobEffectInstance(
                                net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE,
                                999999, 2, false, true, true));
                    }
                }
                if (this.getHealth() < this.getMaxHealth()) {
                    this.heal(3.0F);
                }
            }
        }
    }

    @Override
    public void performRangedAttack(LivingEntity target, float velocity) {
        double d0 = target.getX() - this.getX();
        double d1 = target.getY(0.5D) - this.getY(0.5D);
        double d2 = target.getZ() - this.getZ();

        // 使用 Vec3 构造器
        LargeFireball fireball = new LargeFireball(this.level(), this, new Vec3(d0, d1, d2), 3);
        fireball.setPos(this.getX(), this.getY() + 2.5D, this.getZ());
        this.level().addFreshEntity(fireball);
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.is(DamageTypes.IN_FIRE) || source.is(DamageTypes.ON_FIRE)
                || source.is(DamageTypes.EXPLOSION) || source.is(DamageTypes.PLAYER_EXPLOSION)) {
            return false;
        }
        return super.hurt(source, amount);
    }

    @Override
    public boolean fireImmune() { return true; }

    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        this.bossEvent.addPlayer(player);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        this.bossEvent.removePlayer(player);
    }
}