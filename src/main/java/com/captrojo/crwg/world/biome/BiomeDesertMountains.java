package com.captrojo.crwg.world.biome;

import java.util.Random;

import com.captrojo.crwg.util.block.BlockMetas;
import com.captrojo.crwg.util.block.IBlockMeta;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.data.GenPillarData;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.feature.FeatureGens;

public class BiomeDesertMountains extends CRWGBiome {
	public BiomeDesertMountains(BiomeInfo info, float temperature, float rainfall) {
		super(info, temperature, rainfall);
		this.spawnableCreatureList.clear();
	}

	@Override
	protected void initDecorators(long world_seed) {
		DecoratorOptions optns = new DecoratorOptions();

		optns.grass = 2;
		optns.grass_chance = 0.1F;
		optns.flowers = 0;
		optns.shrubs = 3;

		optns.reeds = 3;
		optns.cacti = 0;

		this.decorator.setAllOptions(optns);
	}

	@Override
	public IBlockMeta getTopBlock(GenPillarData pdata) {
		return BlockMetas.orange_sand;
	}

	@Override
	public IBlockMeta getFillerBlock(GenPillarData pdata, boolean low) {
		return BlockMetas.orange_sandstone;
	}

	@Override
	public Feature getGrassGen(GenWorld gw, Random rand, BlockPos pos) {
		return rand.nextBoolean() ? FeatureGens.dry_short_grass : FeatureGens.dry_grass;
	}

	@Override
	public Feature getBushGen(GenWorld gw, Random rand, BlockPos pos) {
		return FeatureGens.bush_dead;
	}
}
