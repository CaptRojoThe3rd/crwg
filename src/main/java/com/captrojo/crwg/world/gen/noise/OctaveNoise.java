package com.captrojo.crwg.world.gen.noise;

import java.util.Random;

public class OctaveNoise implements Noise {
	final Noise[] noises;
	final int octaves;

	public OctaveNoise(final Random rand, final int octaves) {
		this.noises = new Noise[octaves];
		for (int i = 0; i < octaves; i++) {
			this.noises[i] = new PerlinNoise(rand);
		}
		this.octaves = octaves;
	}

	@Override
	public float sample(final double x, final double y, final double z) {
		float v = 0.0F;
		float amp = 1.0F;
		double freq = 1.0 / this.octaves;
		for (Noise noise : this.noises) {
			v += noise.sample(x * freq, y * freq, z * freq) * amp;
			amp *= 0.5F;
			freq *= 2.0;
		}
		return v;
	}

	@Override
	public void addToBuf(
		final NoiseBuffer buffer,
		final double x_scale,
		final double y_scale,
		final double z_scale,
		final float amplitude
	) {
		float amp = amplitude;
		double freq = 1.0 / this.octaves;
		for (Noise noise : this.noises) {
			noise.addToBuf(buffer, x_scale * freq, y_scale * freq, z_scale * freq, amp);
			amp *= 0.5F;
			freq *= 2.0;
		}
	}
}
