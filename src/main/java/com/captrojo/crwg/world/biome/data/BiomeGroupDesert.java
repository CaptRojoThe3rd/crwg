package com.captrojo.crwg.world.biome.data;

import net.minecraft.world.biome.BiomeGenBase;

public class BiomeGroupDesert extends BiomeGroup {
	public BiomeGroupDesert(BiomeGenBase plains, BiomeGenBase mountain, BiomeGenBase plateau) {
		super(plains, mountain, plateau);
	}

	@Override
	public BiomeGenBase getFromLandType(LandType type) {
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
