package com.captrojo.crwg.util.block;

import javax.annotation.Nullable;

import com.captrojo.crwg.mixins.interfaces.WorldCRWG;
import com.captrojo.crwg.world.biome.data.SoilType;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class BlockReplacerForDirt extends BlockReplacer {
	public BlockReplacerForDirt(final BlockReplacement... replacements) {
		super(replacements);
	}

	@Override
	public @Nullable IBlockMeta getFor(final World world, final int x, final int y, final int z) {
		Block existing_block = world.getBlock(x, y, z);
		int existing_meta = world.getBlockMetadata(x, y, z);
		for (BlockReplacement replacement : this.replacements) {
			if (replacement.from.equals(existing_block, existing_meta)) {
				if (replacement.to.block() != Blocks.dirt) {
					return replacement.to;
				}
				WorldCRWG world_crwg = (WorldCRWG) world;
				SoilType st = world_crwg.crwg$getSoilType(x, z);
				return st.dirt();
			}
		}
		return null;
	}
}
