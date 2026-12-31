package com.captrojo.crwg.block;

import com.captrojo.crwg.world.biome.data.SoilType;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;

import net.minecraftforge.common.EnumPlantType;

public class BlockDesertGrass extends BlockPlant {
	public BlockDesertGrass(final String name) {
		super(name, Material.plants, EnumPlantType.Desert);
	}

	@Override
	protected boolean canPlaceBlockOn(final Block ground) {
		return isValidSoil(ground);
	}

	static boolean isValidSoil(final Block ground) {
		SoilType soil_type = SoilBlocks.getSoilTypeFromBlock(ground);
		if (soil_type != null && soil_type.is_desert_like()) {
			return true;
		}
		return ground == Blocks.sand || ground == ModBlocks.orange_sand;
	}
}
