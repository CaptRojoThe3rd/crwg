package com.captrojo.crwg.world.biome;

import java.util.Random;

import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.feature.FeatureGens;
import com.captrojo.crwg.world.gen.feature.tree.TreeGens;

public class BiomeOasis extends BiomeDesert {
	public BiomeOasis(final BiomeInfo info, final float temperature, final float rainfall) {
		super(info, temperature, rainfall);
		this.waterColorMultiplier = 0xa1fcf0;
		this.spawnableCreatureList.clear();
	}

	@Override
	protected void initDecorators(final long world_seed) {
		DecoratorOptions optns = new DecoratorOptions();

		optns.underwater_gravel = 0;
		optns.underwater_sand = 3;
		optns.underwater_clay = 1;

		optns.grass = 5;
		optns.grass_chance = 0.5F;

		optns.trees = 2;
		optns.tree_chance = 0.75F;

		optns.cacti = 5;

		this.decorator.setAllOptions(optns);
	}

	@Override
	public Feature getTreeGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return TreeGens.palm;
	}

	@Override
	public Feature getGrassGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		if (rand.nextBoolean()) {
			return super.getGrassGen(gw, rand, pos);
		}
		return (rand.nextInt(3) == 0) ? FeatureGens.dune_grass : FeatureGens.dune_short_grass;
	}
}
