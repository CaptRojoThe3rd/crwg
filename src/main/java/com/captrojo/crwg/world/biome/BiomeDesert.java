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

public class BiomeDesert extends BiomeCRWGBase {
	static final Feature[] GRASS_GENS = {
		FeatureGens.short_grass_dry_a,
		FeatureGens.short_grass_dry_b,
		FeatureGens.short_grass_dry_c,
		FeatureGens.short_grass_dry_d
	};

	public BiomeDesert(final BiomeInfo info, final float temperature, final float rainfall) {
		super(info, temperature, rainfall);
		this.spawnableCreatureList.clear();
	}

	@Override
	protected void initDecorators(final long world_seed) {
		DecoratorOptions optns = new DecoratorOptions();

		optns.flowers = 0;
		optns.grass = 1;
		optns.grass_chance = 0.25F;
		optns.shrubs = 8;

		optns.reeds = 50;
		optns.cacti = 10;

		this.decorator.setAllOptions(optns);
	}

	@Override
	public IBlockMeta getTopBlock(final GenPillarData pdata) {
		return BlockMetas.sand;
	}

	@Override
	public IBlockMeta getFillerBlock(final GenPillarData pdata, final boolean low) {
		return BlockMetas.sand;
	}

	@Override
	public Feature getGrassGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return GRASS_GENS[rand.nextInt(GRASS_GENS.length)];
	}

	@Override
	public Feature getBushGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return FeatureGens.bush_dead;
	}
}
