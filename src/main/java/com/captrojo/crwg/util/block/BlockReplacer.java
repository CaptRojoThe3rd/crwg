package com.captrojo.crwg.util.block;

import javax.annotation.Nullable;

import com.captrojo.crwg.annotation.SetBlockFlags;
import com.captrojo.crwg.util.position.BlockPos;

import net.minecraft.block.Block;
import net.minecraft.world.World;

public class BlockReplacer {
	protected final BlockReplacement[] replacements;

	public BlockReplacer(BlockReplacement... replacements) {
		this.replacements = replacements;
	}

	public boolean replaceAt(World world, BlockPos pos, @SetBlockFlags int flags) {
		return this.replaceAt(world, pos.x, pos.y, pos.z, flags);
	}

	public boolean replaceAt(World world, int x, int y, int z, @SetBlockFlags int flags) {
		IBlockMeta replacement = this.getFor(world, x, y, z);
		if (replacement == null) {
			return false;
		}
		replacement.place(world, x, y, z, flags);
		return true;
	}

	public @Nullable IBlockMeta getFor(World world, BlockPos pos) {
		return this.getFor(world, pos.x, pos.y, pos.z);
	}

	public @Nullable IBlockMeta getFor(World world, int x, int y, int z) {
		Block existing_block = world.getBlock(x, y, z);
		int existing_meta = world.getBlockMetadata(x, y, z);
		for (BlockReplacement replacement : this.replacements) {
			if (replacement.from.equals(existing_block, existing_meta)) {
				return replacement.to;
			}
		}
		return null;
	}
}
