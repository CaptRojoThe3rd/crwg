package com.captrojo.crwg.world.gen.oldlayer;

import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;

public class GenLayerAverage extends GenLayer {
	public GenLayerAverage(
		final long base_seed, final GenLayer parent
	) {
		super(base_seed);
		this.parent = parent;
	}

	@Override
	public int[] getInts(final int ax, final int ay, final int aw, final int ah) {
		int p_ax = ax - 1;
		int p_ay = ay - 1;
		int p_aw = aw + 2;
		int p_ah = ah + 2;
		int[] p_arr = this.parent.getInts(p_ax, p_ay, p_aw, p_ah);

		int[] n_arr = IntCache.getIntCache(aw * ah);

		for (int x = 0; x < aw; x++) {
			for (int y = 0; y < ah; y++) {
				int p_idx = (x + 1) + ((y + 1) * p_aw);
				int n_idx = x + (y * aw);

				int xy00 = p_arr[p_idx - p_aw - 1];
				int xy10 = p_arr[p_idx - p_aw];
				int xy20 = p_arr[p_idx - p_aw + 1];
				int xy01 = p_arr[p_idx - 1];
				int xy11 = p_arr[p_idx];
				int xy21 = p_arr[p_idx + 1];
				int xy02 = p_arr[p_idx + p_aw - 1];
				int xy12 = p_arr[p_idx + p_aw];
				int xy22 = p_arr[p_idx + p_aw + 1];

				int sum = xy00 + xy10 + xy20 + xy01 + xy11 + xy21 + xy02 + xy12 + xy22;
				n_arr[n_idx] = sum / 9;
			}
		}

		return n_arr;
	}
}
