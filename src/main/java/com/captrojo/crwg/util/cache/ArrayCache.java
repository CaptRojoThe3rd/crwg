package com.captrojo.crwg.util.cache;

import java.util.ArrayList;

public abstract class ArrayCache<A> {
	private final ArrayList<A> free_small_arrays;
	private final ArrayList<A> free_large_arrays;
	private final ArrayList<A> used_small_arrays;
	private final ArrayList<A> used_large_arrays;

	private final int min_small_cache_length;
	private final int min_large_cache_length;
	private final int small_array_size;

	private int large_array_size;

	public ArrayCache(
		final int min_small_cache_len,
		final int min_large_cache_len,
		final int small_array_size,
		final int starting_large_array_size
	) {
		this.free_small_arrays = new ArrayList<>();
		this.free_large_arrays = new ArrayList<>();
		this.used_small_arrays = new ArrayList<>();
		this.used_large_arrays = new ArrayList<>();

		this.min_small_cache_length = min_small_cache_len;
		this.min_large_cache_length = min_large_cache_len;
		this.small_array_size = small_array_size;
		this.large_array_size = starting_large_array_size;

		for (int i = 0; i < min_small_cache_len; i++) {
			this.free_small_arrays.add(this.createArray(this.small_array_size));
			this.free_large_arrays.add(this.createArray(this.large_array_size));
		}
	}

	public A getArray(final int size) {
		if (size <= this.small_array_size) {
			if (this.free_small_arrays.size() == 0) {
				A a = this.createArray(this.small_array_size);
				this.used_small_arrays.add(a);
				return a;
			}
			A a = this.free_small_arrays.remove(this.free_small_arrays.size() - 1);
			this.used_small_arrays.add(a);
			return a;
		}
		if (size > this.large_array_size) {
			this.large_array_size = size;
			this.free_large_arrays.clear();
			this.used_large_arrays.clear();
		}
		if (this.free_large_arrays.size() == 0) {
			A a = this.createArray(this.large_array_size);
			this.used_large_arrays.add(a);
			return a;
		}
		A a = this.free_large_arrays.remove(this.free_large_arrays.size() - 1);
		this.used_large_arrays.add(a);
		return a;
	}

	public void resetCache() {
		if (this.free_small_arrays.size() > this.min_small_cache_length) {
			this.free_small_arrays.remove(this.free_small_arrays.size() - 1);
		}
		if (this.free_large_arrays.size() > this.min_large_cache_length) {
			this.free_large_arrays.remove(this.free_large_arrays.size() - 1);
		}
		this.free_small_arrays.addAll(this.used_small_arrays);
		this.free_large_arrays.addAll(this.used_large_arrays);
		this.used_small_arrays.clear();
		this.used_large_arrays.clear();
	}

	protected abstract A createArray(int size);
}
