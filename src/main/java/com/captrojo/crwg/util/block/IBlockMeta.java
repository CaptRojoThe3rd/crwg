package com.captrojo.crwg.util.block;

import com.captrojo.crwg.annotation.SetBlockFlags;

import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public interface IBlockMeta {
	Block block();

	int meta();

	default boolean place(
		final World world, final int x, final int y, final int z, final @SetBlockFlags int flags
	) {
		return world.setBlock(x, y, z, this.block(), this.meta(), flags);
	}

	default ItemStack createItemStack(int count) {
		return new ItemStack(this.block(), count, this.meta());
	}

	default boolean equals(final Block block, final int meta) {
		return this.block() == block && this.meta() == meta;
	}
}
