package com.captrojo.crwg.world.biome;

import java.util.Random;

import com.captrojo.crwg.util.block.BlockMeta;
import com.captrojo.crwg.util.block.BlockMetas;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.data.GenVals;

import net.minecraft.world.World;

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
	public BlockMeta getTopBlock(final World world, final Random rand, final GenVals vals) {
		return BlockMetas.gravel;
	}

	@Override
	public BlockMeta getFillerBlock(
		final World world, final Random rand, final GenVals vals, final boolean low
	) {
		return BlockMetas.gravel;
	}
}
