package com.captrojo.crwg.util.block;

import com.github.bsideup.jabel.Desugar;

import net.minecraft.block.Block;

@Desugar
public record ConstBlockMeta(Block block, int meta) implements IBlockMeta {
	public ConstBlockMeta(final Block block) {
		this(block, 0);
	}

	public ConstBlockMeta(IBlockMeta ibm) {
		this(ibm.block(), ibm.meta());
	}
}
