package com.captrojo.crwg.world.gen.feature;

import java.util.Random;

import com.github.bsideup.jabel.Desugar;

import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.gen.GenWorld;

import net.minecraft.block.Block;

@Desugar
public record FeatureStackablePlant(Block block, int half_rounds, int max_height) implements Feature {
	@Override
	public boolean generate(final GenWorld gw, final Random rand, final BlockPos origin) {
		int rounds = Feature.getRounds(rand, this.half_rounds);
		for (int r = 0; r < rounds; r++) {
			BlockPos pos = Feature.randNearbyGndedPos(gw, rand, origin);
			if (gw.isAir(pos) && gw.canStay(pos, this.block)) {
				for (int h = 0; h < rand.nextInt(this.max_height) + 1; h++, pos.y++) {
					gw.setBlock(pos, this.block);
				}
			}

		}
		return true;
	}
}
