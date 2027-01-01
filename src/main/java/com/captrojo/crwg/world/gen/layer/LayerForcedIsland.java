package com.captrojo.crwg.world.gen.layer;

import com.captrojo.crwg.util.cache.ArrayCaches;
import com.captrojo.crwg.world.gen.data.GConst;

public final class LayerForcedIsland extends Layer<int[], int[]> {
	public LayerForcedIsland(ArrayCaches caches, Layer<int[], ?> parent) {
		super(caches, 0L, parent);
	}

	@Override
	public int[] generate(int ax, int ay, int aw, int ah) {
		int[] arr = this.parent.generate(ax, ay, aw, ah);
		if (ax == 0 && ay == 0) {
			arr[0] = GConst.ISLAND;
		}
		return arr;
	}
}
