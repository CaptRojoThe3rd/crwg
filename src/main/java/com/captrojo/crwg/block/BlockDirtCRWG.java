package com.captrojo.crwg.block;

import com.captrojo.crwg.block.data.SoilBlock;
import com.captrojo.crwg.world.biome.data.SoilType;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.world.IBlockAccess;

import net.minecraftforge.common.IPlantable;
import net.minecraftforge.common.util.ForgeDirection;

public class BlockDirtCRWG extends BlockCRWG implements SoilBlock {
	private final SoilType soil_type;
	public final boolean is_coarse;

	public BlockDirtCRWG(
		final String name, final Material material, final SoilType soil_type, final boolean is_coarse
	) {
		super(name, material);
		this.soil_type = soil_type;
		this.is_coarse = is_coarse;
		this.setHarvestTool("shovel", 0);
		this.setStepSound(Block.soundTypeGravel);
	}

	@Override
	public boolean canSustainPlant(
		final IBlockAccess world,
		final int x, final int y, final int z,
		final ForgeDirection direction,
		final IPlantable plantable
	) {
		switch (plantable.getPlantType(world, x, y, z)) {
		case Plains:
			return true;
		case Beach:
			boolean hasWater = (world.getBlock(x - 1, y, z).getMaterial() == Material.water
				|| world.getBlock(x + 1, y, z).getMaterial() == Material.water
				|| world.getBlock(x, y, z - 1).getMaterial() == Material.water
				|| world.getBlock(x, y, z + 1).getMaterial() == Material.water);
			return hasWater;
		default:
			return super.canSustainPlant(world, x, y, z, direction, plantable);
		}
	}

	@Override
	public SoilType getSoilType() {
		return this.soil_type;
	}
}
