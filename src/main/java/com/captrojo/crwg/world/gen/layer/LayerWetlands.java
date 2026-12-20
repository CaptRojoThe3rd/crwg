package com.captrojo.crwg.world.gen.layer;

import com.captrojo.crwg.util.cache.ArrayCaches;
import com.captrojo.crwg.world.gen.data.GConst;

public final class LayerWetlands extends Layer<int[], int[]> {
	public LayerWetlands(
		final ArrayCaches caches, final long base_seed, final Layer<int[], ?> parent
	) {
		super(caches, base_seed, parent);
	}

	@Override
	public int[] generate(final int ax, final int ay, final int aw, final int ah) {
		int p_ax = ax - 1;
		int p_ay = ay - 1;
		int p_aw = aw + 2;
		int p_ah = ah + 2;
		int[] p_arr = this.parent.generate(p_ax, p_ay, p_aw, p_ah);
		int[] n_arr = this.getIntArray(aw * ah);

		for (int x = 0; x < aw; x++) {
			for (int y = 0; y < ah; y++) {
				int p_idx = (x + 1) + ((y + 1) * p_aw);
				int n_idx = x + (y * aw);

				int top = p_arr[p_idx - p_aw];
				int bottom = p_arr[p_idx + p_aw];
				int left = p_arr[p_idx - 1];
				int right = p_arr[p_idx + 1];
				int p = p_arr[p_idx];

				n_arr[n_idx] = p;

				if (p < GConst.HILLS) {
					continue;
				}
				if (
					top == GConst.LAKES
					|| bottom == GConst.LAKES
					|| left == GConst.LAKES
					|| right == GConst.LAKES
				) {
					this.initChunkSeed(ax + x, ay + y);
					if (this.randIntQL(5) == 0) {
						n_arr[n_idx] = GConst.WETLANDS;
					}
				}
			}
		}

		return n_arr;
	}
}
