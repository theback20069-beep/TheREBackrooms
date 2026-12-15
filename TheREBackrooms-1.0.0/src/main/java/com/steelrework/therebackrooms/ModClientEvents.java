package com.steelrework.therebackrooms;

import com.steelrework.therebackrooms.client.BackroomsMobModel;
import com.steelrework.therebackrooms.client.BackroomsMobRenderer;
import com.steelrework.therebackrooms.client.BackroomsModelLayers;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = TheREBackrooms.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ModClientEvents {
    private ModClientEvents() {}

    @SubscribeEvent public static void layers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(BackroomsModelLayers.CLOSER, () -> BackroomsMobModel.createLayer(BackroomsMobModel.Variant.CLOSER));
        event.registerLayerDefinition(BackroomsModelLayers.NEIGHBOR, () -> BackroomsMobModel.createLayer(BackroomsMobModel.Variant.NEIGHBOR));
        event.registerLayerDefinition(BackroomsModelLayers.STATIC_WALKER, () -> BackroomsMobModel.createLayer(BackroomsMobModel.Variant.STATIC_WALKER));
        event.registerLayerDefinition(BackroomsModelLayers.PEEKER, () -> BackroomsMobModel.createLayer(BackroomsMobModel.Variant.PEEKER));
        event.registerLayerDefinition(BackroomsModelLayers.FLOWER_EYE, () -> BackroomsMobModel.createLayer(BackroomsMobModel.Variant.FLOWER_EYE));
        event.registerLayerDefinition(BackroomsModelLayers.GIANT_BLOOM, () -> BackroomsMobModel.createLayer(BackroomsMobModel.Variant.GIANT_BLOOM));
    }

    @SubscribeEvent public static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.THE_CLOSER.get(), provider("textures/entity/the_closer.png", BackroomsModelLayers.CLOSER, BackroomsMobModel.Variant.CLOSER, 1.0F));
        event.registerEntityRenderer(ModEntities.THE_NEIGHBOR.get(), provider("textures/entity/the_neighbor.png", BackroomsModelLayers.NEIGHBOR, BackroomsMobModel.Variant.NEIGHBOR, 1.0F));
        event.registerEntityRenderer(ModEntities.STATIC_WALKER.get(), provider("textures/entity/static_walker.png", BackroomsModelLayers.STATIC_WALKER, BackroomsMobModel.Variant.STATIC_WALKER, 1.0F));
        event.registerEntityRenderer(ModEntities.LIGHTS_FLICKER.get(), provider("textures/entity/static_walker.png", BackroomsModelLayers.STATIC_WALKER, BackroomsMobModel.Variant.STATIC_WALKER, 0.01F));
        event.registerEntityRenderer(ModEntities.THE_PEEKER.get(), provider("textures/entity/the_neighbor.png", BackroomsModelLayers.PEEKER, BackroomsMobModel.Variant.PEEKER, 0.85F));
        event.registerEntityRenderer(ModEntities.FLOWER_EYE.get(), provider("textures/entity/flower_eye.png", BackroomsModelLayers.FLOWER_EYE, BackroomsMobModel.Variant.FLOWER_EYE, 0.9F));
        event.registerEntityRenderer(ModEntities.GIANT_BLOOM.get(), provider("textures/entity/giant_bloom.png", BackroomsModelLayers.GIANT_BLOOM, BackroomsMobModel.Variant.GIANT_BLOOM, 1.65F));
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static <T extends Zombie> EntityRendererProvider<T> provider(String texture,
            net.minecraft.client.model.geom.ModelLayerLocation layer, BackroomsMobModel.Variant variant, float scale) {
        return context -> (EntityRenderer<T, ?>)(EntityRenderer)new BackroomsMobRenderer(context, texture, layer, variant, scale);
    }
}
