package com.captrojo.crwg.world.gen.layer;

import com.captrojo.crwg.util.cache.ArrayCaches;

public final class LayerSmoothI extends Layer<int[], int[]> {
	public LayerSmoothI(ArrayCaches caches, long base_seed, Layer<int[], ?> parent) {
		super(caches, base_seed, parent);
	}

	@Override
	public int[] generate(int ax, int ay, int aw, int ah) {
		int p_ax = ax - 1;
		int p_ay = ay - 1;
		int p_aw = aw + 2;
		int p_ah = ah + 2;
		int[] p_arr = this.parent.generate(p_ax, p_ay, p_aw, p_ah);
		int[] n_arr = this.getIntArray(aw * ah);

		for (int y = 0; y < ah; y++) {
			for (int x = 0; x < aw; x++) {
				int xy01 = p_arr[x + 0 + (y + 1) * p_aw];
				int xy21 = p_arr[x + 2 + (y + 1) * p_aw];
				int xy10 = p_arr[x + 1 + (y + 0) * p_aw];
				int xy12 = p_arr[x + 1 + (y + 2) * p_aw];
				int xy11 = p_arr[x + 1 + (y + 1) * p_aw];

				if (xy01 == xy21 && xy10 == xy12) {
					this.initChunkSeed(x + ax, y + ay);

					if (this.randIntQL(2) == 0) {
						xy11 = xy01;
					} else {
						xy11 = xy10;
					}
				} else {
					if (xy01 == xy21) {
						xy11 = xy01;
					}

					if (xy10 == xy12) {
						xy11 = xy10;
					}
				}

				n_arr[x + y * aw] = xy11;
			}
		}

		return n_arr;
	}
}
