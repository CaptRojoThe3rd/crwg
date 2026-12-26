package com.captrojo.crwg.util.block;

import javax.annotation.Nullable;

import com.captrojo.crwg.annotation.SetBlockFlags;
import com.captrojo.crwg.util.position.BlockPos;

import net.minecraft.block.Block;
import net.minecraft.world.World;

public class BlockReplacer {
	protected final BlockReplacement[] replacements;

	public BlockReplacer(final BlockReplacement... replacements) {
		this.replacements = replacements;
	}

	public boolean replaceAt(final World world, final BlockPos pos, final @SetBlockFlags int flags) {
		return this.replaceAt(world, pos.x, pos.y, pos.z, flags);
	}

	public boolean replaceAt(
		final World world, final int x, final int y, final int z, final @SetBlockFlags int flags
	) {
		IBlockMeta replacement = this.getFor(world, x, y, z);
		if (replacement == null) {
			return false;
		}
		replacement.place(world, x, y, z, flags);
		return true;
	}

	public @Nullable IBlockMeta getFor(final World world, final BlockPos pos) {
		return this.getFor(world, pos.x, pos.y, pos.z);
	}

	public @Nullable IBlockMeta getFor(final World world, final int x, final int y, final int z) {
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
