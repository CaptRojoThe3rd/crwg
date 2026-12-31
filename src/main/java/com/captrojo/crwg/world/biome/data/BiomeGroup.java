package com.captrojo.crwg.world.biome.data;

import net.minecraft.world.biome.BiomeGenBase;

public class BiomeGroup {
	BiomeGenBase plains;
	BiomeGenBase mountain;
	BiomeGenBase plateau;

	public BiomeGroup(
		final BiomeGenBase plains, final BiomeGenBase mountain, final BiomeGenBase plateau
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
