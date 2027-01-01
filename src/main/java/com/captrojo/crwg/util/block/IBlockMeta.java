package com.captrojo.crwg.util.block;

import com.captrojo.crwg.annotation.SetBlockFlags;

import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public interface IBlockMeta {
	Block block();

	int meta();

	default boolean place(World world, int x, int y, int z, @SetBlockFlags int flags) {
		return world.setBlock(x, y, z, this.block(), this.meta(), flags);
	}

	default ItemStack createItemStack(int count) {
		return new ItemStack(this.block(), count, this.meta());
	}

	default boolean equals(Block block, int meta) {
		return this.block() == block && this.meta() == meta;
	}
}
