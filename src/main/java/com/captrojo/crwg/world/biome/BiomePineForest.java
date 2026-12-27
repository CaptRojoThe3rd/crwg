package com.captrojo.crwg.world.biome;

import java.util.Random;

import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.feature.tree.TreeGens;

public class BiomePineForest extends BiomeAbstractConiferous {
	public BiomePineForest(
		final BiomeInfo info, final float temperature, final float rainfall, final boolean old_growth
	) {
		super(info, temperature, rainfall, old_growth);
	}

	@Override
	public Feature getTreeGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		if (this.old_growth && rand.nextBoolean()) {
			return rand.nextBoolean() ? TreeGens.pine_big_a : TreeGens.pine_big_b;
		}
		if (rand.nextBoolean()) {
			return TreeGens.pine_med;
		}
		return TreeGens.pine_small;
	}
}
