package com.captrojo.crwg.world.gen.noise;

import java.util.Random;

public class LegacyOctaveNoise {
	private final int octaves;
	private final boolean normalize;

	private final LegacyPerlinNoise[] noise_gens;
	private final double[][] noise_arrays;

	public LegacyOctaveNoise(final int octaves, final boolean normalize, final Random rand) {
		this(octaves, normalize);
		this.initNoiseGens(rand);
	}

	public LegacyOctaveNoise(final int octaves, final boolean normalize) {
		this.octaves = octaves;
		this.normalize = normalize;

		this.noise_gens = new LegacyPerlinNoise[octaves];
		this.noise_arrays = new double[octaves][];
	}

	public LegacyOctaveNoise initNoiseGens(final Random rand) {
		for (int i = 0; i < octaves; i++) {
			this.noise_gens[i] = new LegacyPerlinNoise(rand);
		}
		return this;
	}

	public double calcPoint(
		final int pos_x, final int pos_y, final double scale_x, final double scale_y
	) {
		double amp = 1.0;
		double freq = 1.0 / (double) this.octaves;
		double atotal = 0.0;

		double n = 0.0;

		double x0 = (double) pos_x;
		double y0 = (double) pos_y;

		for (int octave = 0; octave < this.octaves; octave++) {
			double x = x0 * (scale_x * freq);
			double y = y0 * (scale_y * freq);

			n += this.noise_gens[octave].calcPoint(x, y);

			atotal += amp;
			amp *= 0.5;
			freq *= 2.0;
		}

		atotal = (1.0 / atotal) * 0.5;
		if (this.normalize) {
			n = n * atotal + 0.5;
		}

		return n;
	}

	public double[] calcArray(
		final double[] array,
		final int pos_x,
		final int pos_y,
		final int width,
		final int height,
		final double scale_x,
		final double scale_y
	) {
		return this.calcArray(array, pos_x, pos_y, width, height, scale_x, scale_y, null);
	}

	public double[] calcArray(
		double[] array,
		final int pos_x,
		final int pos_y,
		final int width,
		final int height,
		final double scale_x,
		final double scale_y,
		final double[] selector
	) {
		int size = width * height;
		if (array == null || array.length < size) {
			array = new double[size];
		}
		for (int i = 0; i < size; i++) {
			array[i] = 0.0;
		}

		double amp = 1.0;
		double freq = 1.0 / (double) this.octaves;
		double atotal = 0.0;

		for (int octave = 0; octave < this.octaves; octave++) {
			if (selector == null) {
				this.noise_arrays[octave] = this.noise_gens[octave].calcArray(
					this.noise_arrays[octave],
					pos_x,
					pos_y,
					width,
					height,
					scale_x * freq,
					scale_y * freq
				);
			} else {
				this.noise_arrays[octave] = this.noise_gens[octave].calcArray(
					this.noise_arrays[octave],
					pos_x,
					pos_y,
					width,
					height,
					scale_x * freq,
					scale_y * freq,
					selector
				);
			}

			for (int i = 0; i < size; i++) {
				array[i] += amp * this.noise_arrays[octave][i];
			}

			atotal += amp;
			amp *= 0.5;
			freq *= 2.0;
		}

		atotal = (1.0 / atotal) * 0.5;

		if (this.normalize) {
			for (int i = 0; i < size; i++) {
				array[i] = array[i] * atotal + 0.5;
			}
		}

		return array;
	}
}
