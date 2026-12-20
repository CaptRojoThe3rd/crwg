package com.captrojo.crwg.util.cache;

import com.github.bsideup.jabel.Desugar;

@Desugar
public final record ArrayCaches(
	ByteArrayCache byte_cache,
	IntArrayCache int_cache,
	LongArrayCache long_cache
) {
	public ArrayCaches() {
		this(
			new ByteArrayCache(0, 0, 256, 0),
			new IntArrayCache(0, 0, 256, 0),
			new LongArrayCache(0, 0, 256, 0)
		);
	}

	public void resetCaches() {
		this.byte_cache.resetCache();
		this.int_cache.resetCache();
		this.long_cache.resetCache();
	}
}
