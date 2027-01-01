package com.captrojo.crwg.util.cache;

public final class IntArrayCache extends ArrayCache<int[]> {
	public IntArrayCache(
		int min_small_cache_len,
		int min_large_cache_len,
		int small_array_size,
		int starting_large_array_size
	) {
		super(min_small_cache_len, min_large_cache_len, small_array_size, starting_large_array_size);
	}

	@Override
	protected int[] createArray(int size) {
		return new int[size];
	}
}
