package com.captrojo.crwg.world.gen.layer;

import com.captrojo.crwg.util.cache.ArrayCaches;

public final class LayerAverage extends Layer<int[], int[]> {
	public LayerAverage(final ArrayCaches caches, final Layer<int[], ?> parent) {
		super(caches, 0L, parent);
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

				int xynn = p_arr[p_idx - p_aw - 1];
				int xy0n = p_arr[p_idx - p_aw];
				int xypn = p_arr[p_idx - p_aw + 1];
				int xyn0 = p_arr[p_idx - 1];
				int xy00 = p_arr[p_idx];
				int xyp0 = p_arr[p_idx + 1];
				int xynp = p_arr[p_idx + p_aw - 1];
				int xy0p = p_arr[p_idx + p_aw];
				int xypp = p_arr[p_idx + p_aw + 1];

				int sum = xynn + xy0n + xypn + xyn0 + xy00 + xyp0 + xynp + xy0p + xypp;
				n_arr[n_idx] = sum / 9;
			}
		}

		return n_arr;
	}
}
