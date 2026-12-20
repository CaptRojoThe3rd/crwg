package com.captrojo.crwg.world.gen.layer;

import com.captrojo.crwg.util.cache.ArrayCaches;

public final class LayerFuzzyZoom extends Layer<int[], int[]> {
	public LayerFuzzyZoom(
		final ArrayCaches caches, final long base_seed, final Layer<int[], ?> parent
	) {
		super(caches, base_seed, parent);
	}

	@Override
	public int[] generate(final int ax, final int ay, final int aw, final int ah) {
		int p_ax = ax >> 1;
		int p_ay = ay >> 1;
		int p_aw = (aw >> 1) + 2;
		int p_ah = (ah >> 1) + 2;
		int[] p_arr = this.parent.generate(p_ax, p_ay, p_aw, p_ah);

		int i_aw = p_aw - 1 << 1;
		int i_ah = p_ah - 1 << 1;
		int[] i_arr = this.getIntArray(i_aw * i_ah);

		int i;
		for (int y = 0; y < p_ah - 1; y++) {
			i = (y << 1) * i_aw;
			int xy00 = p_arr[y * p_aw];
			int xy01 = p_arr[(y + 1) * p_aw];

			for (int x = 0; x < p_aw - 1; x++) {
				this.initChunkSeed(x + p_ax << 1, y + p_ay << 1);
				int xy10 = p_arr[x + 1 + (y * p_aw)];
				int xy11 = p_arr[x + 1 + ((y + 1) * p_aw)];
				i_arr[i] = xy00;
				i_arr[i++ + i_aw] = this.selectRand(xy00, xy01);
				i_arr[i] = this.selectRand(xy00, xy10);
				i_arr[i++ + i_aw] = this.selectRand(xy00, xy10, xy01, xy11);
				xy00 = xy10;
				xy01 = xy11;
			}
		}

		int[] n_arr = this.getIntArray(aw * ah);
		for (i = 0; i < ah; i++) {
			System.arraycopy(i_arr, (i + (ay & 1)) * i_aw + (ax & 1), n_arr, i * aw, aw);
		}
		return n_arr;
	}
}
