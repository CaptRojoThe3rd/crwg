package com.captrojo.crwg.util.cache;

public class ByteArrayCache extends ArrayCache<byte[]> {
	public ByteArrayCache(
		final int min_small_cache_len,
		final int min_large_cache_len,
		final int small_array_size,
		final int starting_large_array_size
	) {
		super(min_small_cache_len, min_large_cache_len, small_array_size, starting_large_array_size);
	}

	@Override
	protected byte[] createArray(final int size) {
		return new byte[size];
	}
}
