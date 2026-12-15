package com.steelrework.therebackrooms.client;

import com.steelrework.therebackrooms.TheREBackrooms;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;

public final class BackroomsModelLayers {
    public static final ModelLayerLocation CLOSER = layer("the_closer");
    public static final ModelLayerLocation NEIGHBOR = layer("the_neighbor");
    public static final ModelLayerLocation STATIC_WALKER = layer("static_walker");
    public static final ModelLayerLocation PEEKER = layer("the_peeker");
    public static final ModelLayerLocation FLOWER_EYE = layer("flower_eye");
    public static final ModelLayerLocation GIANT_BLOOM = layer("giant_bloom");

    private static ModelLayerLocation layer(String name) {
        return new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(TheREBackrooms.MOD_ID, name), "main");
    }
    private BackroomsModelLayers() {}
}
