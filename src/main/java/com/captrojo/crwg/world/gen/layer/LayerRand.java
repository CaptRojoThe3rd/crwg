package com.captrojo.crwg.world.gen.layer;

import com.captrojo.crwg.util.cache.ArrayCaches;

public final class LayerRand extends Layer<int[], int[]> {
	private final int bound;

	public LayerRand(final ArrayCaches caches, final long base_seed, final int bound) {
		super(caches, base_seed);
		this.bound = bound;
	}

	@Override
	public int[] generate(final int ax, final int ay, final int aw, final int ah) {
		final int asize = aw * ah;
		int[] array = this.getIntArray(asize);

		for (int x = 0; x < aw; x++) {
			for (int y = 0; y < ah; y++) {
				int idx = x + (y * aw);
				this.initChunkSeed(ax + x, ay + y);
				array[idx] = this.randIntQL(this.bound);
			}
		}

		return array;
	}
}
