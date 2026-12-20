package com.captrojo.crwg.world.gen.cave;

import java.util.Random;

import com.captrojo.crwg.world.gen.data.PreChunkData;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public abstract class CaveGenBase {
	/* whether to use similar mechanism to MapGenBase, or to just call on the current chunk. */
	protected boolean use_mapgen = true;

	protected int range = 8;
	protected Random rand = new Random();

	public void initWorld(final World world) {
	}

	public abstract void generate(
		World world, int r_chunk_x, int r_chunk_z, int chunk_x, int chunk_z, final PreChunkData data
	);

	public void generateAll(
		final World world, final int chunk_x, final int chunk_z, final PreChunkData data
	) {
		if (!this.use_mapgen) {
			this.generate(world, chunk_x, chunk_z, chunk_x, chunk_z, data);
			return;
		}

		int r = this.range;
		this.rand.setSeed(world.getSeed());
		long la = this.rand.nextLong();
		long lb = this.rand.nextLong();

		for (int r_chunk_x = (chunk_x - r); r_chunk_x <= (chunk_x + r); r_chunk_x++) {
			for (int r_chunk_z = (chunk_z - r); r_chunk_z <= (chunk_z + r); r_chunk_z++) {
				long lx = (long) r_chunk_x * la;
				long lz = (long) r_chunk_z * lb;
				this.rand.setSeed(lx ^ lz ^ world.getSeed());
				this.generate(world, r_chunk_x, r_chunk_z, chunk_x, chunk_z, data);
			}
		}
	}

	static boolean isWater(final PreChunkData data, final int cx, final int cy, final int cz) {
		Block block = data.getBlock(cx, cy, cz);
		return (block == Blocks.flowing_water || block == Blocks.water);
	}
}
