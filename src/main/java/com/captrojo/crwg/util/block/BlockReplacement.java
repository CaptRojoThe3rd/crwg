package com.captrojo.crwg.util.block;

import net.minecraft.block.Block;

public class BlockReplacement {
	public final IBlockMeta from;
	public final IBlockMeta to;

	public BlockReplacement(final Block from, final Block to) {
		this(new ConstBlockMeta(from), new ConstBlockMeta(to));
	}

	public BlockReplacement(final IBlockMeta from, final IBlockMeta to) {
		this.from = from;
		this.to = to;
	}

	@Override
	public boolean equals(final Object o) {
		if (!(o instanceof BlockReplacement that)) {
			return false;
		}
		return this.from.equals(that.from) && this.to.equals(that.to);
	}
}
