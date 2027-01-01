package com.captrojo.crwg.world.biome;

import com.captrojo.crwg.util.block.BlockMetas;
import com.captrojo.crwg.util.block.IBlockMeta;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.data.GenPillarData;

public class BiomeWasteland extends CRWGBiome {
	public BiomeWasteland(BiomeInfo info, float temperature, float rainfall) {
		super(info, temperature, rainfall);
		this.spawnableCreatureList.clear();
	}

	@Override
	protected void initDecorators(long world_seed) {
		DecoratorOptions optns = new DecoratorOptions();

		optns.grass = 0;
		optns.flowers = 0;
		optns.reeds = 0;
		optns.wild_crops = 0;

		this.decorator.setAllOptions(optns);
	}

	@Override
	public IBlockMeta getTopBlock(GenPillarData pdata) {
		return BlockMetas.gravel;
	}

	@Override
	public IBlockMeta getFillerBlock(GenPillarData pdata, boolean low) {
		return BlockMetas.gravel;
	}
}
