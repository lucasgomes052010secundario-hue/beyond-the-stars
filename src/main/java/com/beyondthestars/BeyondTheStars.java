package com.beyondthestars;

import com.beyondthestars.core.ModBlocks;
import com.beyondthestars.core.ModConfig;
import com.beyondthestars.core.ModCreativeTabs;
import com.beyondthestars.core.ModItems;
import com.beyondthestars.network.ModNetwork;
import com.mojang.logging.LogUtils;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig.Type;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(BeyondTheStars.MOD_ID)
public class BeyondTheStars {
    public static final String MOD_ID = "beyondthestars";
    public static final Logger LOGGER = LogUtils.getLogger();

    public BeyondTheStars() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTabs.CREATIVE_TABS.register(modEventBus);

        ModLoadingContext.get().registerConfig(Type.COMMON, ModConfig.COMMON_SPEC);
        modEventBus.addListener(this::onCommonSetup);

        LOGGER.info("Beyond The Stars core initialized (Forge 1.20.1).");
    }

    private void onCommonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(ModNetwork::register);
    }
}
