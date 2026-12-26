package com.captrojo.crwg.world.gen.feature;

import java.util.Random;

import com.github.bsideup.jabel.Desugar;

import com.captrojo.crwg.block.ModBlocks;
import com.captrojo.crwg.util.YVals;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.gen.GenWorld;

import net.minecraft.block.BlockDoublePlant;

@Desugar
public record FeatureCattail(BlockDoublePlant block, int half_rounds) implements Feature {
	public FeatureCattail(final int half_rounds) {
		this((BlockDoublePlant) ModBlocks.dplant_cattail, half_rounds);
	}

	@Override
	public boolean generate(final GenWorld gw, final Random rand, final BlockPos origin) {
		int rounds = Feature.getRounds(rand, this.half_rounds);
		for (int r = 0; r < rounds; r++) {
			BlockPos pos = origin.offset(
				rand.nextInt(8) - rand.nextInt(8), 0, rand.nextInt(8) - rand.nextInt(8)
			);
			gw.getPutGndHeight(pos);
			if (pos.y > (YVals.SEA_LVL_Y)) {
				continue;
			}
			if (gw.isAir(pos) && gw.canStay(pos, this.block)) {
				this.block.func_149889_c(gw.world(), pos.x, pos.y, pos.z, 0, gw.flags());
			}

		}
		return true;
	}
}
