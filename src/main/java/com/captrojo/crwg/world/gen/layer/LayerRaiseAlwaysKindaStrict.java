package com.captrojo.crwg.world.gen.layer;

import com.captrojo.crwg.util.cache.ArrayCaches;

public class LayerRaiseAlwaysKindaStrict extends LayerRaiseAlways {
	public LayerRaiseAlwaysKindaStrict(
		final ArrayCaches caches,
		final Layer<int[], ?> parent,
		final int old_type,
		final int new_type
	) {
		super(caches, parent, old_type, new_type);
		this.parent = parent;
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

				int p = 0;
				if (p_arr[p_idx - p_aw - 1] == this.old_type) {
					p++;
				}
				if (p_arr[p_idx - p_aw + 1] == this.old_type) {
					p++;
				}
				if (p_arr[p_idx + p_aw - 1] == this.old_type) {
					p++;
				}
				if (p_arr[p_idx + p_aw + 1] == this.old_type) {
					p++;
				}

				if (
					p >= 2
					&& p_arr[p_idx] == this.old_type
					&& p_arr[p_idx + p_aw] == this.old_type
					&& p_arr[p_idx - p_aw] == this.old_type
					&& p_arr[p_idx - 1] == this.old_type
					&& p_arr[p_idx + 1] == this.old_type
				) {
					n_arr[n_idx] = this.new_type;
				} else {
					n_arr[n_idx] = p_arr[p_idx];
				}
			}
		}

		return n_arr;
	}
}
