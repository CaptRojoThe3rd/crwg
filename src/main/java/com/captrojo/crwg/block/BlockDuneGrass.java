package com.captrojo.crwg.block;

import com.captrojo.crwg.world.biome.data.SoilType;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;

public class BlockDuneGrass extends BlockPlant {
	public BlockDuneGrass(final String name) {
		super(name);
	}

	@Override
	protected boolean canPlaceBlockOn(final Block ground) {
		return isValidSoil(ground);
	}

	static boolean isValidSoil(final Block ground) {
		SoilType soil_type = SoilBlocks.getSoilTypeFromBlock(ground);
		if (soil_type != null) {
			return true;
		}
		return ground == Blocks.sand || ground == ModBlocks.orange_sand;
	}
}
