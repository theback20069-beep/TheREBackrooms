package com.steelrework.therebackrooms;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class StaticWalkerEntity extends BackroomsMobBase {
    public StaticWalkerEntity(EntityType<? extends Zombie> type, Level level) { super(type, level); }
    @Override protected void registerGoals() {
        goalSelector.addGoal(2,new MeleeAttackGoal(this,0.65D,true));
        goalSelector.addGoal(7,new WaterAvoidingRandomStrollGoal(this,0.5D));
        goalSelector.addGoal(8,new RandomLookAroundGoal(this));
        targetSelector.addGoal(1,new NearestAttackableTargetGoal<>(this,Player.class,true));
    }
    @Override public void tick() {
        super.tick();
        if(level().isClientSide || tickCount<10) return;
        Player p=level().getNearestPlayer(this,18.0D);
        if(p!=null) {
            Vec3 toEntity=position().subtract(p.getEyePosition()).normalize();
            double facing=p.getViewVector(1.0F).normalize().dot(toEntity);
            if(facing>0.94D) {
                p.displayClientMessage(Component.literal("♫ KRRR—SHHHH"),true);
                discard();
            }
        }
    }
}
