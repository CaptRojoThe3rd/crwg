package com.captrojo.crwg.world.gen.layer;

import com.captrojo.crwg.util.cache.ArrayCaches;
import com.captrojo.crwg.world.gen.data.GConst;

public final class LayerLakes extends Layer<int[], int[]> {
	public LayerLakes(
		final ArrayCaches caches, final long base_seed, final Layer<int[], ?> parent
	) {
		super(caches, base_seed, parent);
	}

	@Override
	public int[] generate(final int ax, final int ay, final int aw, final int ah) {
		int[] arr = this.parent.generate(ax, ay, aw, ah);

		for (int x = 0; x < aw; x++) {
			for (int y = 0; y < ah; y++) {
				int i = x + (y * aw);
				if (arr[i] < GConst.HILLS) {
					continue;
				}
				this.initChunkSeed(ax + x, ay + y);
				if (this.randIntQL(100) == 0) {
					arr[i] = GConst.LAKES;
				}
			}
		}

		return arr;
	}
}
