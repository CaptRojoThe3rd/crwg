package com.captrojo.crwg.client.render.block;

import cpw.mods.fml.client.registry.RenderingRegistry;

public enum BlockRenderIDs {
	DOUBLE_PLANT,
	GRASS_BLOCK,
	FLOOR_PLANT,
	FLOOR_PLANT_2X2,
	PLANT,
	SNOWED_PLANT,
	SOIL_CAULDRON;

	public final int id;

	BlockRenderIDs() {
		this.id = RenderingRegistry.getNextAvailableRenderId();
	}
}
