package com.steelrework.therebackrooms;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class LightsFlickerEntity extends BackroomsMobBase {
    public LightsFlickerEntity(EntityType<? extends Zombie> type, Level level) { super(type, level); setNoAi(true); setInvisible(true); }
    @Override public void tick() {
        super.tick();
        if(level().isClientSide) return;
        Player p=level().getNearestPlayer(this,10.0D);
        if(p!=null && tickCount%100==0) {
            p.addEffect(new MobEffectInstance(MobEffects.DARKNESS,200,0,false,false,true));
            p.addEffect(new MobEffectInstance(MobEffects.BLINDNESS,25,0,false,false,true));
        }
        if(tickCount>2400) discard();
    }
}
