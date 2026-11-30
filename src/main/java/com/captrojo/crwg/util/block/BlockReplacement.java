package com.captrojo.crwg.util.block;

import net.minecraft.block.Block;

public class BlockReplacement
{
	public final BlockMeta from;
	public final BlockMeta to;

	public BlockReplacement(Block from, Block to)
	{
		this(new BlockMeta(from), new BlockMeta(to));
	}

	public BlockReplacement(BlockMeta from, BlockMeta to)
	{
		this.from = from;
		this.to = to;
	}

	@Override
	public boolean equals(Object o)
	{
		if (!(o instanceof BlockReplacement that)) {
			return false;
		}
		return this.from.equals(that.from) && this.to.equals(that.to);
	}
}
