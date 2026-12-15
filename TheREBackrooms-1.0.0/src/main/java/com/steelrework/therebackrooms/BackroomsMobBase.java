package com.steelrework.therebackrooms;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.Level;

public abstract class BackroomsMobBase extends Zombie {
    protected BackroomsMobBase(EntityType<? extends Zombie> type, Level level) { super(type, level); }
    public static AttributeSupplier.Builder createBackroomsAttributes() {
        return Zombie.createAttributes()
            .add(Attributes.MAX_HEALTH, 30.0D)
            .add(Attributes.MOVEMENT_SPEED, 0.27D)
            .add(Attributes.FOLLOW_RANGE, 32.0D)
            .add(Attributes.ATTACK_DAMAGE, 0.0D);
    }
    @Override public boolean canBreakDoors() { return false; }
    @Override protected boolean isSunSensitive() { return false; }
}
