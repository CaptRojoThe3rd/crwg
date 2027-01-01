package com.captrojo.crwg.world.gen.layer;

import com.captrojo.crwg.util.cache.ArrayCaches;
import com.captrojo.crwg.world.gen.data.GConst;

public final class LayerInitLandType extends Layer<int[], int[]> {
	public LayerInitLandType(ArrayCaches caches, Layer<int[], ?> parent) {
		super(caches, parent);
	}

	@Override
	public int[] generate(int ax, int ay, int aw, int ah) {
		int[] arr = this.parent.generate(ax, ay, aw, ah);
		int asize = aw * ah;
		for (int i = 0; i < asize; i++) {
			arr[i] = (arr[i] == 0) ? GConst.SHALLOWOCEAN : GConst.LOWLANDS;
		}
		return arr;
	}
}
