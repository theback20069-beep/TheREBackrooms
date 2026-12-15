package com.steelrework.therebackrooms;

import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

/** Final Flower Garden encounter. Its phases become more active as health decreases. */
public class GiantBloomEntity extends BackroomsMobBase {
    private int summonCooldown = 0;

    public GiantBloomEntity(EntityType<? extends Zombie> type, Level level) {
        super(type, level);
        setPersistenceRequired();
        setCustomName(Component.literal("GIANT BLOOM"));
        setCustomNameVisible(true);
    }

    public static AttributeSupplier.Builder createBossAttributes() {
        return Zombie.createAttributes()
                .add(Attributes.MAX_HEALTH, 180.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.22D)
                .add(Attributes.FOLLOW_RANGE, 40.0D)
                .add(Attributes.ATTACK_DAMAGE, 8.0D)
                .add(Attributes.ARMOR, 8.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.8D);
    }

    @Override protected void registerGoals() {
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 0.85D, true));
        goalSelector.addGoal(7, new WaterAvoidingRandomStrollGoal(this, 0.25D));
        goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override public void tick() {
        super.tick();
        if (level().isClientSide) return;
        if (summonCooldown > 0) summonCooldown--;
        float healthRatio = getHealth() / getMaxHealth();
        if (healthRatio <= 0.5F && summonCooldown == 0) {
            summonFlowerEye();
            summonCooldown = healthRatio <= 0.25F ? 100 : 180;
        }
        if (healthRatio <= 0.25F && tickCount % 100 == 0) {
            addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 120, 0, true, false));
            setCustomName(Component.literal("GIANT BLOOM // AWAKENED"));
        }
    }

    private void summonFlowerEye() {
        var eye = ModEntities.FLOWER_EYE.get().create(level());
        if (eye == null) return;
        double angle = getRandom().nextDouble() * Math.PI * 2.0D;
        double x = getX() + Math.cos(angle) * 4.0D;
        double z = getZ() + Math.sin(angle) * 4.0D;
        eye.moveTo(x, getY(), z, 0.0F, 0.0F);
        level().addFreshEntity(eye);
        Player nearest = level().getNearestPlayer(this, 20.0D);
        if (nearest != null) nearest.displayClientMessage(Component.literal("FLOWER SIGNAL // НОВЫЙ НАБЛЮДАТЕЛЬ"), true);
    }
}
