package com.captrojo.crwg.world.gen.layer;

import com.captrojo.crwg.util.cache.ArrayCaches;

public final class LayerAddIsland extends Layer<int[], int[]> {
	public LayerAddIsland(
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

		for (int y = 0; y < ah; y++) {
			for (int x = 0; x < aw; x++) {
				int xy00 = p_arr[x + 0 + (y + 0) * p_aw];
				int xy20 = p_arr[x + 2 + (y + 0) * p_aw];
				int xy02 = p_arr[x + 0 + (y + 2) * p_aw];
				int xy22 = p_arr[x + 2 + (y + 2) * p_aw];
				int xy11 = p_arr[x + 1 + (y + 1) * p_aw];
				this.initChunkSeed(x + ax, y + ay);

				if (xy11 == 0 && (xy00 != 0 || xy20 != 0 || xy02 != 0 || xy22 != 0)) {
					int l3 = 1;
					int i4 = 1;

					if (xy00 != 0 && this.randInt(l3++) == 0) {
						i4 = xy00;
					}

					if (xy20 != 0 && this.randInt(l3++) == 0) {
						i4 = xy20;
					}

					if (xy02 != 0 && this.randInt(l3++) == 0) {
						i4 = xy02;
					}

					if (xy22 != 0 && this.randInt(l3++) == 0) {
						i4 = xy22;
					}

					if (this.randIntQL(3) == 0) {
						n_arr[x + y * aw] = i4;
					} else if (i4 == 4) {
						n_arr[x + y * aw] = 4;
					} else {
						n_arr[x + y * aw] = 0;
					}
				} else if (xy11 > 0 && (xy00 == 0 || xy20 == 0 || xy02 == 0 || xy22 == 0)) {
					if (this.randIntQL(5) == 0) {
						if (xy11 == 4) {
							n_arr[x + y * aw] = 4;
						} else {
							n_arr[x + y * aw] = 0;
						}
					} else {
						n_arr[x + y * aw] = xy11;
					}
				} else {
					n_arr[x + y * aw] = xy11;
				}
			}
		}

		return n_arr;
	}
}
