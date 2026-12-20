package com.captrojo.crwg.world.gen.layer;

import com.captrojo.crwg.util.cache.ArrayCaches;

public final class LayerTargetedInfect extends Layer<int[], int[]> {
	private final int type;
	private final int replace_type;

	public LayerTargetedInfect(
		final ArrayCaches caches,
		final Layer<int[], ?> parent,
		final int type,
		final int replace_type
	) {
		super(caches, parent);
		this.type = type;
		this.replace_type = replace_type;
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

				int p = p_arr[p_idx];
				n_arr[n_idx] = p;

				if (p != this.replace_type) {
					continue;
				}

				int top = p_arr[p_idx - p_aw];
				int bottom = p_arr[p_idx + p_aw];
				int left = p_arr[p_idx - 1];
				int right = p_arr[p_idx + 1];

				if (this.type == top || this.type == bottom || this.type == left || this.type == right) {
					n_arr[n_idx] = this.type;
				}
			}
		}

		return n_arr;
	}
}
