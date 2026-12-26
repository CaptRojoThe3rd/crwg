package com.captrojo.crwg.world.gen.feature;

import java.util.Random;

import com.github.bsideup.jabel.Desugar;

import com.captrojo.crwg.util.block.ConstBlockMeta;
import com.captrojo.crwg.util.block.IBlockMeta;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.gen.GenWorld;

import net.minecraft.block.Block;

@Desugar
public record FeaturePlants(IBlockMeta block, int half_rounds) implements Feature {
	public FeaturePlants(final Block block, final int half_rounds) {
		this(new ConstBlockMeta(block), half_rounds);
	}

	@Override
	public boolean generate(final GenWorld gw, final Random rand, final BlockPos origin) {
		int rounds = Feature.getRounds(rand, this.half_rounds);
		for (int r = 0; r < rounds; r++) {
			BlockPos pos = Feature.randNearbyGndedPos(gw, rand, origin);
			if (gw.isAir(pos) && gw.canStay(pos, this.block)) {
				gw.setBlock(pos, this.block);
			}

		}
		return true;
	}
}
