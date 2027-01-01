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

	public NoiseBuffer(int w, int h, int l, int x_step, int y_step, int z_step) {
		this.array = new float[w * h * l];
		this.x_size = w;
		this.y_size = h;
		this.z_size = l;
		this.x_step = x_step;
		this.y_step = y_step;
		this.z_step = z_step;
		this.y_inc = w * l;
	}

	public void add(int idx, float val) {
		this.array[idx] += val;
	}

	public void set(int idx, float val) {
		this.array[idx] = val;
	}

	public float get(int idx) {
		return this.array[idx];
	}

	public void fill(float val) {
		Arrays.fill(this.array, val);
	}

	public void setPosAndClear(int x, int z) {
		this.x_pos = x;
		this.y_pos = 0;
		this.z_pos = z;
		this.fill(0.0F);
	}

	public void setPosAndClear(int x, int y, int z) {
		this.x_pos = x;
		this.y_pos = y;
		this.z_pos = z;
		this.fill(0.0F);
	}
	
	public void setPosAndFill(int x, int z, float val) {
		this.x_pos = x;
		this.y_pos = 0;
		this.z_pos = z;
		this.fill(val);
	}

	public void setPosAndFill(int x, int y, int z, float val) {
		this.x_pos = x;
		this.y_pos = y;
		this.z_pos = z;
		this.fill(val);
	}

	public float[] array() {
		return this.array;
	}

	public int x_pos(int ix) {
		return this.x_pos + ix * this.x_step;
	}

	public int y_pos(int iy) {
		return this.y_pos + iy * this.y_step;
	}

	public int z_pos(int iz) {
		return this.z_pos + iz * this.z_step;
	}
}
