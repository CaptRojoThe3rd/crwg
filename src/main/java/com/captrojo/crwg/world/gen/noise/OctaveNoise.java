package com.captrojo.crwg.world.gen.noise;

import java.util.Random;

public class OctaveNoise implements Noise {
	final Noise[] noises;
	final int octaves;

	public OctaveNoise(Random rand, int octaves) {
		this.noises = new Noise[octaves];
		for (int i = 0; i < octaves; i++) {
			this.noises[i] = new PerlinNoise(rand);
		}
		this.octaves = octaves;
	}

	@Override
	public float sample(double x, double y, double z) {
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
		NoiseBuffer buffer, double x_scale, double y_scale, double z_scale, float amplitude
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
