package com.captrojo.crwg.util.cache;

public class ByteArrayCache extends ArrayCache<byte[]> {
	public ByteArrayCache(
		int min_small_cache_len,
		int min_large_cache_len,
		int small_array_size,
		int starting_large_array_size
	) {
		super(min_small_cache_len, min_large_cache_len, small_array_size, starting_large_array_size);
	}

	@Override
	protected byte[] createArray(int size) {
		return new byte[size];
	}
}
