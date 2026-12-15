package com.steelrework.therebackrooms;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.phys.AABB;

/** A stationary watcher that empowers nearby garden creatures. */
public class FlowerEyeEntity extends BackroomsMobBase {
    public FlowerEyeEntity(EntityType<? extends Zombie> type, Level level) {
        super(type, level);
        setNoAi(true);
        setInvulnerable(true);
        setSilent(true);
    }

    @Override public void tick() {
        super.tick();
        if (level().isClientSide) return;
        setDeltaMovement(0, 0, 0);
        if (tickCount % 20 != 0) return;
        AABB aura = getBoundingBox().inflate(5.0D);
        for (var mob : level().getEntitiesOfClass(net.minecraft.world.entity.Mob.class, aura,
                e -> e != this && !(e instanceof FlowerEyeEntity))) {
            mob.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 45, 0, true, false));
            mob.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 45, 0, true, false));
        }
        Player nearest = level().getNearestPlayer(this, 12.0D);
        if (nearest != null) {
            double dx = nearest.getX() - getX();
            double dz = nearest.getZ() - getZ();
            setYRot((float)(Math.atan2(dz, dx) * (180.0D / Math.PI)) - 90.0F);
            if (nearest.distanceToSqr(this) <= 25.0D
                    && !nearest.getPersistentData().getBoolean("therebackrooms_truth_glasses")) {
                nearest.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 25, 0, true, false));
            }
        }
    }
}
