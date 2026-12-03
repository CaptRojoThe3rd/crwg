package com.captrojo.crwg.world.gen.noise.layer;

import com.captrojo.crwg.world.gen.noise.NoisePerlinFractal;

import java.util.Random;

public class NLayer2DNoise extends NLayer {
	private final boolean apply_multiplier;
	private final double multiplier;

	private final NoisePerlinFractal noise_gen;
	private final double scale_x;
	private final double scale_y;

	private double[] noise_array;

	public NLayer2DNoise(
		final Random rand,
		final int octaves,
		final boolean normalize,
		final double scale_x,
		final double scale_y
	) {
		this(rand, octaves, normalize, scale_x, scale_y, 1.0);
	}

	public NLayer2DNoise(
		final Random rand,
		final int octaves,
		final boolean normalize,
		final double scale_x,
		final double scale_y,
		final double multiplier
	) {
		this.multiplier = multiplier;
		this.apply_multiplier = (multiplier != 1.0);

		this.noise_gen = (new NoisePerlinFractal(octaves, normalize)).initNoiseGens(rand);
		this.scale_x = scale_x;
		this.scale_y = scale_y;
	}

	protected NoisePerlinFractal createNoiseGen(
		final int octaves, final boolean normalize, final Random rand
	) {
		return (new NoisePerlinFractal(octaves, normalize)).initNoiseGens(rand);
	}

	@Override
	public double[] generate(
		final int ax, final int ay, final int aw, final int ah, final int asize, final double[] selector
	) {
		this.noise_array = this.noise_gen.calcArray(
			this.noise_array, ax, ay, aw, ah, this.scale_x, this.scale_y, selector
		);

		if (this.apply_multiplier) {
			for (int i = 0; i < asize; i++) {
				this.noise_array[i] *= this.multiplier;
			}
		}

		return this.noise_array;
	}
}
