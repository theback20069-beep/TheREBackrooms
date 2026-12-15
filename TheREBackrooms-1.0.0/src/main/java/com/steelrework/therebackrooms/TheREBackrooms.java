package com.steelrework.therebackrooms;

import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(TheREBackrooms.MOD_ID)
public final class TheREBackrooms {
    public static final String MOD_ID = "therebackrooms";
    public static final Logger LOGGER = LogUtils.getLogger();

    public TheREBackrooms(FMLJavaModLoadingContext context) {
        IEventBus modBus = context.getModEventBus();
        ModItems.ITEMS.register(modBus);
        ModEntities.ENTITY_TYPES.register(modBus);
        ModBlocks.BLOCKS.register(modBus);
        ModBlocks.ITEMS.register(modBus);
        LOGGER.info("TheREBackrooms loaded. by Даниял");
    }
}
