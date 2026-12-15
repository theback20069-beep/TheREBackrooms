package com.steelrework.therebackrooms;

import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
        DeferredRegister.create(ForgeRegistries.ITEMS, TheREBackrooms.MOD_ID);

    public static final RegistryObject<Item> CLEAN_CASSETTE = ITEMS.register("clean_cassette",
        () -> new BackroomsItem(BackroomsItem.Action.ENTER_LEVEL_0, new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> TRUTH_GLASSES = ITEMS.register("truth_glasses",
        () -> new BackroomsItem(BackroomsItem.Action.TOGGLE_GLASSES, new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> DRIED_BUD = ITEMS.register("dried_bud",
        () -> new BackroomsItem(BackroomsItem.Action.ENTER_GARDEN, new Item.Properties().stacksTo(16)));
    public static final RegistryObject<Item> PURE_BUD = ITEMS.register("pure_bud",
        () -> new BackroomsItem(BackroomsItem.Action.RETURN_FROM_GARDEN, new Item.Properties().stacksTo(16)));

    private ModItems() {}
}
