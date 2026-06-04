package com.avnior.avniors_simple_tech;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Init implements ModInitializer {
	public static final String MOD_ID = "avniors_simple_tech";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Avnior's Simple Tech ({}) has been initialized!", MOD_ID);
		ModItems.initialize();
	}
}