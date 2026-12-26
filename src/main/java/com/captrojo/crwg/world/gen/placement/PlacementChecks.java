package com.captrojo.crwg.world.gen.placement;

import com.captrojo.crwg.block.ModBlocks;
import com.captrojo.crwg.util.block.BlockChecks;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.gen.GenWorld;

import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

import net.minecraftforge.common.IPlantable;
import net.minecraftforge.common.util.ForgeDirection;

public abstract class PlacementChecks {
	public static boolean isValidSoil(final World world, final int x, final int y, final int z) {
		Block block = world.getBlock(x, y, z);
		return BlockChecks.isAnyDirt(block) || BlockChecks.isGrass(block);
	}

	public static boolean isValidSoilFor(
		final World world,
		final int x, final int y, final int z,
		final ForgeDirection dir,
		final IPlantable plant
	) {
		return world.getBlock(x, y, z).canSustainPlant(world, x, y, z, dir, plant);
	}

	public static boolean isValidSoilFor(final GenWorld gw, final BlockPos pos, final IPlantable plant) {
		return isValidSoilFor(gw.world(), pos.x, pos.y, pos.z, ForgeDirection.UP, plant);
	}

	public static boolean isReplaceableByLeaves(final GenWorld gw, final BlockPos pos) {
		return isReplaceableByLeaves(gw.getBlock(pos));
	}

	public static boolean isReplaceableByLeaves(
		final World world, final int x, final int y, final int z
	) {
		return isReplaceableByLeaves(world.getBlock(x, y, z));
	}

	public static boolean isReplaceableByLeaves(final Block block) {
		Material mat = block.getMaterial();
		if (mat == Material.air || mat == Material.leaves) {
			return true;
		}
		if (block instanceof BlockBush && !(block instanceof BlockDoublePlant)) {
			return true;
		}
		if (block == ModBlocks.small_waterlily || block == Blocks.waterlily) {
			return true;
		}
		return false;
	}
}
