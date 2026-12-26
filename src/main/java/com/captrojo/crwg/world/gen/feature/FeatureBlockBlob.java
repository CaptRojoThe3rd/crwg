package com.captrojo.crwg.world.gen.feature;

import java.util.Random;

import com.github.bsideup.jabel.Desugar;

import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.gen.GenWorld;

import net.minecraft.block.Block;

@Desugar
public record FeatureBlockBlob(Block block) implements Feature {
	@Override
	public boolean generate(final GenWorld gw, final Random rand, BlockPos origin) {
		for (int l = 0; l < 3; l++) {
			int xs = rand.nextInt(2);
			int ys = rand.nextInt(2);
			int zs = rand.nextInt(2);
			float avg_d = (float) (xs + ys + zs) * 0.333F + 0.5F;

			for (BlockPos pos : BlockPos.getAllInBox(
				origin.offset(-xs, -ys, -zs), origin.offset(xs, ys, zs)
			)) {
				if (pos.distanceSquared(origin) < avg_d * avg_d) {
					gw.setBlock(pos, this.block);
				}
			}

			origin.go(rand.nextInt(2) - 1, -rand.nextInt(2), rand.nextInt(2) - 1);
		}
		return true;
	}
}
