package com.captrojo.crwg.world.biome;

import java.util.Random;

import com.captrojo.crwg.util.block.BlockMeta;
import com.captrojo.crwg.util.block.BlockMetas;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.data.GenVals;
import com.captrojo.crwg.world.gen.feature.FeatureGens;

import com.gtnewhorizon.gtnhlib.blockpos.BlockPos;

import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class BiomeDesert extends BiomeCRWGBase {
	static final WorldGenerator[] GRASS_GENS = {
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
	public BlockMeta getTopBlock(final World world, final Random rand, final GenVals vals) {
		return BlockMetas.sand;
	}

	@Override
	public BlockMeta getFillerBlock(
		final World world, final Random rand, final GenVals vals, final boolean low
	) {
		return BlockMetas.sand;
	}

	@Override
	public WorldGenerator getGrassGen(final World world, final Random rand, final BlockPos origin) {
		return GRASS_GENS[rand.nextInt(GRASS_GENS.length)];
	}

	@Override
	public WorldGenerator getBushGen(final World world, final Random rand, final BlockPos origin) {
		return FeatureGens.bush_dead;
	}
}
