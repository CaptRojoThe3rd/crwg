package com.captrojo.crwg.util.cache;

public final class IntArrayCache extends ArrayCache<int[]> {
	public IntArrayCache(
		final int min_small_cache_len,
		final int min_large_cache_len,
		final int small_array_size,
		final int starting_large_array_size
	) {
		super(min_small_cache_len, min_large_cache_len, small_array_size, starting_large_array_size);
	}

	@Override
	protected int[] createArray(final int size) {
		return new int[size];
	}
}
