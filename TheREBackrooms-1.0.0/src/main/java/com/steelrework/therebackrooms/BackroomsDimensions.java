package com.steelrework.therebackrooms;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.entity.Relative;
import java.util.Set;

public final class BackroomsDimensions {
    public static final ResourceKey<Level> BACKROOMS = ResourceKey.create(Registries.DIMENSION,
        ResourceLocation.fromNamespaceAndPath(TheREBackrooms.MOD_ID,"backrooms"));
    public static final ResourceKey<Level> FLOWER_GARDEN = ResourceKey.create(Registries.DIMENSION,
        ResourceLocation.fromNamespaceAndPath(TheREBackrooms.MOD_ID,"flower_garden"));
    private BackroomsDimensions() {}

    public static boolean travel(ServerPlayer player, ResourceKey<Level> key) {
        ServerLevel destination=player.getServer().getLevel(key);
        if(destination==null) return false;
        if (key.equals(BACKROOMS)) {
            BackroomsWorlds.enterLevel(player, 0);
            return true;
        }
        if (key.equals(FLOWER_GARDEN)) {
            BackroomsWorlds.enterGarden(player);
            return true;
        }
        BlockPos spawn=new BlockPos(0,100,0);
        buildPlatform(destination,spawn,false);
        player.teleportTo(destination,spawn.getX()+0.5D,spawn.getY()+1,spawn.getZ()+0.5D,Set.of(),player.getYRot(),player.getXRot(),true);
        return true;
    }
    private static void buildPlatform(ServerLevel level,BlockPos o,boolean garden) {
        var floor=(garden?Blocks.MOSS_BLOCK:Blocks.YELLOW_TERRACOTTA).defaultBlockState();
        var wall=(garden?Blocks.MOSSY_STONE_BRICKS:Blocks.YELLOW_WOOL).defaultBlockState();
        for(int x=-16;x<=16;x++) for(int z=-16;z<=16;z++) {
            level.setBlock(o.offset(x,0,z),floor,3);
            if(Math.abs(x)==16||Math.abs(z)==16) for(int y=1;y<7;y++) level.setBlock(o.offset(x,y,z),wall,3);
        }
        for(int x=-4;x<=4;x+=4) level.setBlock(o.offset(x,6,-5),Blocks.SEA_LANTERN.defaultBlockState(),3);
    }
}
