package com.captrojo.crwg.world.gen.layer;

import com.captrojo.crwg.util.cache.ArrayCaches;

public class LayerRaiseMulti extends Layer<int[], int[]> {
	protected final int[] old_types;
	protected final int[] new_types;
	protected final int[] rdens;
	protected final int[] rnums;

	public LayerRaiseMulti(
		final ArrayCaches caches,
		final long base_seed,
		final Layer<int[], ?> parent,
		final int[] old_types,
		final int[] new_types,
		final int[] rnums,
		final int[] rdens
	) {
		super(caches, base_seed, parent);
		this.parent = parent;
		this.old_types = old_types;
		this.new_types = new_types;
		this.rnums = rnums;
		this.rdens = rdens;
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
				int center = p_arr[p_idx];

				n_arr[n_idx] = center;

				this.initChunkSeed(x + ax, y + ay);
				for (int i = 0; i < this.old_types.length; i++) {
					if (
						this.old_types[i] == top
						&& top == bottom
						&& bottom == left
						&& left == right
						&& right == center
					) {
						if (this.randInt(this.rdens[i]) < this.rnums[i]) {
							n_arr[n_idx] = this.new_types[i];
						}
					}
				}
			}
		}

		return n_arr;
	}
}
