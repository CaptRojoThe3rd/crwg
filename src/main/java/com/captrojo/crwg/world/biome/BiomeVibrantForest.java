package com.captrojo.crwg.world.biome;

import java.util.Random;

import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.feature.tree.TreeGens;

public class BiomeVibrantForest extends BiomeCRWGBase {
	public BiomeVibrantForest(final BiomeInfo info, final float temperature, final float rainfall) {
		super(info, temperature, rainfall);
	}

	@Override
	protected void initDecorators(final long world_seed) {
		DecoratorOptions optns = new DecoratorOptions();

		optns.trees = 8;

		this.decorator.setAllOptions(optns);
	}

	@Override
	public Feature getTreeGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		if (rand.nextInt(7) == 0) {
			int s = gw.getSubspeciesVal(pos) & 3;
			switch (s) {
			case 0:
				return TreeGens.spruce;
			case 1:
				return TreeGens.pine_small;
			case 2:
				return TreeGens.cedar_small;
			case 3:
				return TreeGens.tamarack_tiny;
			}
		}

		if (rand.nextInt(5) == 0) {
			return TreeGens.birch;
		}

		return rand.nextBoolean() ? TreeGens.oak_big : TreeGens.oak;
	}
}
