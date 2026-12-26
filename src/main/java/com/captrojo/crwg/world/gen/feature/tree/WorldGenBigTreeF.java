package com.captrojo.crwg.world.gen.feature.tree;

import java.util.Random;

import com.captrojo.crwg.world.gen.feature.Feature;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenBigTree;

public class WorldGenBigTreeF extends WorldGenBigTree implements Feature.WorldGenFeature {
	private int min_height;

	private Block log_block = Blocks.log;
	private Block leaf_block = Blocks.leaves;

	public WorldGenBigTreeF(final boolean notify) {
		this(notify, 5, 17);
	}

	public WorldGenBigTreeF(final boolean notify, final int min_height, final int max_height) {
		super(notify);
		this.min_height = min_height;
		this.heightLimitLimit = max_height - min_height + 1;
	}

	public WorldGenBigTreeF(
		final boolean notify, final int min_height, final int max_height, final Block log, final Block leaf
	) {
		this(notify, min_height, max_height);
		this.log_block = log;
		this.leaf_block = leaf;
	}

	public WorldGenBigTreeF big() {
		this.trunkSize = 2;
		return this;
	}

	public WorldGenBigTreeF tweak() {
		this.leafDistanceLimit = 3;
		return this;
	}

	@Override
	public boolean generate(final World world, final Random rand, final int x, final int y, final int z) {
		if (this.worldObj != null) {
			return false; /* because for some reason Mojang wrote it this way */
		}
		this.setScale(1.0, 1.0, 1.0);
		this.heightLimit = this.min_height + rand.nextInt(this.heightLimitLimit);
		return super.generate(world, rand, x, y, z);
	}

	@Override
	protected void setBlockAndNotifyAdequately(
		final World world, final int x, final int y, final int z, Block block, int meta
	) {
		if (block == Blocks.log) {
			block = this.log_block;
		} else if (block == Blocks.leaves) {
			block = this.leaf_block;
		}
		super.setBlockAndNotifyAdequately(world, x, y, z, block, meta);
	}
}
