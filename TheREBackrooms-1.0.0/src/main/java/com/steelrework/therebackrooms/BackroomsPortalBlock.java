package com.steelrework.therebackrooms;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

/** Unmarked VHS door used to move between the campaign and Flower Garden. */
public class BackroomsPortalBlock extends Block {
    public BackroomsPortalBlock(Properties properties) { super(properties); }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos,
                                                Player player, BlockHitResult hit) {
        if (level.isClientSide) return InteractionResult.SUCCESS;
        if (!(player instanceof ServerPlayer serverPlayer)) return InteractionResult.PASS;
        serverPlayer.displayClientMessage(Component.literal("▓▒░ SIGNAL TRANSFER ░▒▓"), true);
        if (serverPlayer.getPersistentData().getBoolean("therebackrooms_in_garden")) {
            BackroomsWorlds.nextGarden(serverPlayer);
        } else if (serverPlayer.getPersistentData().getBoolean("therebackrooms_redux")) {
            BackroomsWorlds.nextRedux(serverPlayer);
        } else {
            BackroomsWorlds.nextCampaign(serverPlayer);
        }
        return InteractionResult.CONSUME;
    }
}
