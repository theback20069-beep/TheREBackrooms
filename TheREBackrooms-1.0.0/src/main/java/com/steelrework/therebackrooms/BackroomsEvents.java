package com.steelrework.therebackrooms;

import net.minecraft.network.chat.Component;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = TheREBackrooms.MOD_ID)
public final class BackroomsEvents {
    private BackroomsEvents() {}

    @SubscribeEvent public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        event.getEntity().sendSystemMessage(Component.literal("by Даниял"));
        if (!event.getEntity().getPersistentData().contains("therebackrooms_sanity")) {
            event.getEntity().getPersistentData().putInt("therebackrooms_sanity", 100);
        }
    }

    @SubscribeEvent public static void onTick(TickEvent.PlayerTickEvent.Post event) {
        var player = event.player;
        if (player.level().isClientSide) return;
        var data = player.getPersistentData();
        if (!data.contains("therebackrooms_sanity")) data.putInt("therebackrooms_sanity", 100);
        boolean inBackrooms = player.level().dimension().equals(BackroomsDimensions.BACKROOMS)
                || player.level().dimension().equals(BackroomsDimensions.FLOWER_GARDEN);
        if (inBackrooms && player.tickCount % 600 == 0
                && player instanceof net.minecraft.server.level.ServerPlayer serverPlayer) {
            BackroomsWorlds.trySpawnEncounter(serverPlayer);
        }
        if (inBackrooms && player.tickCount % 1200 == 0) {
            int sanity = Math.max(0, data.getInt("therebackrooms_sanity") - 1);
            data.putInt("therebackrooms_sanity", sanity);
            if (sanity == 25 || sanity == 10) player.sendSystemMessage(Component.literal("SANITY WARNING // " + sanity));
            if (sanity == 0) player.displayClientMessage(Component.literal("S̷I̷G̷N̷A̷L̷ ̷U̷N̷S̷T̷A̷B̷L̷E̷"), true);
        }
        if (data.getBoolean("therebackrooms_reduxredux") && player.tickCount % 2400 == 0
                && player instanceof net.minecraft.server.level.ServerPlayer serverPlayer) {
            BackroomsWorlds.randomJump(serverPlayer);
        }
    }
}
