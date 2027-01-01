package com.captrojo.crwg.item;

import com.captrojo.crwg.annotation.BlockFace;
import com.captrojo.crwg.main.CRWG;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.GenWorldForExistingChunks;
import com.captrojo.crwg.world.gen.feature.tree.TreeGens;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

/**
 * Use this for whatever you are currently testing, it isn't meant to do any specific thing
 */
public class ItemDebug extends Item {
	public ItemDebug() {
		this.setUnlocalizedName("debug_item");
		this.setTextureName(CRWG.ident("debug_item"));
		this.setMaxStackSize(1);
	}

	@Override
	public boolean onItemUse(
		ItemStack stack,
		EntityPlayer player,
		World world,
		int x, int y, int z,
		@BlockFace int side,
		float hx, float hy, float hz
	) {
		if (world.isRemote) {
			return true;
		}
		GenWorld gw = new GenWorldForExistingChunks(world);
		BlockPos pos = new BlockPos(x, y + 1, z);
		TreeGens.cedar_big_b.generate(gw, world.rand, pos);
		return true;
	}
}
