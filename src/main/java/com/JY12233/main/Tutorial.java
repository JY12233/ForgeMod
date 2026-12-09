package com.JY12233.main;

import com.JY12233.main.init.ModBlocks;
import com.JY12233.main.init.ModCreativeModeTabs;
import com.JY12233.main.init.ModItems;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod("tutorial")
public class Tutorial {

	public static final String MODID = "tutorial";
	private static final Logger LOGGER = LogManager.getLogger();

	public Tutorial() {
		IEventBus modEventBus =
			FMLJavaModLoadingContext.get().getModEventBus();

		//region ModEventBus
		ModBlocks.register(modEventBus);
		ModItems.register(modEventBus);
		ModCreativeModeTabs.register(modEventBus);
		//end region

		modEventBus.addListener(this::setup);
		MinecraftForge.EVENT_BUS.register(this);
	}

	private void setup(final FMLCommonSetupEvent event) {
		LOGGER.info("Hello from Modern Forge!");
	}
}
