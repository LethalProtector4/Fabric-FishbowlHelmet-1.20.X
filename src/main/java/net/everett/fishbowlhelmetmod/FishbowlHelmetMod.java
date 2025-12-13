package net.everett.fishbowlhelmetmod;

import net.fabricmc.api.ModInitializer;

import net.everett.fishbowlhelmetmod.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FishbowlHelmetMod implements ModInitializer {

	public static final String MOD_ID = "fishbowlhelmetmod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.registerModItems();
	}
}