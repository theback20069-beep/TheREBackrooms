package com.steelrework.therebackrooms.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ZombieRenderer;
import net.minecraft.client.renderer.entity.state.ZombieRenderState;
import net.minecraft.resources.ResourceLocation;

/** Renderer with a creature-specific geometry layer, texture, and proportions. */
public class BackroomsMobRenderer extends ZombieRenderer {
    private final ResourceLocation texture;
    private final float creatureScale;

    public BackroomsMobRenderer(EntityRendererProvider.Context context, String texturePath,
                                ModelLayerLocation layer, BackroomsMobModel.Variant variant, float creatureScale) {
        super(context);
        this.texture = ResourceLocation.fromNamespaceAndPath("therebackrooms", texturePath);
        this.creatureScale = creatureScale;
        this.model = new BackroomsMobModel(context.bakeLayer(layer), variant);
    }

    @Override public ResourceLocation getTextureLocation(ZombieRenderState state) {
        return texture;
    }

    @Override protected void scale(ZombieRenderState state, PoseStack poseStack) {
        poseStack.scale(creatureScale, creatureScale, creatureScale);
    }
}
