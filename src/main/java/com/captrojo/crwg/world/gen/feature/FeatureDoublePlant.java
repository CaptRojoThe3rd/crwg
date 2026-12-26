package com.captrojo.crwg.world.gen.feature;

import java.util.Random;

import com.github.bsideup.jabel.Desugar;

import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.gen.GenWorld;

import net.minecraft.block.Block;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.init.Blocks;

@Desugar
public record FeatureDoublePlant(BlockDoublePlant block, int meta, int half_rounds) implements Feature {
	public FeatureDoublePlant(final Block block, int half_rounds) {
		this((BlockDoublePlant) block, 0, half_rounds);
	}

	public FeatureDoublePlant(final int meta, final int half_rounds) {
		this(Blocks.double_plant, meta, half_rounds);
	}

	@Override
	public boolean generate(final GenWorld gw, final Random rand, final BlockPos origin) {
		int rounds = Feature.getRounds(rand, this.half_rounds);
		for (int r = 0; r < rounds; r++) {
			BlockPos pos = origin.offset(
				rand.nextInt(8) - rand.nextInt(8), 0, rand.nextInt(8) - rand.nextInt(8)
			);
			gw.getPutGndHeight(pos);
			if (gw.isAir(pos) && gw.canStay(pos, this.block)) {
				this.block.func_149889_c(gw.world(), pos.x, pos.y, pos.z, this.meta, gw.flags());
			}

		}
		return true;
	}
}
