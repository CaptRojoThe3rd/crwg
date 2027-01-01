package com.captrojo.crwg.world.biome;

import com.captrojo.crwg.util.block.BlockMetas;
import com.captrojo.crwg.util.block.IBlockMeta;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.data.GenPillarData;

public class BiomeFrozenWasteland extends BiomeWasteland {
	public BiomeFrozenWasteland(BiomeInfo info, float temperature, float rainfall) {
		super(info, temperature, rainfall);
	}

	@Override
	public IBlockMeta getTopBlock(GenPillarData pdata) {
		return BlockMetas.snow;
	}

	@Override
	public IBlockMeta getFillerBlock(GenPillarData pdata, boolean low) {
		return BlockMetas.snow;
	}

	@Override
	public IBlockMeta getExtFillerBlock(GenPillarData pdata, IBlockMeta filler) {
		return BlockMetas.gravel;
	}
}
