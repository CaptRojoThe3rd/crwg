package com.captrojo.crwg.world.biome.data;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

public enum LandType {
	NULL("Null", 0.1F, 0.1F, 0.0F, 0.0F),

	DEEP_OCEAN("Deep Ocean", -0.7F, 0.1F, 0.0F, 0.0F),
	OCEAN("Ocean", -0.5F, 0.075F, 0.0F, 0.0F),
	SHALLOW_OCEAN("Shallow Ocean", -0.3F, 0.05F, 0.0F, 0.0F),

	BEACH("Beach", 0.0F, 0.05F, 0.0F, 0.0F),
	BEACH_CLIFFS("Beach Cliffs", 0.25F, 0.05F, 0.0F, 0.0F),

	ISLAND("Island", 0.05F, 0.1F, 0.0F, 0.0F),
	ISLAND_HILLS("Island Hills", 0.15F, 0.175F, 0.0F, 0.0F),
	MUSHROOM_ISLAND("Mushroom Island", 0.05F, 0.1F, 0.0F, 0.0F),
	MUSHROOM_ISLAND_HILLS("Mushroom Island Hills", 0.15F, 0.175F, 0.0F, 0.0F),

	LOWLANDS("Lowlands", 0.05F, 0.075F, 0.0F, 0.0F),
	HILLS("Hills", 0.1F, 0.1F, 0.1F, 0.3F),
	HILL_BUMP("Hill Bump", 0.1F, 0.2F, 0.15F, 0.3F),
	HIGHLANDS("Highlands", 0.35F, 0.1F, 0.0F, 0.0F),

	MOUNTAINS("Mountains", 1.2F, 0.3F, 1.0F, 0.0F),
	TALL_MOUNTAINS("Tall Mountains", 1.6F, 0.35F, 2.0F, 0.0F),
	PLATEAUS("Plateaus", 0.7F, 0.1F, 0.0F, 0.0F),
	FOOTHILLS("Foothills", 0.6F, 0.25F, 0.5F, 0.0F),
	EXTREME_HILLS("Extreme Hills", 0.6F, 0.2F, 0.0F, 0.0F),

	RIVER("River", -0.15F, 0.05F, 0.0F, 0.0F),
	LAKE("Lake", -0.275F, 0.05F, 0.0F, 0.0F),
	WETLANDS("Wetlands", 0.01F, 0.15F, 0.0F, 0.0F);

	public final String name;
	public final float base_height;
	public final float height_var;
	public final float pv_factor;
	public final float sbwf_factor;

	LandType(
		final String name,
		final float base_height,
		final float height_var,
		final float pv_factor,
		final float sbwf_factor
	) {
		this.name = name;
		this.base_height = base_height;
		this.height_var = height_var * 0.5F;
		this.pv_factor = pv_factor;
		this.sbwf_factor = sbwf_factor;
	}

	@SideOnly(Side.CLIENT)
	public String getLocalizedName() {
		/* TODO: implement */
		return this.name;
	}

	public static LandType next(final LandType type) {
		int o = type.ordinal() + 1;
		return values()[(o >= values().length) ? 1 : o];
	}
}
