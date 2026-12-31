package com.captrojo.crwg.world.biome.data;

import javax.annotation.Nullable;

import com.captrojo.crwg.block.BlockDirtCRWG;

import net.minecraft.block.Block;
import net.minecraft.block.BlockFarmland;
import net.minecraft.block.BlockGrass;
import net.minecraft.block.BlockMycelium;
import net.minecraft.init.Blocks;

public enum SoilIdx {
	DIRT,
	COARSE_DIRT,
	GRASS,
	MYCELIUM,
	PODZOL,
	FARMLAND;

	public static @Nullable SoilIdx getFromBlock(final Block block, final int meta) {
		if (block == Blocks.dirt) {
			if (meta == 1) {
				return COARSE_DIRT;
			} else if (meta == 2) {
				return PODZOL;
			}
			return DIRT;
		} else if (block instanceof BlockGrass) {
			return GRASS;
		} else if (block instanceof BlockMycelium) {
			return MYCELIUM;
		} else if (block instanceof BlockFarmland) {
			return FARMLAND;
		} else if (block instanceof BlockDirtCRWG dirt) {
			return dirt.is_coarse ? COARSE_DIRT : DIRT;
		}
		return null;
	}
}
