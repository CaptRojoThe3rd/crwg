package com.captrojo.crwg.world.gen.feature;

import java.util.Random;

import com.github.bsideup.jabel.Desugar;

import com.captrojo.crwg.block.ModBlocks;
import com.captrojo.crwg.util.YVals;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.gen.GenWorld;

import net.minecraft.block.Block;

@Desugar
public record FeatureWaterlily(Block block, int half_rounds, boolean is_2x2) implements Feature {
	public FeatureWaterlily(final Block block) {
		this(block, 2, block == ModBlocks.small_waterlily);
	}

	@Override
	public boolean generate(final GenWorld gw, final Random rand, final BlockPos origin) {
		int rounds = Feature.getRounds(rand, this.half_rounds);
		for (int r = 0; r < rounds; r++) {
			BlockPos pos = Feature.randNearbyGndedPos(gw, rand, origin);
			pos.y = Math.max(pos.y, YVals.SEA_LVL_Y - 1);
			if (gw.isAir(pos) && gw.canPlaceAt(pos, this.block)) {
				gw.setBlock(pos, this.block, this.is_2x2 ? (rand.nextInt(15) + 1) : 0);
			}
		}
		return true;
	}
}
