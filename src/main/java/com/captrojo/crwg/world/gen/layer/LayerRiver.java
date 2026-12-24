package com.captrojo.crwg.world.gen.layer;

import com.captrojo.crwg.util.cache.ArrayCaches;
import com.captrojo.crwg.world.gen.data.GConst;

public final class LayerRiver extends Layer<int[], int[]> {
	public LayerRiver(final ArrayCaches caches, final Layer<int[], ?> parent) {
		super(caches, parent);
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

				int op = p_arr[p_idx] ^ 0x1;

				if (
					p_arr[p_idx - 1] == op
					|| p_arr[p_idx + 1] == op
					|| p_arr[p_idx - p_aw] == op
					|| p_arr[p_idx + p_aw] == op
				) {
					n_arr[n_idx] = GConst.WATER;
				} else {
					n_arr[n_idx] = GConst.LAND;
				}
			}
		}

		return n_arr;
	}
}
