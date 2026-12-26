package com.captrojo.crwg.world.biome;

import java.util.Random;

import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.feature.FeatureGens;

public class BiomeAbstractSwamp extends BiomeCRWGBase {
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
	}

	@Override
	public Feature getWaterlilyGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		if (rand.nextInt(5) >= 3) {
			return FeatureGens.waterlily;
		}
		return FeatureGens.waterlily_small;
	}
}
