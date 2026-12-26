package com.captrojo.crwg.world.biome;

import com.captrojo.crwg.util.block.BlockMetas;
import com.captrojo.crwg.util.block.IBlockMeta;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.data.GenPillarData;

public class BiomeWasteland extends BiomeCRWGBase {
	public BiomeWasteland(final BiomeInfo info, final float temperature, final float rainfall) {
		super(info, temperature, rainfall);
		this.spawnableCreatureList.clear();
	}

	@Override
	protected void initDecorators(final long world_seed) {
		DecoratorOptions optns = new DecoratorOptions();

		optns.grass = 0;
		optns.flowers = 0;
		optns.reeds = 0;
		optns.pumpkins = 0;

		this.decorator.setAllOptions(optns);
	}

	@Override
	public IBlockMeta getTopBlock(final GenPillarData pdata) {
		return BlockMetas.gravel;
	}

	@Override
	public IBlockMeta getFillerBlock(final GenPillarData pdata, final boolean low) {
		return BlockMetas.gravel;
	}
}
