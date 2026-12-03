package com.captrojo.crwg.world.gen.noise.layer;

public abstract class NLayer {
	public abstract double[] generate(int ax, int ay, int aw, int ah, int asize, double[] selector);

	protected double[] createArrayIfNeeded(final double[] array, final int asize) {
		if (array == null || array.length < asize) {
			return new double[asize];
		}
		return array;
	}
}
