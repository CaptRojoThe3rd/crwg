package com.captrojo.crwg.world.biome;

import java.util.Random;

import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.feature.tree.TreeGens;

public class BiomeCedarForest extends BiomeAbstractConiferous {
	public BiomeCedarForest(BiomeInfo info, float temperature, float rainfall, boolean old_growth) {
		super(info, temperature, rainfall, old_growth);
	}

	@Override
	public Feature getTreeGen(GenWorld gw, Random rand, BlockPos pos) {
		if (this.old_growth && rand.nextBoolean()) {
			return rand.nextBoolean() ? TreeGens.cedar_big_a : TreeGens.cedar_big_b;
		}
		return TreeGens.cedar_small;
	}
}
