package com.captrojo.crwg.world.gen.feature.tree;

import java.util.Random;

import com.github.bsideup.jabel.Desugar;

import com.captrojo.crwg.annotation.Direction;
import com.captrojo.crwg.annotation.PillarRotMeta;
import com.captrojo.crwg.block.ModBlocks;
import com.captrojo.crwg.block.WoodBlocks;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.placement.PlacementChecks;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;

import net.minecraftforge.common.IPlantable;

@Desugar
public record FeatureBaldCypressTree(
	Block log,
	Block leaf,
	IPlantable sapling,
	int min_height,
	int add_height
) implements Feature {
	public FeatureBaldCypressTree() {
		this(
			WoodBlocks.BALD_CYPRESS.log,
			ModBlocks.leaf_bald_cypress,
			(IPlantable) ModBlocks.sapling_bald_cypress,
			8, 8
		);
	}

	private void placeBranchLeaves_A(final GenWorld gw, final BlockPos pos) {
		for (int x = -2; x <= 2; x++) {
			for (int z = -2; z <= 2; z++) {
				int ax = Math.abs(x);
				int az = Math.abs(z);
				if (ax == 2 && az == 2) {
					continue;
				}
				gw.setLeafBlock(pos.offset(x, 0, z), this.leaf);
				if (ax <= 1 && az <= 1) {
					gw.setLeafBlock(pos.offset(x, 1, z), this.leaf);
				}
			}
		}
	}

	private void placeBranchLeaves_B(final GenWorld gw, final BlockPos pos) {
		for (int x = -2; x <= 2; x++) {
			for (int z = -2; z <= 2; z++) {
				int ax = Math.abs(x);
				int az = Math.abs(z);
				if ((ax + az) > 2) {
					continue;
				}
				gw.setLeafBlock(pos.offset(x, 0, z), this.leaf);
				if ((ax + az) < 2) {
					gw.setLeafBlock(pos.offset(x, 1, z), this.leaf);
				}
			}
		}
	}

	private void placeBranch(
		final GenWorld gw, final Random rand, final BlockPos pos, final @Direction int dir
	) {
		pos.go(dir);
		gw.setBlock(pos, this.log, PillarRotMeta.DIR_TO_META[dir]);
		pos.go(dir);
		gw.setBlock(pos, this.log, PillarRotMeta.DIR_TO_META[dir]);
		pos.go(dir);
		pos.y++;
		gw.setBlock(pos, this.log);
		if (rand.nextBoolean()) {
			this.placeBranchLeaves_A(gw, pos);
		} else {
			this.placeBranchLeaves_B(gw, pos);
		}
	}

	@Override
	public boolean generate(final GenWorld gw, final Random rand, final BlockPos origin) {
		final int height = rand.nextInt(this.add_height) + this.min_height;

		if (!PlacementChecks.isValidSoilFor(gw, origin.down(), this.sapling)) {
			return false;
		}
		if (!PlacementChecks.isValidSoilFor(gw, origin.offset(0, -1, -1), this.sapling)) {
			return false;
		}
		if (!PlacementChecks.isValidSoilFor(gw, origin.offset(0, -1, 1), this.sapling)) {
			return false;
		}
		if (!PlacementChecks.isValidSoilFor(gw, origin.offset(-1, -1, 0), this.sapling)) {
			return false;
		}
		if (!PlacementChecks.isValidSoilFor(gw, origin.offset(1, -1, 0), this.sapling)) {
			return false;
		}
		for (BlockPos p : BlockPos.getAllInBox(origin.up(), origin.up(height))) {
			Block block = gw.getBlock(p);
			if (block.getMaterial() == Material.water) {
				continue;
			}
			if (PlacementChecks.isReplaceableByLeaves(block)) {
				continue;
			}
			return false;
		}

		gw.onPlantGrow(origin);
		
		int root_base_height = (height > 12) ? 3 : 2;
		int one_third_height = Math.max(height / 3, 3);

		int prev_branch_dir = rand.nextInt(4);
		int lvls_since_branch = 0;

		for (int h = 0; h < height; origin.y++, h++) {
			gw.setBlock(origin, this.log);
			if (h < root_base_height) {
				gw.setBlock(origin.west(), this.log, PillarRotMeta.COVERED);
				gw.setBlock(origin.east(), this.log, PillarRotMeta.COVERED);
				gw.setBlock(origin.north(), this.log, PillarRotMeta.COVERED);
				gw.setBlock(origin.south(), this.log, PillarRotMeta.COVERED);
			}

			if (h < one_third_height) {
				continue;
			}

			if (rand.nextInt(2) == 0 || lvls_since_branch >= 3) {
				lvls_since_branch = 0;

				int dir = prev_branch_dir ^ (rand.nextInt(3) + 1);
				prev_branch_dir = dir;

				this.placeBranch(gw, rand, origin.copy(), dir + 2);
			} else {
				lvls_since_branch++;
			}
		}

		this.placeBranchLeaves_A(gw, origin.down());

		return true;
	}
}
