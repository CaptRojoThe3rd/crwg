package com.captrojo.crwg.world.biome.data;

public enum LandType {
	NULL("Null", 0.1F, 0.1F),

	DEEP_OCEAN("Deep Ocean", -0.7F, 0.3F),
	OCEAN("Ocean", -0.5F, 0.2F),
	SHALLOW_OCEAN("Shallow Ocean", -0.2F, 0.1F),
	BEACH("Beach", 0.0F, 0.05F),

	ISLAND("Island", 0.05F, 0.1F),
	ISLAND_HILLS("Island Hills", 0.15F, 0.175F),
	MUSHROOM_ISLAND("Mushroom Island", 0.05F, 0.1F),
	MUSHROOM_ISLAND_HILLS("Mushroom Island Hills", 0.15F, 0.175F),

	LOWLANDS("Lowlands", 0.05F, 0.075F),
	HILLS("Hills", 0.15F, 0.175F),
	HIGHLANDS("Highlands", 0.35F, 0.1F),

	MOUNTAINS("Mountains", 1.5F, 0.5F),
	PLATEAUS("Plateaus", 0.55F, 0.1F),
	FOOTHILLS("Foothills", 1.0F, 0.4F),
	EXTREME_HILLS("Extreme Hills", 0.6F, 0.3F),

	RIVER("River", -0.1F, 0.05F),
	LAKE("Lake", -0.2F, 0.05F),
	WETLANDS("Wetlands", 0.0F, 0.1F);

	public final String name;
	public final float base_height;
	public final float height_var;

	LandType(final String name, final float base_height, final float height_var) {
		this.name = name;
		this.base_height = base_height;
		this.height_var = height_var;
	}
}
