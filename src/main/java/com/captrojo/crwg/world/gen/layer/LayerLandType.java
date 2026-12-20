package com.captrojo.crwg.world.gen.layer;

import com.captrojo.crwg.util.cache.ArrayCaches;
import com.captrojo.crwg.world.gen.data.GConst;

public final class LayerLandType extends Layer<int[], int[]> {
	public LayerLandType(
		final ArrayCaches caches, final long base_seed, final Layer<int[], ?> parent
	) {
		super(caches, base_seed, parent);
	}

	@Override
	public int[] generate(final int ax, final int ay, final int aw, final int ah) {
		int[] p_arr = this.parent.generate(ax, ay, aw, ah);

		int asize = aw * ah;
		int[] n_arr = this.getIntArray(asize);

		for (int i = 0; i < asize; i++) {
			n_arr[i] = (p_arr[i] == 0) ? GConst.SHALLOWOCEAN : GConst.LOWLANDS;
		}

		return n_arr;
	}
}
