package com.captrojo.crwg.world.gen.layer;

import com.captrojo.crwg.util.cache.ArrayCaches;

public class LayerRaiseGenerously extends LayerRaise {
	public LayerRaiseGenerously(
		ArrayCaches caches,
		long base_seed,
		Layer<int[], ?> parent,
		int old_type,
		int new_type,
		int rnum,
		int rden
	) {
		super(caches, base_seed, parent, old_type, new_type, rnum, rden);
		this.parent = parent;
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

				if (this.old_type == p) {
					this.initChunkSeed(x + ax, y + ay);
					if (this.randIntQL(this.rden) < this.rnum) {
						n_arr[n_idx] = this.new_type;
					}
				}
			}
		}

		return n_arr;
	}
}
