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

public class BiomeDesertMountains extends BiomeCRWGBase {
	public BiomeDesertMountains(final BiomeInfo info, final float temperature, final float rainfall) {
		super(info, temperature, rainfall);
		this.spawnableCreatureList.clear();
	}

	@Override
	protected void initDecorators(final long world_seed) {
		DecoratorOptions optns = new DecoratorOptions();

		optns.grass = 1;
		optns.grass_chance = 0.1F;
		optns.flowers = 0;
		optns.shrubs = 1;

		optns.reeds = 3;
		optns.cacti = 0;

		this.decorator.setAllOptions(optns);
	}

	@Override
	public BlockMeta getTopBlock(final World world, final Random rand, final GenVals vals) {
		return BlockMetas.orange_sand;
	}

	@Override
	public BlockMeta getFillerBlock(
		final World world, final Random rand, final GenVals vals, final boolean low
	) {
		return BlockMetas.orange_sandstone;
	}

	@Override
	public WorldGenerator getGrassGen(final World world, final Random rand, final BlockPos origin) {
		return BiomeDesert.GRASS_GENS[rand.nextInt(BiomeDesert.GRASS_GENS.length)];
	}

	@Override
	public WorldGenerator getBushGen(final World world, final Random rand, final BlockPos origin) {
		return FeatureGens.bush_dead;
	}
}
