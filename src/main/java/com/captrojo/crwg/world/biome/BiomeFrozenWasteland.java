package com.captrojo.crwg.world.biome;

import com.captrojo.crwg.util.block.BlockMetas;
import com.captrojo.crwg.util.block.IBlockMeta;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.data.GenPillarData;

public class BiomeFrozenWasteland extends BiomeWasteland {
	public BiomeFrozenWasteland(final BiomeInfo info, final float temperature, final float rainfall) {
		super(info, temperature, rainfall);
	}

	@Override
	public IBlockMeta getTopBlock(final GenPillarData pdata) {
		return BlockMetas.snow;
	}

	@Override
	public IBlockMeta getFillerBlock(final GenPillarData pdata, final boolean low) {
		return BlockMetas.snow;
	}

	@Override
	public IBlockMeta getExtFillerBlock(final GenPillarData pdata, final IBlockMeta filler) {
		return BlockMetas.gravel;
	}
}
