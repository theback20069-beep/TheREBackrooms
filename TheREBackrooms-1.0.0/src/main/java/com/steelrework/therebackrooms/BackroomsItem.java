package com.steelrework.therebackrooms;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public final class BackroomsItem extends Item {
    public enum Action { ENTER_LEVEL_0, TOGGLE_GLASSES, ENTER_GARDEN, RETURN_FROM_GARDEN }
    private final Action action;

    public BackroomsItem(Action action, Properties properties) {
        super(properties);
        this.action = action;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide && player instanceof net.minecraft.server.level.ServerPlayer serverPlayer) {
            switch (action) {
                case ENTER_LEVEL_0 -> BackroomsWorlds.enterLevel(serverPlayer, 0);
                case ENTER_GARDEN -> BackroomsWorlds.enterGarden(serverPlayer);
                case RETURN_FROM_GARDEN -> BackroomsWorlds.returnToBackrooms(serverPlayer);
                case TOGGLE_GLASSES -> {
                    boolean enabled = !serverPlayer.getPersistentData().getBoolean("therebackrooms_truth_glasses");
                    serverPlayer.getPersistentData().putBoolean("therebackrooms_truth_glasses", enabled);
                    serverPlayer.displayClientMessage(net.minecraft.network.chat.Component.literal(
                        enabled ? "Очки истины: включены" : "Очки истины: выключены"), true);
                }
            }
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}
