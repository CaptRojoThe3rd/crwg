package com.captrojo.crwg.world.biome;

import java.util.Random;

import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.feature.FeatureGens;

public class BiomeRiver extends BiomeCRWGBase {
	private final boolean swampy;

	public BiomeRiver(
		final BiomeInfo info, final float temperature, final float rainfall, final boolean swampy
	) {
		super(info, temperature, rainfall);
		this.swampy = swampy;
		this.spawnableCreatureList.clear();
	}

	@Override
	protected void initDecorators(final long world_seed) {
		DecoratorOptions optns = new DecoratorOptions();
		if (this.swampy) {
			optns.waterlilies = 2;
		}
		this.decorator.setAllOptions(optns);
	}

	@Override
	public Feature getWaterlilyGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return rand.nextBoolean() ? FeatureGens.waterlily : FeatureGens.waterlily_small;
	}
}
