package com.steelrework.therebackrooms;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid=TheREBackrooms.MOD_ID)
public final class BackroomsCommands {
 private BackroomsCommands(){}
 @SubscribeEvent public static void register(RegisterCommandsEvent e){
  e.getDispatcher().register(Commands.literal("backrooms")
   .then(Commands.literal("level").then(Commands.argument("id",IntegerArgumentType.integer(0,6)).executes(c->{BackroomsWorlds.enterLevel(c.getSource().getPlayerOrException(),IntegerArgumentType.getInteger(c,"id"));return 1;})))
   .then(Commands.literal("campaign").executes(c->{BackroomsWorlds.enterLevel(c.getSource().getPlayerOrException(),0);return 1;}))
   .then(Commands.literal("next").executes(c->{var p=c.getSource().getPlayerOrException();if(p.getPersistentData().getBoolean("therebackrooms_redux"))BackroomsWorlds.nextRedux(p);else BackroomsWorlds.nextCampaign(p);return 1;}))
   .then(Commands.literal("redux").executes(c->{BackroomsWorlds.startRedux(c.getSource().getPlayerOrException());return 1;}))
   .then(Commands.literal("reduxredux").executes(c->{var p=c.getSource().getPlayerOrException();p.getPersistentData().putBoolean("therebackrooms_reduxredux",true);BackroomsWorlds.randomJump(p);p.sendSystemMessage(Component.literal("REDUX REDUX активирован. Используй /backrooms stopredux для остановки."));return 1;}))
   .then(Commands.literal("stopredux").executes(c->{var p=c.getSource().getPlayerOrException();p.getPersistentData().putBoolean("therebackrooms_reduxredux",false);p.sendSystemMessage(Component.literal("REDUX REDUX остановлен."));return 1;}))
   .then(Commands.literal("return").executes(c->{BackroomsWorlds.returnToOrigin(c.getSource().getPlayerOrException());return 1;}))
   .then(Commands.literal("sanity").then(Commands.argument("value",IntegerArgumentType.integer(0,100)).executes(c->{var p=c.getSource().getPlayerOrException();int v=IntegerArgumentType.getInteger(c,"value");p.getPersistentData().putInt("therebackrooms_sanity",v);c.getSource().sendSuccess(()->Component.literal("Sanity = "+v),false);return 1;})))
   .then(Commands.literal("dimension").then(Commands.literal("backrooms").executes(c->{boolean ok=BackroomsDimensions.travel(c.getSource().getPlayerOrException(),BackroomsDimensions.BACKROOMS);c.getSource().sendSuccess(()->Component.literal(ok?"Entered Backrooms dimension.":"Dimension missing: datapack failed to load."),false);return ok?1:0;})).then(Commands.literal("flower_garden").executes(c->{boolean ok=BackroomsDimensions.travel(c.getSource().getPlayerOrException(),BackroomsDimensions.FLOWER_GARDEN);c.getSource().sendSuccess(()->Component.literal(ok?"Entered Flower Garden dimension.":"Dimension missing: datapack failed to load."),false);return ok?1:0;})))
   .then(Commands.literal("spawn").then(Commands.literal("closer").executes(c->spawn(c.getSource(),ModEntities.THE_CLOSER.get())))
    .then(Commands.literal("neighbor").executes(c->spawn(c.getSource(),ModEntities.THE_NEIGHBOR.get())))
    .then(Commands.literal("static_walker").executes(c->spawn(c.getSource(),ModEntities.STATIC_WALKER.get())))
    .then(Commands.literal("lights_flicker").executes(c->spawn(c.getSource(),ModEntities.LIGHTS_FLICKER.get())))
    .then(Commands.literal("peeker").executes(c->spawn(c.getSource(),ModEntities.THE_PEEKER.get())))
    .then(Commands.literal("flower_eye").executes(c->spawn(c.getSource(),ModEntities.FLOWER_EYE.get())))
    .then(Commands.literal("giant_bloom").executes(c->spawn(c.getSource(),ModEntities.GIANT_BLOOM.get()))))
   .then(Commands.literal("garden").executes(c->{BackroomsWorlds.enterGarden(c.getSource().getPlayerOrException());return 1;})
    .then(Commands.literal("next").executes(c->{BackroomsWorlds.nextGarden(c.getSource().getPlayerOrException());return 1;}))
    .then(Commands.literal("save").executes(c->{var p=c.getSource().getPlayerOrException();p.getPersistentData().putInt("therebackrooms_garden_checkpoint",p.getPersistentData().getInt("therebackrooms_garden_stage"));p.displayClientMessage(Component.literal("Точка сохранения записана."),false);return 1;}))
    .then(Commands.literal("load").executes(c->{BackroomsWorlds.loadGarden(c.getSource().getPlayerOrException());return 1;}))
    .then(Commands.literal("return").executes(c->{BackroomsWorlds.returnToBackrooms(c.getSource().getPlayerOrException());return 1;}))));
 }
 private static int spawn(net.minecraft.commands.CommandSourceStack source,EntityType<?> type) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
  var p=source.getPlayerOrException();var entity=type.create(p.serverLevel());if(entity==null)return 0;entity.moveTo(p.getX()+2,p.getY(),p.getZ()+2,p.getYRot(),0);p.serverLevel().addFreshEntity(entity);return 1;
 }
}
