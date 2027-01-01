package com.captrojo.crwg.block;

import com.captrojo.crwg.world.biome.data.SoilType;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;

public class BlockDuneGrass extends BlockPlant {
	public BlockDuneGrass(String name) {
		super(name);
	}

	@Override
	protected boolean canPlaceBlockOn(Block ground) {
		return isValidSoil(ground);
	}

	static boolean isValidSoil(Block ground) {
		SoilType soil_type = ModSoilBlocks.getSoilTypeFromBlock(ground);
		if (soil_type != null) {
			return true;
		}
		return ground == Blocks.sand || ground == ModBlocks.orange_sand;
	}
}
