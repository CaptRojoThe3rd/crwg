package com.captrojo.crwg.util.block;

import net.minecraft.block.Block;
import net.minecraft.world.World;

/* GTNHLib provides a class like this, but I don't like its implementation. */
public class BlockMeta
{
	public Block block;
	public int meta;

	public BlockMeta()
	{
	}

	public BlockMeta(final Block block)
	{
		this(block, 0);
	}

	public BlockMeta(final Block block, final int meta)
	{
		this.block = block;
		this.meta = meta;
	}

	public boolean place(final World world, final int x, final int y, final int z, final int flags)
	{
		return world.setBlock(x, y, z, this.block, this.meta, flags);
	}

	public boolean equals(final Block block, final int meta)
	{
		return this.block == block && this.meta == meta;
	}

	@Override
	public boolean equals(final Object o)
	{
		if (!(o instanceof BlockMeta that)) {
			return false;
		}
		return this.block == that.block && this.meta == that.meta;
	}
}
