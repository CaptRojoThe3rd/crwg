package com.captrojo.crwg.world.gen.layer;

import com.captrojo.crwg.util.cache.ArrayCaches;
import com.captrojo.crwg.world.gen.data.GConst;

public final class LayerLandType extends Layer<int[], int[]> {
	public LayerLandType(ArrayCaches caches, long base_seed, Layer<int[], ?> parent) {
		super(caches, base_seed, parent);
	}

	@Override
	public int[] generate(int ax, int ay, int aw, int ah) {
		int[] p_arr = this.parent.generate(ax, ay, aw, ah);

		int asize = aw * ah;
		int[] n_arr = this.getIntArray(asize);

		for (int i = 0; i < asize; i++) {
			n_arr[i] = (p_arr[i] == 0) ? GConst.SHALLOWOCEAN : GConst.LOWLANDS;
		}

		return n_arr;
	}
}
