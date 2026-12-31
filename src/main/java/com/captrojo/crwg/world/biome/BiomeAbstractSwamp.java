package com.captrojo.crwg.world.biome;

import java.util.Random;

import javax.annotation.Nullable;

import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.data.ScatteredFeatures;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.feature.FeatureGens;

public class BiomeAbstractSwamp extends CRWGBiome {
	private FeatureGens.WeightedFeatureList grass_features;

	public BiomeAbstractSwamp(final BiomeInfo info, final float temperature, final float rainfall) {
		super(info, temperature, rainfall);
		this.waterColorMultiplier = 0xcbfc7b;
	}

	@Override
	protected void initDecorators(final long world_seed) {
		DecoratorOptions optns = new DecoratorOptions();

		optns.underwater_gravel = 0;
		optns.underwater_sand = 0;
		optns.underwater_clay = 2;

		optns.trees = 2;

		optns.grass = 5;
		optns.cattails = 15;
		optns.flowers = 1;
		optns.shrubs = 1;

		optns.waterlilies = 45;
		optns.waterlily_chance = 0.75F;
		optns.mushrooms = 8;
		optns.reeds = 10;

		this.decorator.setAllOptions(optns);

		this.grass_features = new FeatureGens.WeightedFeatureList(
			new FeatureGens.WeightedFeature(2, FeatureGens.short_grass),
			new FeatureGens.WeightedFeature(8, FeatureGens.grass),
			new FeatureGens.WeightedFeature(4, FeatureGens.damp_short_grass),
			new FeatureGens.WeightedFeature(16, FeatureGens.damp_grass)
		);
	}

	@Override
	public Feature getGrassGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return this.grass_features.getRandomFeature(rand);
	}

	@Override
	public Feature getWaterlilyGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		if (rand.nextInt(5) >= 3) {
			return FeatureGens.waterlily;
		}
		return FeatureGens.waterlily_small;
	}

	@Override
	public @Nullable ScatteredFeatures getScatteredFeature() {
		return ScatteredFeatures.WITCH_HUT;
	}
}
