package com.captrojo.crwg.world.gen.layer;

import java.util.Arrays;

import com.captrojo.crwg.util.cache.ArrayCaches;

public final class LayerConst extends Layer<int[], Object> {
	private final int value;

	public LayerConst(ArrayCaches caches, int value) {
		super(caches);
		this.value = value;
	}

	@Override
	public int[] generate(int ax, int ay, int aw, int ah) {
		int[] arr = this.getIntArray(aw * ah);
		Arrays.fill(arr, 0, aw * ah, this.value);
		return arr;
	}
}
