package com.captrojo.crwg.world.gen.feature;

import java.util.Random;

import com.github.bsideup.jabel.Desugar;

import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.gen.GenWorld;

import net.minecraft.block.Block;

@Desugar
public record Feature2x2FloorPlants(Block block, int half_rounds) implements Feature {
	@Override
	public boolean generate(final GenWorld gw, final Random rand, final BlockPos origin) {
		int rounds = Feature.getRounds(rand, this.half_rounds);
		for (int r = 0; r < rounds; r++) {
			BlockPos pos = Feature.randNearbyGndedPos(gw, rand, origin);
			if (gw.isAir(pos) && gw.canStay(pos, this.block)) {
				gw.setBlock(pos, this.block, rand.nextInt(15) + 1);
			}

		}
		return true;
	}
}
