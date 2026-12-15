package com.steelrework.therebackrooms;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class TheNeighborEntity extends BackroomsMobBase {
    private int whisperCooldown = 0;
    public TheNeighborEntity(EntityType<? extends Zombie> type, Level level) { super(type, level); }
    @Override protected void registerGoals() {
        goalSelector.addGoal(7,new WaterAvoidingRandomStrollGoal(this,0.35D));
        goalSelector.addGoal(8,new RandomLookAroundGoal(this));
    }
    @Override public void tick() {
        super.tick();
        if(level().isClientSide) return;
        Player p=level().getNearestPlayer(this,12.0D);
        if(p!=null) {
            if(whisperCooldown--<=0) {
                p.displayClientMessage(Component.literal("...ты не один..."),true);
                whisperCooldown=100;
            }
            if(distanceToSqr(p)<16.0D) discard();
        }
    }
}
