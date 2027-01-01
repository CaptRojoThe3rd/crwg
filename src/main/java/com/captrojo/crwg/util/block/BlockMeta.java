package com.captrojo.crwg.util.block;

import com.gtnewhorizon.gtnhlib.blockstate.core.BlockState;

import net.minecraft.block.Block;

/* GTNHLib provides a class like this, but I don't like its implementation. */
public class BlockMeta implements IBlockMeta {
	public Block block;
	public int meta;

	public BlockMeta() {
	}

	public BlockMeta(Block block) {
		this(block, 0);
	}

	public BlockMeta(Block block, int meta) {
		this.block = block;
		this.meta = meta;
	}

	public BlockMeta(BlockState block, int existing_meta) {
		this.block = block.getBlock();
		this.meta = block.getBlockMeta(existing_meta);
	}

	@Override
	public Block block() {
		return this.block;
	}

	@Override
	public int meta() {
		return this.meta;
	}

	@Override
	public boolean equals(Object o) {
		if (!(o instanceof BlockMeta that)) {
			return false;
		}
		return this.block == that.block && this.meta == that.meta;
	}
}
