package com.captrojo.crwg.block;

import net.minecraft.block.Block;

import net.minecraftforge.common.EnumPlantType;

public class BlockDesertTallGrass extends BlockDoublePlantCRWG {
	public BlockDesertTallGrass(String name) {
		super(name, EnumPlantType.Desert, true);
	}

	@Override
	protected boolean canPlaceBlockOn(Block ground) {
		return BlockDesertGrass.isValidSoil(ground);
	}
}
