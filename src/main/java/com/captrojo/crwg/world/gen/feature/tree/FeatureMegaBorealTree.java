package com.captrojo.crwg.world.gen.feature.tree;

import java.util.Random;

import com.github.bsideup.jabel.Desugar;

import com.captrojo.crwg.annotation.PillarRotMeta;
import com.captrojo.crwg.util.block.ConstBlockMeta;
import com.captrojo.crwg.util.block.IBlockMeta;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.placement.PlacementChecks;

import net.minecraft.block.Block;

import net.minecraftforge.common.IPlantable;

@Desugar
public record FeatureMegaBorealTree(
	IBlockMeta log,
	IBlockMeta leaf,
	IPlantable sapling
) implements Feature {
	public FeatureMegaBorealTree(final Block log, final Block leaf, final Block sapling) {
		this(new ConstBlockMeta(log), new ConstBlockMeta(leaf), (IPlantable) sapling);
	}

	private void placeLeafCircle(final GenWorld gw, final BlockPos pos, final int radius) {
		int radius_sq = radius * radius;
		for (int x = -radius; x <= radius; x++) {
			for (int z = -radius; z <= radius; z++) {
				if ((x * x + z * z) > radius_sq) {
					continue;
				}
				gw.setLeafBlock(pos.offset(x, 0, z), this.leaf);
			}
		}
	}

	@Override
	public boolean generate(final GenWorld gw, final Random rand, final BlockPos origin) {
		BlockPos gndpos = origin.down();
		if (!PlacementChecks.isValidSoilFor(gw, gndpos, this.sapling)) {
			return false;
		}
		if (!PlacementChecks.isValidSoilFor(gw, gndpos.east(), this.sapling)) {
			return false;
		}
		if (!PlacementChecks.isValidSoilFor(gw, gndpos.south(), this.sapling)) {
			return false;
		}
		if (!PlacementChecks.isValidSoilFor(gw, gndpos.southeast(), this.sapling)) {
			return false;
		}
		Feature.placePodzolAt2x2Tree(gw, rand, origin);

		int height = 18 + rand.nextInt(18);
		BlockPos pos = origin.offsetY(height);

		int cur_radius = 0;
		int radius_inc_step = 0;
		
		int radius_inc_type;
		int leaf_cutoff;
		if (height > 26 || rand.nextBoolean()) {
			leaf_cutoff = Math.min(rand.nextInt(height * 2 / 3), height - 5);
			leaf_cutoff = Math.max(leaf_cutoff, 8);
			radius_inc_type = rand.nextInt(2);
		} else {
			leaf_cutoff = height - 5 - rand.nextInt(2);
			radius_inc_type = 2;
			if (rand.nextBoolean()) {
				cur_radius++;
			}
		}

		for (int h = height; h >= 0; h--, pos.y--) {
			if (h == height) {
				gw.setLeafBlock(pos, this.leaf);
				gw.setLeafBlock(pos.east(), this.leaf);
				gw.setLeafBlock(pos.south(), this.leaf);
				gw.setLeafBlock(pos.southeast(), this.leaf);
				continue;
			}
			if (h == (height - 1)) {
				gw.setLeafBlock(pos, this.log);
				gw.setLeafBlock(pos.east(), this.leaf);
				gw.setLeafBlock(pos.south(), this.leaf);
				gw.setLeafBlock(pos.southeast(), this.leaf);
				continue;
			}

			gw.setBlock(pos, this.log);
			gw.setBlock(pos.east(), this.log);
			gw.setBlock(pos.south(), this.log);
			gw.setBlock(pos.southeast(), this.log);

			if (radius_inc_type == 0) {
				switch (radius_inc_step) {
				case 0:
				case 2:
					cur_radius++;
					break;
				case 1:
				case 3:
					cur_radius--;
					break;
				case 4:
					cur_radius += 2;
					break;
				}
				radius_inc_step++;
				if (radius_inc_step > 4) {
					radius_inc_step = 0;
				}
			} else if (radius_inc_type == 1) {
				switch (radius_inc_step) {
				case 0:
				case 3:
				case 4:
					cur_radius++;
					break;
				case 1:
					cur_radius--;
					break;
				}
				radius_inc_step++;
				if (radius_inc_step > 4) {
					radius_inc_step = 0;
				}
			} else {
				cur_radius++;
			}

			if (cur_radius != 0 && h > leaf_cutoff) {
				this.placeLeafCircle(gw, pos, cur_radius);
				this.placeLeafCircle(gw, pos.east(), cur_radius);
				this.placeLeafCircle(gw, pos.south(), cur_radius);
				this.placeLeafCircle(gw, pos.southeast(), cur_radius);

				if (cur_radius > 3 && (radius_inc_step == 0 || radius_inc_step == 2)) {
					BlockPos pos2 = pos.east();
					BlockPos pos3 = pos.south();
					BlockPos pos4 = pos.southeast();
					for (int r = 0; r < (cur_radius - 3); r++) {
						gw.setBlock(pos.northwest(r), this.log, PillarRotMeta.COVERED);
						gw.setBlock(pos2.northeast(r), this.log, PillarRotMeta.COVERED);
						gw.setBlock(pos3.southwest(r), this.log, PillarRotMeta.COVERED);
						gw.setBlock(pos4.southeast(r), this.log, PillarRotMeta.COVERED);
					}
				}
			}
		}

		return true;
	}
}
