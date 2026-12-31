package com.captrojo.crwg.block;

import com.captrojo.crwg.client.render.block.BlockRenderIDs;

import net.minecraft.block.material.Material;
import net.minecraftforge.common.EnumPlantType;

public class BlockFloorPlant extends BlockPlant
{
	public BlockFloorPlant(final String name)
	{
		this(name, Material.plants, EnumPlantType.Plains);
	}

	public BlockFloorPlant(final String name, final Material material, final EnumPlantType type)
	{
		super(name, material, type);
		this.setSize(1.0F, 0.03125F);
	}

	@Override
	public int getRenderType()
	{
		return BlockRenderIDs.FLOOR_PLANT.id;
	}
}
