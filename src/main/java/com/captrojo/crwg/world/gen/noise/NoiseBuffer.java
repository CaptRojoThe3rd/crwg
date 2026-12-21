package com.captrojo.crwg.world.gen.noise;

import java.util.Arrays;

public final class NoiseBuffer {
	private final float[] array;

	public final int x_size;
	public final int y_size;
	public final int z_size;
	public final int x_step;
	public final int y_step;
	public final int z_step;

	public final int y_inc;

	private int x_pos;
	private int y_pos;
	private int z_pos;

	public NoiseBuffer(
		final int w, final int h, final int l, final int x_step, final int y_step, final int z_step
	) {
		this.array = new float[w * h * l];
		this.x_size = w;
		this.y_size = h;
		this.z_size = l;
		this.x_step = x_step;
		this.y_step = y_step;
		this.z_step = z_step;
		this.y_inc = w * l;
	}

	public void add(final int idx, final float val) {
		this.array[idx] += val;
	}

	public void set(final int idx, final float val) {
		this.array[idx] = val;
	}

	public float get(final int idx) {
		return this.array[idx];
	}

	public void fill(final float val) {
		Arrays.fill(this.array, val);
	}

	public void setPosAndClear(final int x, final int z) {
		this.x_pos = x;
		this.y_pos = 0;
		this.z_pos = z;
		this.fill(0.0F);
	}

	public void setPosAndClear(final int x, final int y, final int z) {
		this.x_pos = x;
		this.y_pos = y;
		this.z_pos = z;
		this.fill(0.0F);
	}
	
	public void setPosAndFill(final int x, final int z, final float val) {
		this.x_pos = x;
		this.y_pos = 0;
		this.z_pos = z;
		this.fill(val);
	}

	public void setPosAndFill(final int x, final int y, final int z, final float val) {
		this.x_pos = x;
		this.y_pos = y;
		this.z_pos = z;
		this.fill(val);
	}

	public float[] array() {
		return this.array;
	}

	public int x_pos(final int ix) {
		return this.x_pos + ix * this.x_step;
	}

	public int y_pos(final int iy) {
		return this.y_pos + iy * this.y_step;
	}

	public int z_pos(final int iz) {
		return this.z_pos + iz * this.z_step;
	}
}
