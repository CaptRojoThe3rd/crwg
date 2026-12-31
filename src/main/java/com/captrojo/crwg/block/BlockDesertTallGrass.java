package com.captrojo.crwg.block;

import net.minecraft.block.Block;

import net.minecraftforge.common.EnumPlantType;

public class BlockDesertTallGrass extends BlockDoublePlantCRWG {
	public BlockDesertTallGrass(final String name) {
		super(name, EnumPlantType.Desert, true);
	}

	@Override
	protected boolean canPlaceBlockOn(final Block ground) {
		return BlockDesertGrass.isValidSoil(ground);
	}
}
