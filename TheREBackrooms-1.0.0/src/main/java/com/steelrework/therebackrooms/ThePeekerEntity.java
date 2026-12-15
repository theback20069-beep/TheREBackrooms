package com.steelrework.therebackrooms;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class ThePeekerEntity extends BackroomsMobBase {
    public ThePeekerEntity(EntityType<? extends Zombie> type, Level level) { super(type, level); setNoAi(true); }
    @Override public void tick() {
        super.tick();
        if(level().isClientSide) return;
        setInvisible((tickCount/40)%2==0);
        Player p=level().getNearestPlayer(this,16.0D);
        if(p==null && tickCount>80) discard();
    }
}
