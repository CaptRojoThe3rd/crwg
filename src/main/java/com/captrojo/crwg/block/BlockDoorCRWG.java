package com.captrojo.crwg.block;

import java.util.Random;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.material.Material;
import net.minecraft.item.Item;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class BlockDoorCRWG extends BlockDoor {
	public int flammability = 0;
	public int fire_spread_speed = 0;

	public BlockDoorCRWG(final String name, final Material material) {
		super(material);
		this.setBlockName(name);

		if (material == Material.wood) {
			this.flammability = 5;
			this.fire_spread_speed = 20;
		}
	}

	@Override
	@SideOnly(Side.CLIENT)
	public Item getItem(final World world, final int x, final int y, final int z) {
		return Item.getItemFromBlock(this);
	}

	@Override
	@SideOnly(Side.CLIENT)
	public String getItemIconName() {
		return this.textureName;
	}

	@Override
	public Item getItemDropped(final int meta, final Random random, final int fortune) {
		return Item.getItemFromBlock(this);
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
