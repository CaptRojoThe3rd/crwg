package com.captrojo.crwg.world.gen.feature;

import java.util.Random;

import com.github.bsideup.jabel.Desugar;

import com.captrojo.crwg.util.block.IBlockMeta;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.gen.GenWorld;

import net.minecraftforge.common.IPlantable;

@Desugar
public record FeatureWildStemCrop(IBlockMeta stem, IBlockMeta fruit, int half_rounds) implements Feature {
	@Override
	public boolean generate(final GenWorld gw, final Random rand, final BlockPos origin) {
		int rounds = Feature.getRounds(rand, this.half_rounds);
		for (int r = 0; r < rounds; r++) {
			BlockPos pos = Feature.randNearbyGndedPos(gw, rand, origin);
			if (
				gw.getBlock(pos) == this.stem
				|| (gw.isAir(pos) && gw.canSustain(pos.down(), (IPlantable) this.stem.block()))
			) {
				BlockPos pos2 = Feature.randAdjacentPos(rand, pos);
				if (gw.isAir(pos2) && gw.canSustain(pos2.down(), (IPlantable) this.stem.block())) {
					gw.setBlock(pos, this.stem);
					gw.setBlock(pos2, this.fruit);
				}
			}
		}
		return true;
	}
}
