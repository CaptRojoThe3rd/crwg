package com.captrojo.crwg.world.gen.feature;

import java.util.Random;

import com.github.bsideup.jabel.Desugar;

import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.gen.GenWorld;

import net.minecraft.block.Block;
import net.minecraft.block.BlockLeavesBase;

/* Some things, such as mushrooms, need additional placement checks. */
/* (Yes, I know mushrooms are fungi, not plants.) */
@Desugar
public record FeatureStupidPlants(Block block, int half_rounds) implements Feature {
	@Override
	public boolean generate(final GenWorld gw, final Random rand, final BlockPos origin) {
		int rounds = Feature.getRounds(rand, this.half_rounds);
		for (int r = 0; r < rounds; r++) {
			BlockPos pos = Feature.randNearbyGndedPos(gw, rand, origin);
			if (
				gw.isAir(pos)
				&& gw.canStay(pos, this.block)
				&& !(gw.getBlock(pos) instanceof BlockLeavesBase)
			) {
				gw.setBlock(pos, this.block);
			}

		}
		return true;
	}
}
