package com.captrojo.crwg.world.gen.feature.tree;

import java.util.Random;

import com.github.bsideup.jabel.Desugar;

import com.captrojo.crwg.annotation.Direction;
import com.captrojo.crwg.block.ModBlocks;
import com.captrojo.crwg.block.WoodBlocks;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.placement.PlacementChecks;

import net.minecraft.block.Block;

import net.minecraftforge.common.IPlantable;

@Desugar
public record FeaturePalmTree(
	Block log,
	Block leaf,
	IPlantable sapling,
	int min_height,
	int add_height
) implements Feature {
	public FeaturePalmTree() {
		this(WoodBlocks.PALM.log, ModBlocks.leaf_palm, (IPlantable) ModBlocks.sapling_palm, 9, 5);
	}

	@Override
	public boolean generate(final GenWorld gw, final Random rand, BlockPos pos) {
		final int height = this.min_height + rand.nextInt(this.add_height);
		final int top_y = pos.y + height;

		if (!PlacementChecks.isValidSoilFor(gw, pos.down(), (IPlantable) ModBlocks.sapling_palm)) {
			return false;
		}
		for (BlockPos p : BlockPos.getAllInBox(pos.offset(-1, 1, -1), pos.offset(1, height, 1))) {
			if (!PlacementChecks.isReplaceableByLeaves(gw, p)) {
				return false;
			}
		}

		gw.onPlantGrow(pos);

		final @Direction int tilt_dir = rand.nextInt(4) + 2;
		float tilt_chance = -0.1F, tilt_chance_Δ = 0.2F;
		while (pos.y < (top_y - 2)) {
			gw.setBlock(pos, this.log);
			if (pos.y < (top_y - 3) && rand.nextFloat() < tilt_chance) {
				pos = pos.offset(tilt_dir);
				tilt_chance = -0.1F;
				tilt_chance_Δ -= 0.1F;
			}
			pos.y++;
			tilt_chance += tilt_chance_Δ;
		}

		gw.setLeafBlock(pos, this.leaf);
		gw.setLeafBlock(pos.north(), this.leaf);
		gw.setLeafBlock(pos.south(), this.leaf);
		gw.setLeafBlock(pos.east(), this.leaf);
		gw.setLeafBlock(pos.west(), this.leaf);
		pos.y++;

		boolean b = true;
		final int dc = (height > 11) ? 4 : 3;
		final int dm = (height > 11) ? 7 : 6;
		for (int d = 1; d < dm; d++) {
			if (d > 1) {
				gw.setLeafBlock(pos.west(d), this.leaf);
				gw.setLeafBlock(pos.north(d), this.leaf);
				gw.setLeafBlock(pos.east(d), this.leaf);
				gw.setLeafBlock(pos.south(d), this.leaf);
			}
			if (d < (dm - 1)) {
				gw.setLeafBlock(pos.northwest(d), this.leaf);
				gw.setLeafBlock(pos.southwest(d), this.leaf);
				gw.setLeafBlock(pos.northeast(d), this.leaf);
				gw.setLeafBlock(pos.southeast(d), this.leaf);
			}
			if (d == dc && b) {
				b = false;
				d--;
				pos.y--;
			}
		}

		return true;
	}
}
