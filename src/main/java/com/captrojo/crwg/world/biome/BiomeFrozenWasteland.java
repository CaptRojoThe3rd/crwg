package com.captrojo.crwg.world.biome;

import java.util.Random;

import com.captrojo.crwg.util.block.BlockMeta;
import com.captrojo.crwg.util.block.BlockMetas;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.data.GenVals;

import net.minecraft.world.World;

public class BiomeFrozenWasteland extends BiomeWasteland {
	public BiomeFrozenWasteland(final BiomeInfo info, final float temperature, final float rainfall) {
		super(info, temperature, rainfall);
	}

	@Override
	public BlockMeta getTopBlock(
		final World world, final Random rand, final GenVals vals
	) {
		return BlockMetas.snow;
	}

	@Override
	public BlockMeta getFillerBlock(
		final World world, final Random rand, final GenVals vals, final boolean low
	) {
		return BlockMetas.snow;
	}

	@Override
	public BlockMeta getExtFillerBlock(
		final World world, final Random rand, final GenVals vals, final BlockMeta filler
	) {
		return BlockMetas.gravel;
	}
}
