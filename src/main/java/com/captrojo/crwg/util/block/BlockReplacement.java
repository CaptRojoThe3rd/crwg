package com.captrojo.crwg.util.block;

import net.minecraft.block.Block;

public class BlockReplacement {
	public final BlockMeta from;
	public final BlockMeta to;

	public BlockReplacement(final Block from, final Block to) {
		this(new BlockMeta(from), new BlockMeta(to));
	}

	public BlockReplacement(final BlockMeta from, final BlockMeta to) {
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
