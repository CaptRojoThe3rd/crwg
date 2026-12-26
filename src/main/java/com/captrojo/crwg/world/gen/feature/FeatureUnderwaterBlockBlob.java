package com.captrojo.crwg.world.gen.feature;

import java.util.Random;

import com.github.bsideup.jabel.Desugar;

import com.captrojo.crwg.util.block.BlockChecks;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.gen.GenWorld;

import net.minecraft.block.Block;
import net.minecraft.block.BlockGrass;
import net.minecraft.init.Blocks;

@Desugar
public record FeatureUnderwaterBlockBlob(Block block, int size, boolean replace_grass) implements Feature {
	private boolean isValidBlock(final Block block) {
		if (BlockChecks.isAnyDirt(block)) {
			return true;
		}
		return this.replace_grass ? (block instanceof BlockGrass) : (block == Blocks.clay);
	}

	@Override
	public boolean generate(final GenWorld gw, final Random rand, final BlockPos origin) {
		if (!gw.isWater(origin)) {
			return false;
		}
		int size = rand.nextInt(this.size - 2) + 2;
		int size_squared = size * size;
		for (BlockPos p : BlockPos.getAllInBox(
			origin.offset(-size, 0, -size), origin.offset(size, 0, size)
		)) {
			if (p.distanceSquared(origin) > size_squared) {
				continue;
			}
			Block block = gw.getBlock(p);
			if (this.isValidBlock(block)) {
				gw.setBlock(p, this.block);
			}
		}
		return true;
	}
}
