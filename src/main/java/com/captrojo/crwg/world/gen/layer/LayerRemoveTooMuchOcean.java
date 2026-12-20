package com.captrojo.crwg.world.gen.layer;

import com.captrojo.crwg.util.cache.ArrayCaches;

public final class LayerRemoveTooMuchOcean extends Layer<int[], int[]> {
	public LayerRemoveTooMuchOcean(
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
				int x1y1 = p_arr[x + 1 + (y + 1) * p_aw];
				n_arr[x + y * aw] = x1y1;

				if (x1y1 != 0) {
					continue;
				}
				if (p_arr[x + 1 + y * (aw + 2)] != 0) {
					continue;
				}
				if (p_arr[x + 2 + (y + 1) * (aw + 2)] != 0) {
					continue;
				}
				if (p_arr[x + (y + 1) * (aw + 2)] != 0) {
					continue;
				}
				if (p_arr[x + 1 + (y + 2) * (aw + 2)] != 0) {
					continue;
				}

				this.initChunkSeed(x + ax, y + ay);
				if (this.randIntQL(2) == 0) {
					n_arr[x + y * aw] = 1;
				}
			}
		}

		return n_arr;
	}
}
