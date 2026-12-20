package com.captrojo.crwg.world.gen.layer;

import com.captrojo.crwg.util.cache.ArrayCaches;
import com.captrojo.crwg.world.gen.data.GConst;

public final class LayerTuneUp extends Layer<int[], int[]> {
	public LayerTuneUp(final ArrayCaches caches, final Layer<int[], ?> parent) {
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
		int[] pvals = this.getIntArray(9);

		for (int x = 0; x < aw; x++) {
			for (int y = 0; y < ah; y++) {
				int p_idx = (x + 1) + ((y + 1) * p_aw);
				int n_idx = x + (y * aw);

				int px0y0 = p_arr[p_idx - p_aw - 1];
				int px1y0 = p_arr[p_idx - p_aw];
				int px2y0 = p_arr[p_idx - p_aw + 1];
				int px0y1 = p_arr[p_idx - 1];
				int px1y1 = p_arr[p_idx];
				int px2y1 = p_arr[p_idx + 1];
				int px0y2 = p_arr[p_idx + p_aw - 1];
				int px1y2 = p_arr[p_idx + p_aw];
				int px2y2 = p_arr[p_idx + p_aw + 1];
				pvals[0] = px0y0;
				pvals[1] = px1y0;
				pvals[2] = px2y0;
				pvals[3] = px0y1;
				pvals[4] = px1y1;
				pvals[5] = px2y1;
				pvals[6] = px0y2;
				pvals[7] = px1y2;
				pvals[8] = px2y2;

				n_arr[n_idx] = px1y1;

				if (px1y1 == GConst.MOUNTAINS) {
					for (int i = 0; i < 9; i++) {
						int p = pvals[i];
						if (
							p == GConst.LAKES
							|| p == GConst.WETLANDS
							|| p == GConst.RIVERS
						) {
							n_arr[n_idx] = GConst.FOOTHILLS;
							break;
						}
					}
				} else if (px1y1 == GConst.RIVERS) {
					int b = 0;
					for (int i = 0; i < 9; i++) {
						if (pvals[i] == GConst.BEACH) {
							b++;
						}
					}
					if (b < 2) {
						if (
							(px0y1 == GConst.SHALLOWOCEAN && px2y1 >= GConst.BEACH)
							|| (px2y1 == GConst.SHALLOWOCEAN && px0y1 >= GConst.BEACH)
							|| (px1y0 == GConst.SHALLOWOCEAN && px1y2 >= GConst.BEACH)
							|| (px1y2 == GConst.SHALLOWOCEAN && px1y0 >= GConst.BEACH)
						) {
							n_arr[n_idx] = GConst.BEACH;
						}
					}
				} else if (px1y1 == GConst.PLATEAUS) {
					for (int i = 0; i < 9; i++) {
						int p = pvals[i];
						if (p == GConst.RIVERS) {
							n_arr[n_idx] = GConst.LOWLANDS;
							break;
						}
					}
				}
			}
		}

		return n_arr;
	}
}
