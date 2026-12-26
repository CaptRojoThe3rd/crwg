package com.captrojo.crwg.world.biome;

import java.util.Random;

import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.feature.FeatureGens;
import com.captrojo.crwg.world.gen.feature.tree.TreeGens;

public class BiomeVioletForest extends BiomeAbstractConiferous {
	public BiomeVioletForest(
		final BiomeInfo info, final float temperature, final float rainfall, final boolean old_growth
	) {
		super(info, temperature, rainfall, old_growth);
	}

	@Override
	protected void initDecorators(final long world_seed) {
		super.initDecorators(world_seed);
		DecoratorOptions optns = this.decorator.getOptions(null);

		optns.flowers = 2;

		optns.trees = 6;
	}

	@Override
	public Feature getTreeGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return this.old_growth ? TreeGens.violet_big : TreeGens.violet_small;
	}

	@Override
	public Feature getFlowerGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return FeatureGens.plant_purple_bush;
	}
}
