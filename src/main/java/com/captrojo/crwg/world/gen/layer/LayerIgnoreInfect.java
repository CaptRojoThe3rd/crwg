package com.captrojo.crwg.world.gen.layer;

import com.captrojo.crwg.util.cache.ArrayCaches;

public class LayerIgnoreInfect extends LayerInfect {
	private final int bad_type;

	public LayerIgnoreInfect(
		ArrayCaches caches,
		long base_seed,
		Layer<int[], ?> parent,
		int type,
		int rnum,
		int rden,
		int bad_type
	) {
		super(caches, base_seed, parent, type, rnum, rden);
		this.bad_type = bad_type;
	}

	@Override
	public int[] generate(int ax, int ay, int aw, int ah) {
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

				if (p == this.bad_type) {
					continue;
				}

				int top = p_arr[p_idx - p_aw];
				int bottom = p_arr[p_idx + p_aw];
				int left = p_arr[p_idx - 1];
				int right = p_arr[p_idx + 1];

				if (this.type == top || this.type == bottom || this.type == left || this.type == right) {
					this.initChunkSeed(x + ax, y + ay);
					if (this.randIntQL(this.rden) < this.rnum) {
						n_arr[n_idx] = this.type;
					}
				}
			}
		}

		return n_arr;
	}
}
