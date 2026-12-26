package com.captrojo.crwg.world.gen.feature.tree;

import java.util.Random;

import com.github.bsideup.jabel.Desugar;

import com.captrojo.crwg.annotation.PillarRotMeta;
import com.captrojo.crwg.util.block.ConstBlockMeta;
import com.captrojo.crwg.util.block.IBlockMeta;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.feature.Feature;

import net.minecraft.block.Block;

import net.minecraftforge.common.IPlantable;

@Desugar
public record FeatureBetterBorealTree(
	IBlockMeta log,
	IBlockMeta leaf,
	IPlantable sapling,
	int min_height,
	int add_height,
	boolean thick_trunk
) implements Feature {
	public FeatureBetterBorealTree(
		final Block log,
		final Block leaf,
		final Block sapling,
		final int min_height,
		final int add_height,
		boolean thick_trunk
	) {
		this(
			new ConstBlockMeta(log),
			new ConstBlockMeta(leaf),
			(IPlantable) sapling,
			min_height,
			add_height,
			thick_trunk
		);
	}

	private void placeLeavesAround(final GenWorld gw, final BlockPos pos) {
		gw.setLeafBlock(pos.down(), this.leaf);
		gw.setLeafBlock(pos.up(), this.leaf);
		gw.setLeafBlock(pos.north(), this.leaf);
		gw.setLeafBlock(pos.south(), this.leaf);
		gw.setLeafBlock(pos.west(), this.leaf);
		gw.setLeafBlock(pos.east(), this.leaf);
	}

	private void placeLogAndLeaves(
		final GenWorld gw, final BlockPos pos, final @PillarRotMeta int rot
	) {
		gw.setBlock(pos, this.log, rot);
		this.placeLeavesAround(gw, pos);
	}

	@Override
	public boolean generate(final GenWorld gw, final Random rand, final BlockPos origin) {
		if (!gw.canSustain(origin.down(), this.sapling)) {
			return false;
		}

		final int height = rand.nextInt(this.add_height) + this.min_height;
		final int three_fifths_height = (int) ((float) height * 0.6F);
		final int base_height = Math.max(height / 3, 4);

		boolean branch_lvl = false;
		boolean increased_radius_last = false;
		int radius = 1;
		int tip_remains = (height > 12) ? 2 : 1;

		int diamond_idx = rand.nextInt(4);
		int hexagon_idx = rand.nextInt(2);

		BlockPos pos = origin.offsetY(height - 1);
		for (int yh = (height - 1); yh >= 0; yh--, pos.y--) {
			gw.setBlock(pos, this.log);
			if (this.thick_trunk && yh < three_fifths_height) {
				gw.setBlock(pos.north(), this.log);
				gw.setBlock(pos.south(), this.log);
				gw.setBlock(pos.west(), this.log);
				gw.setBlock(pos.east(), this.log);
				if (yh > base_height) {
					this.placeLeavesAround(gw, pos.north());
					this.placeLeavesAround(gw, pos.south());
					this.placeLeavesAround(gw, pos.west());
					this.placeLeavesAround(gw, pos.east());
				}
			} else {
				if (yh > base_height) {
					this.placeLeavesAround(gw, pos);
				}
			}

			if (tip_remains > 0) {
				tip_remains--;
				continue;
			}

			if (yh < base_height) {
				continue;
			}

			branch_lvl = !branch_lvl;
			if (!branch_lvl) {
				continue;
			}

			BuildBranchFunc[] funcs;
			if (radius > 5) {
				funcs = br_octagon[hexagon_idx];
				hexagon_idx ^= 1;
			} else if (radius > 3) {
				funcs = br_hexagon[hexagon_idx];
				hexagon_idx ^= 1;
			} else {
				funcs = br_diamond[diamond_idx];
				diamond_idx ^= 1;
			}

			for (BuildBranchFunc func : funcs) {
				func.run(gw, pos.copy(), radius, this);
			}

			if (radius == 1 || !increased_radius_last) {
				radius++;
				increased_radius_last = false;
			} else {
				increased_radius_last = true;
			}
		}

		return true;
	}

	private static final BuildBranchFunc[][] br_octagon = {
		{
			FeatureBetterBorealTree::buildBranch_N,
			FeatureBetterBorealTree::buildBranch_NE,
			FeatureBetterBorealTree::buildBranch_E,
			FeatureBetterBorealTree::buildBranch_SE,
			FeatureBetterBorealTree::buildBranch_S,
			FeatureBetterBorealTree::buildBranch_SW,
			FeatureBetterBorealTree::buildBranch_W,
			FeatureBetterBorealTree::buildBranch_NW
		},
		{
			FeatureBetterBorealTree::buildBranch_NNE,
			FeatureBetterBorealTree::buildBranch_ENE,
			FeatureBetterBorealTree::buildBranch_ESE,
			FeatureBetterBorealTree::buildBranch_SSE,
			FeatureBetterBorealTree::buildBranch_SSW,
			FeatureBetterBorealTree::buildBranch_WSW,
			FeatureBetterBorealTree::buildBranch_WNW,
			FeatureBetterBorealTree::buildBranch_NNW
		}
	};

	private static final BuildBranchFunc[][] br_hexagon = {
		{
			FeatureBetterBorealTree::buildBranch_N,
			FeatureBetterBorealTree::buildBranch_ENE,
			FeatureBetterBorealTree::buildBranch_ESE,
			FeatureBetterBorealTree::buildBranch_S,
			FeatureBetterBorealTree::buildBranch_WSW,
			FeatureBetterBorealTree::buildBranch_WNW
		},
		{
			FeatureBetterBorealTree::buildBranch_E,
			FeatureBetterBorealTree::buildBranch_SSE,
			FeatureBetterBorealTree::buildBranch_SSW,
			FeatureBetterBorealTree::buildBranch_W,
			FeatureBetterBorealTree::buildBranch_NNW,
			FeatureBetterBorealTree::buildBranch_NNE
		}
	};

	private static final BuildBranchFunc[][] br_diamond = {
		{
			FeatureBetterBorealTree::buildBranch_N,
			FeatureBetterBorealTree::buildBranch_E,
			FeatureBetterBorealTree::buildBranch_S,
			FeatureBetterBorealTree::buildBranch_W
		},
		{
			FeatureBetterBorealTree::buildBranch_NNE,
			FeatureBetterBorealTree::buildBranch_ESE,
			FeatureBetterBorealTree::buildBranch_SSW,
			FeatureBetterBorealTree::buildBranch_WNW
		},
		{
			FeatureBetterBorealTree::buildBranch_NE,
			FeatureBetterBorealTree::buildBranch_SE,
			FeatureBetterBorealTree::buildBranch_SW,
			FeatureBetterBorealTree::buildBranch_NW
		},
		{
			FeatureBetterBorealTree::buildBranch_ENE,
			FeatureBetterBorealTree::buildBranch_SSE,
			FeatureBetterBorealTree::buildBranch_WSW,
			FeatureBetterBorealTree::buildBranch_NNW
		}
	};

	private static int switchDir(final int i) {
		return ((i & 1) == 0) ? PillarRotMeta.NORTHSOUTH : PillarRotMeta.EASTWEST;
	}

	private static void buildBranch_N(
		final GenWorld gw, final BlockPos pos, final int size, final FeatureBetterBorealTree feature
	) {
		for (int i = 0; i < size; i++) {
			pos.z--;
			feature.placeLogAndLeaves(gw, pos, PillarRotMeta.NORTHSOUTH);
		}
	}

	private static void buildBranch_NNE(
		final GenWorld gw, final BlockPos pos, final int size, final FeatureBetterBorealTree feature
	) {
		for (int i = 0; i < size; i++) {
			if ((i & 1) == 0) {
				pos.x++;
			}
			pos.z--;
			feature.placeLogAndLeaves(gw, pos, PillarRotMeta.NORTHSOUTH);
		}
	}

	private static void buildBranch_NE(
		final GenWorld gw, final BlockPos pos, int size, final FeatureBetterBorealTree feature
	) {
		size -= (size / 3);
		for (int i = 0; i < size; i++) {
			pos.x++;
			pos.z--;
			feature.placeLogAndLeaves(gw, pos, switchDir(i));
		}
	}

	private static void buildBranch_ENE(
		final GenWorld gw, final BlockPos pos, final int size, final FeatureBetterBorealTree feature
	) {
		for (int i = 0; i < size; i++) {
			pos.x++;
			if ((i & 1) == 0) {
				pos.z--;
			}
			feature.placeLogAndLeaves(gw, pos, PillarRotMeta.EASTWEST);
		}
	}

	private static void buildBranch_E(
		final GenWorld gw, final BlockPos pos, final int size, final FeatureBetterBorealTree feature
	) {
		for (int i = 0; i < size; i++) {
			pos.x++;
			feature.placeLogAndLeaves(gw, pos, PillarRotMeta.EASTWEST);
		}
	}

	private static void buildBranch_ESE(
		final GenWorld gw, final BlockPos pos, final int size, final FeatureBetterBorealTree feature
	) {
		for (int i = 0; i < size; i++) {
			pos.x++;
			if ((i & 1) == 0) {
				pos.z++;
			}
			feature.placeLogAndLeaves(gw, pos, PillarRotMeta.EASTWEST);
		}
	}

	private static void buildBranch_SE(
		final GenWorld gw, final BlockPos pos, int size, final FeatureBetterBorealTree feature
	) {
		size -= (size / 3);
		for (int i = 0; i < size; i++) {
			pos.x++;
			pos.z++;
			feature.placeLogAndLeaves(gw, pos, switchDir(i));
		}
	}

	private static void buildBranch_SSE(
		final GenWorld gw, final BlockPos pos, final int size, final FeatureBetterBorealTree feature
	) {
		for (int i = 0; i < size; i++) {
			if ((i & 1) == 0) {
				pos.x++;
			}
			pos.z++;
			feature.placeLogAndLeaves(gw, pos, PillarRotMeta.NORTHSOUTH);
		}
	}

	private static void buildBranch_S(
		final GenWorld gw, final BlockPos pos, final int size, final FeatureBetterBorealTree feature
	) {
		for (int i = 0; i < size; i++) {
			pos.z++;
			feature.placeLogAndLeaves(gw, pos, PillarRotMeta.NORTHSOUTH);
		}
	}

	private static void buildBranch_SSW(
		final GenWorld gw, final BlockPos pos, final int size, final FeatureBetterBorealTree feature
	) {
		for (int i = 0; i < size; i++) {
			if ((i & 1) == 0) {
				pos.x--;
			}
			pos.z++;
			feature.placeLogAndLeaves(gw, pos, PillarRotMeta.NORTHSOUTH);
		}
	}

	private static void buildBranch_SW(
		final GenWorld gw, final BlockPos pos, int size, final FeatureBetterBorealTree feature
	) {
		size -= (size / 3);
		for (int i = 0; i < size; i++) {
			pos.x--;
			pos.z++;
			feature.placeLogAndLeaves(gw, pos, switchDir(i));
		}
	}

	private static void buildBranch_WSW(
		final GenWorld gw, final BlockPos pos, final int size, final FeatureBetterBorealTree feature
	) {
		for (int i = 0; i < size; i++) {
			pos.x--;
			if ((i & 1) == 0) {
				pos.z++;
			}
			feature.placeLogAndLeaves(gw, pos, PillarRotMeta.EASTWEST);
		}
	}

	private static void buildBranch_W(
		final GenWorld gw, final BlockPos pos, final int size, final FeatureBetterBorealTree feature
	) {
		for (int i = 0; i < size; i++) {
			pos.x--;
			feature.placeLogAndLeaves(gw, pos, PillarRotMeta.EASTWEST);
		}
	}

	private static void buildBranch_WNW(
		final GenWorld gw, final BlockPos pos, final int size, final FeatureBetterBorealTree feature
	) {
		for (int i = 0; i < size; i++) {
			pos.x--;
			if ((i & 1) == 0) {
				pos.z--;
			}
			feature.placeLogAndLeaves(gw, pos, PillarRotMeta.EASTWEST);
		}
	}

	private static void buildBranch_NW(
		final GenWorld gw, final BlockPos pos, int size, final FeatureBetterBorealTree feature
	) {
		size -= (size / 3);
		for (int i = 0; i < size; i++) {
			pos.x--;
			pos.z--;
			feature.placeLogAndLeaves(gw, pos, switchDir(i));
		}
	}

	private static void buildBranch_NNW(
		final GenWorld gw, final BlockPos pos, final int size, final FeatureBetterBorealTree feature
	) {
		for (int i = 0; i < size; i++) {
			if ((i & 1) == 0) {
				pos.x--;
			}
			pos.z--;
			feature.placeLogAndLeaves(gw, pos, PillarRotMeta.NORTHSOUTH);
		}
	}

	@FunctionalInterface
	private static interface BuildBranchFunc {
		void run(GenWorld gw, BlockPos pos, int size, FeatureBetterBorealTree feature);
	}
}
