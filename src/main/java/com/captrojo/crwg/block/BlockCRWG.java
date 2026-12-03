package com.captrojo.crwg.block;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.util.ForgeDirection;

public class BlockCRWG extends Block {
	public int flammability = 0;
	public int fire_spread_speed = 0;

	public BlockCRWG(final String name, final Material material) {
		super(material);
		this.setBlockName(name);
	}

	public BlockCRWG setFlammable(final int fire_spread_speed, final int flammability) {
		this.flammability = flammability;
		this.fire_spread_speed = fire_spread_speed;
		return this;
	}

	public BlockCRWG setHarvestTool(final String tool_class, final int level) {
		this.setHarvestLevel(tool_class, level);
		return this;
	}

	@Override
	public int getFlammability(
		final IBlockAccess world, final int x, final int y, final int z, final ForgeDirection face
	) {
		return this.flammability;
	}

	@Override
	public int getFireSpreadSpeed(
		final IBlockAccess world, final int x, final int y, final int z, final ForgeDirection face
	) {
		return this.fire_spread_speed;
	}
}
