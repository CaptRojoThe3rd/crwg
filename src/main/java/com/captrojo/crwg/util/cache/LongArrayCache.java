package com.captrojo.crwg.util.cache;

public final class LongArrayCache extends ArrayCache<long[]> {
	public LongArrayCache(
		final int min_small_cache_len,
		final int min_large_cache_len,
		final int small_array_size,
		final int starting_large_array_size
	) {
		super(min_small_cache_len, min_large_cache_len, small_array_size, starting_large_array_size);
	}

	@Override
	protected long[] createArray(final int size) {
		return new long[size];
	}
}
