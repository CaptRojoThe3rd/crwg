package com.captrojo.crwg.world.gen;

import com.captrojo.crwg.event.VillageBlockPaletteEvent;
import com.captrojo.crwg.world.biome.CRWGBiome;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;

public class WorldGenEventHandler {
	public static final WorldGenEventHandler INSTANCE = new WorldGenEventHandler();

	@SubscribeEvent
	public void villageBlockPaletteEvent(final VillageBlockPaletteEvent event) {
		if (event.biome instanceof CRWGBiome crwgbiome) {
			crwgbiome.modifyVillageBlockPalette(event);
		}
	}
}
