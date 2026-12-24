package com.captrojo.crwg.world.gen.layer;

import com.captrojo.crwg.util.cache.ArrayCaches;
import com.captrojo.crwg.world.gen.data.GConst;

public final class LayerRiverMix extends Layer<int[], int[]> {
	private final Layer<int[], ?> river;

	public LayerRiverMix(
		final ArrayCaches caches,
		final Layer<int[], ?> parent,
		final Layer<int[], ?> river
	) {
		super(caches, parent);
		this.river = river;
	}

	@Override
	public int[] generate(final int ax, final int ay, final int aw, final int ah) {
		int[] p_arr = this.parent.generate(ax, ay, aw, ah);
		int[] r_arr = this.river.generate(ax, ay, aw, ah);

		int asize = aw * ah;
		int[] n_arr = this.getIntArray(asize);

		for (int i = 0; i < asize; i++) {
			n_arr[i] = p_arr[i];
			if (
				r_arr[i] == GConst.WATER
				&& p_arr[i] > GConst.SHALLOWOCEAN
				&& (p_arr[i] < GConst.MOUNTAINS || p_arr[i] == GConst.PLATEAUS)
			) {
				n_arr[i] = GConst.RIVERS;
			}
		}

		return n_arr;
	}

	@Override
	public void setWorldSeed(final long world_seed) {
		super.setWorldSeed(world_seed);
		this.river.setWorldSeed(world_seed);
	}
}
