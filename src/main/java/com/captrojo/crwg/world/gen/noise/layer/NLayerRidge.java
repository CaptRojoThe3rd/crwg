package com.captrojo.crwg.world.gen.noise.layer;

public class NLayerRidge extends NLayer {
	private final NLayer parent;

	public NLayerRidge(final NLayer parent) {
		this.parent = parent;
	}

	@Override
	public double[] generate(
		final int ax, final int ay, final int aw, final int ah, final int asize, final double[] selector
	) {
		double[] array = this.parent.generate(ax, ay, aw, ah, asize, selector);

		for (int i = 0; i < asize; i++) {
			double d = array[i];

			d = 2.0 * d - 1.0;
			d = 1.0 - Math.abs(d);
			d = d * d * d * d;

			array[i] = d;
		}

		return array;
	}
}
