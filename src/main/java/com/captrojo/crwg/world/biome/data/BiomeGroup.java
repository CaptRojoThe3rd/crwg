package com.captrojo.crwg.world.biome.data;

import net.minecraft.world.biome.BiomeGenBase;

public class BiomeGroup {
	private BiomeGenBase plains;
	private BiomeGenBase mountain;
	private BiomeGenBase plateau;

	public BiomeGroup(
		BiomeGenBase plains,
		BiomeGenBase mountain,
		BiomeGenBase plateau
	) {
		this.plains = plains;
		this.mountain = mountain;
		this.plateau = plateau;
	}

	public BiomeGenBase getFromLandType(final LandType type) {
		switch (type) {
		default:
			return this.plains;
		case MOUNTAINS:
		case TALL_MOUNTAINS:
			return this.mountain;
		case PLATEAUS:
			return this.plateau;
		}
	}
}
