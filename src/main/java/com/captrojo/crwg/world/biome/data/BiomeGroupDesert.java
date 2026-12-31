package com.captrojo.crwg.world.biome.data;

import net.minecraft.world.biome.BiomeGenBase;

public class BiomeGroupDesert extends BiomeGroup {
	public BiomeGroupDesert(
		final BiomeGenBase plains, final BiomeGenBase mountain, final BiomeGenBase plateau
	) {
		super(plains, mountain, plateau);
	}

	@Override
	public BiomeGenBase getFromLandType(final LandType type) {
		switch (type) {
		default:
			return this.plains;
		case FOOTHILLS:
		case MOUNTAINS:
		case TALL_MOUNTAINS:
			return this.mountain;
		case PLATEAUS:
			return this.plateau;
		}
	}
}
