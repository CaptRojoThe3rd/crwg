package com.captrojo.crwg.world.biome;

import java.util.Random;

import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.feature.FeatureGens;
import com.captrojo.crwg.world.gen.feature.tree.TreeGens;

public class BiomeVibrantForest extends CRWGBiome {
	private FeatureGens.WeightedFeatureList grass_features;

	public BiomeVibrantForest(final BiomeInfo info, final float temperature, final float rainfall) {
		super(info, temperature, rainfall);
	}

	@Override
	protected void initDecorators(final long world_seed) {
		DecoratorOptions optns = new DecoratorOptions();

		optns.trees = 8;

		this.decorator.setAllOptions(optns);

		this.grass_features = new FeatureGens.WeightedFeatureList(
			new FeatureGens.WeightedFeature(2, FeatureGens.short_grass),
			new FeatureGens.WeightedFeature(4, FeatureGens.grass),
			new FeatureGens.WeightedFeature(1, FeatureGens.damp_short_grass),
			new FeatureGens.WeightedFeature(2, FeatureGens.damp_grass),
			new FeatureGens.WeightedFeature(1, FeatureGens.clover_large),
			new FeatureGens.WeightedFeature(2, FeatureGens.clover)
		);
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

	@Override
	public Feature getGrassGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return this.grass_features.getRandomFeature(rand);
	}
}
