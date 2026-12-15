package com.steelrework.therebackrooms;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid=TheREBackrooms.MOD_ID, bus=Mod.EventBusSubscriber.Bus.MOD)
public final class ModEntityEvents {
    private ModEntityEvents() {}
    @SubscribeEvent public static void attributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.THE_CLOSER.get(), BackroomsMobBase.createBackroomsAttributes().build());
        event.put(ModEntities.THE_NEIGHBOR.get(), BackroomsMobBase.createBackroomsAttributes().build());
        event.put(ModEntities.STATIC_WALKER.get(), BackroomsMobBase.createBackroomsAttributes().build());
        event.put(ModEntities.LIGHTS_FLICKER.get(), BackroomsMobBase.createBackroomsAttributes().build());
        event.put(ModEntities.THE_PEEKER.get(), BackroomsMobBase.createBackroomsAttributes().build());
        event.put(ModEntities.FLOWER_EYE.get(), BackroomsMobBase.createBackroomsAttributes().build());
        event.put(ModEntities.GIANT_BLOOM.get(), GiantBloomEntity.createBossAttributes().build());
    }
}
