package com.steelrework.therebackrooms;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, TheREBackrooms.MOD_ID);
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, TheREBackrooms.MOD_ID);
    public static final RegistryObject<Block> UNMARKED_DOOR = BLOCKS.register("unmarked_door",
            () -> new BackroomsPortalBlock(BlockBehaviour.Properties.of().strength(3.0F).sound(SoundType.WOOD).noOcclusion()));
    public static final RegistryObject<Item> UNMARKED_DOOR_ITEM = ITEMS.register("unmarked_door",
            () -> new BlockItem(UNMARKED_DOOR.get(), new Item.Properties()));
    private ModBlocks() {}
}
