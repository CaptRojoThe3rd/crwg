package com.captrojo.crwg.world.gen.feature;

import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.block.BlockLeavesBase;
import net.minecraft.world.World;

public class FeatureMushrooms extends FeatureFlowers {
	public FeatureMushrooms(final Block block, final int meta) {
		super(block, meta);
	}

	@Override
	public boolean generate(final World world, final Random rand, int ox, int oy, int oz) {
		for (int i = 0; i < 64; i++) {
			if (rand.nextInt(7) != 0) {
				continue;
			}

			int x = ox + rand.nextInt(8) - rand.nextInt(8);
			int z = oz + rand.nextInt(8) - rand.nextInt(8);
			int y = world.getHeightValue(x, z);

			if (world.getBlock(x, y - 1, z) instanceof BlockLeavesBase) {
				continue;
			}
			if (world.isAirBlock(x, y, z) && this.block.canBlockStay(world, x, y, z)) {
				world.setBlock(x, y, z, this.block, this.meta, 2);
			}
		}

		return true;
	}
}
