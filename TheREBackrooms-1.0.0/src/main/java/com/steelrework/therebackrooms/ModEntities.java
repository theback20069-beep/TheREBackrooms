package com.steelrework.therebackrooms;

import net.minecraft.world.entity.EntityType;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
        DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, TheREBackrooms.MOD_ID);

    public static final RegistryObject<EntityType<TheCloserEntity>> THE_CLOSER = ENTITY_TYPES.register("the_closer",
        () -> EntityType.Builder.of(TheCloserEntity::new, MobCategory.MONSTER).sized(0.65F, 2.85F).clientTrackingRange(10).build(key("the_closer")));
    public static final RegistryObject<EntityType<TheNeighborEntity>> THE_NEIGHBOR = ENTITY_TYPES.register("the_neighbor",
        () -> EntityType.Builder.of(TheNeighborEntity::new, MobCategory.MONSTER).sized(0.6F, 1.95F).clientTrackingRange(10).build(key("the_neighbor")));
    public static final RegistryObject<EntityType<StaticWalkerEntity>> STATIC_WALKER = ENTITY_TYPES.register("static_walker",
        () -> EntityType.Builder.of(StaticWalkerEntity::new, MobCategory.MONSTER).sized(0.6F, 1.95F).clientTrackingRange(10).build(key("static_walker")));
    public static final RegistryObject<EntityType<LightsFlickerEntity>> LIGHTS_FLICKER = ENTITY_TYPES.register("lights_flicker",
        () -> EntityType.Builder.of(LightsFlickerEntity::new, MobCategory.MONSTER).sized(0.2F, 0.2F).clientTrackingRange(8).build(key("lights_flicker")));
    public static final RegistryObject<EntityType<ThePeekerEntity>> THE_PEEKER = ENTITY_TYPES.register("the_peeker",
        () -> EntityType.Builder.of(ThePeekerEntity::new, MobCategory.MONSTER).sized(0.45F, 0.65F).clientTrackingRange(8).build(key("the_peeker")));
    public static final RegistryObject<EntityType<FlowerEyeEntity>> FLOWER_EYE = ENTITY_TYPES.register("flower_eye",
        () -> EntityType.Builder.of(FlowerEyeEntity::new, MobCategory.MONSTER).sized(0.7F, 0.9F).clientTrackingRange(8).build(key("flower_eye")));
    public static final RegistryObject<EntityType<GiantBloomEntity>> GIANT_BLOOM = ENTITY_TYPES.register("giant_bloom",
        () -> EntityType.Builder.of(GiantBloomEntity::new, MobCategory.MONSTER).sized(2.2F, 3.2F).clientTrackingRange(12).build(key("giant_bloom")));

    private static ResourceKey<EntityType<?>> key(String path) {
        return ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(TheREBackrooms.MOD_ID, path));
    }

    private ModEntities() {}
}
