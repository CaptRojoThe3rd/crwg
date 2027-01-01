package com.captrojo.crwg.world.gen.layer;

import com.captrojo.crwg.util.cache.ArrayCaches;

public final class LayerIsland extends Layer<int[], Object> {
	public LayerIsland(ArrayCaches caches, long base_seed) {
		super(caches, base_seed);
	}

	@Override
	public int[] generate(int ax, int ay, int aw, int ah) {
		int[] arr = this.getIntArray(aw * ah);

		for (int x = 0; x < aw; x++) {
			for (int y = 0; y < ah; y++) {
				this.initChunkSeed(ax + x, ay + y);
				arr[x + (y * aw)] = (this.randIntQL(10) == 0) ? 1 : 0;
			}
		}

		if (ax > -aw && ax <= 0 && ay > -ah && ay <= 0) {
			arr[-ax + -ay * aw] = 1;
		}

		return arr;
	}
}
