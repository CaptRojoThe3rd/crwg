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
import com.captrojo.crwg.world.gen.feature.tree.TreeGens;

public class BiomeBeach extends CRWGBiome {
	static final byte TYPE_STONE = 0;
	static final byte TYPE_GRAVEL = 1;
	static final byte TYPE_NORMAL = 2;
	static final byte TYPE_WARM = 3;
	static final byte TYPE_TROPICAL = 4;

	private final byte type;

	public BiomeBeach(
		final BiomeInfo info,
		final float temperature,
		final float rainfall,
		final byte type
	) {
		super(info, temperature, rainfall);
		this.type = type;
		this.spawnableCreatureList.clear();
	}

	@Override
	protected void initDecorators(final long world_seed) {
		DecoratorOptions optns = new DecoratorOptions();

		if (this.type == TYPE_TROPICAL) {
			optns.grass = 3;
			optns.trees = 1;
			optns.tree_chance = 0.75F;
		} else if (this.type == TYPE_WARM) {
			optns.grass = 1;
		} else {
			optns.grass = 0;
		}

		this.decorator.setAllOptions(optns);
	}

	@Override
	public IBlockMeta getTopBlock(final GenPillarData pdata) {
		if (this.type == TYPE_STONE) {
			return BlockMetas.stone;
		}
		if (this.type == TYPE_GRAVEL) {
			return BlockMetas.gravel;
		}
		return BlockMetas.sand;
	}

	@Override
	public IBlockMeta getFillerBlock(final GenPillarData pdata, final boolean low) {
		return this.getTopBlock(pdata);
	}

	@Override
	public Feature getTreeGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return TreeGens.palm;
	}

	@Override
	public Feature getGrassGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return (rand.nextInt(3) == 0) ? FeatureGens.dune_grass : FeatureGens.dune_short_grass;
	}
}
