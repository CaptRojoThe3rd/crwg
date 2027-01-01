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
	public BiomeVioletForest(BiomeInfo info, float temperature, float rainfall, boolean old_growth) {
		super(info, temperature, rainfall, old_growth);
	}

	@Override
	protected void initDecorators(long world_seed) {
		super.initDecorators(world_seed);
		DecoratorOptions optns = this.decorator.getOptions(null);

		optns.flowers = 2;

		optns.trees = 6;
	}

	@Override
	public Feature getTreeGen(GenWorld gw, Random rand, BlockPos pos) {
		return this.old_growth ? TreeGens.violet_big : TreeGens.violet_small;
	}

	@Override
	public Feature getFlowerGen(GenWorld gw, Random rand, BlockPos pos) {
		return FeatureGens.bush_purple;
	}
}
