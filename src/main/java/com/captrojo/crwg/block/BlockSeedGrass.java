package com.captrojo.crwg.block;

import java.util.ArrayList;

import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

import net.minecraftforge.common.ForgeHooks;

public class BlockSeedGrass extends BlockPlant {
	public BlockSeedGrass(String name) {
		super(name);
	}

	@Override
	public ArrayList<ItemStack> getDrops(World world, int x, int y, int z, int meta, int fortune) {
		ArrayList<ItemStack> ret = new ArrayList<ItemStack>();
		if (world.rand.nextInt(8) != 0) {
			return ret;
		}
		ItemStack seed = ForgeHooks.getGrassSeed(world);
		if (seed != null) {
			ret.add(seed);
		}
		return ret;
	}
}
