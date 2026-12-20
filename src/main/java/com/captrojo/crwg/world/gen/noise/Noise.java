package com.captrojo.crwg.world.gen.noise;

public interface Noise {
	default float sample(double x, double y) {
		return this.sample(x, 0.0, y);
	}

	float sample(double x, double y, double z);

	void addToBuf(
		NoiseBuffer buffer, double x_scale, double y_scale, double z_scale, float amplitude
	);
}
