package com.captrojo.crwg.world.gen.oldlayer;

import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;

public class GenLayerRand extends GenLayer {
	private final int bound;

	public GenLayerRand(final long base_seed, final int bound) {
		super(base_seed);
		this.bound = bound;
	}

	@Override
	public int[] getInts(final int ax, final int ay, final int aw, final int ah) {
		final int asize = aw * ah;
		int[] array = IntCache.getIntCache(asize);

		for (int x = 0; x < aw; x++) {
			for (int y = 0; y < ah; y++) {
				int idx = x + (y * aw);
				this.initChunkSeed((long) (ax + x), (long) (ay + y));
				array[idx] = this.nextInt(this.bound);
			}
		}

		return array;
	}
}
