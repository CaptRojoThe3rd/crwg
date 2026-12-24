package com.captrojo.crwg.world.gen.layer;

import com.captrojo.crwg.util.cache.ArrayCaches;

public class LayerInfectAlwaysGenerously extends Layer<int[], int[]> {
	private final int type;

	public LayerInfectAlwaysGenerously(
		final ArrayCaches caches,
		final Layer<int[], ?> parent,
		final int type
	) {
		super(caches, parent);
		this.type = type;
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

				if (
					p_arr[p_idx] == this.type
					|| p_arr[p_idx - 1] == this.type
					|| p_arr[p_idx + 1] == this.type
					|| p_arr[p_idx - p_aw] == this.type
					|| p_arr[p_idx - p_aw - 1] == this.type
					|| p_arr[p_idx - p_aw + 1] == this.type
					|| p_arr[p_idx + p_aw] == this.type
					|| p_arr[p_idx + p_aw - 1] == this.type
					|| p_arr[p_idx + p_aw + 1] == this.type
				) {
					n_arr[n_idx] = this.type;
				} else {
					n_arr[n_idx] = p_arr[p_idx];
				}
			}
		}

		return n_arr;
	}
}
