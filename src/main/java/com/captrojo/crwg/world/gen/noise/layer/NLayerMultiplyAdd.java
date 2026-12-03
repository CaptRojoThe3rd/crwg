package com.captrojo.crwg.world.gen.noise.layer;

public class NLayerMultiplyAdd extends NLayer {
	private final NLayer parent;
	private final double m;
	private final double a;

	public NLayerMultiplyAdd(final NLayer parent, final double m, final double a) {
		this.parent = parent;
		this.m = m;
		this.a = a;
	}

	@Override
	public double[] generate(
		final int ax, final int ay, final int aw, final int ah, final int asize, final double[] selector
	) {
		double[] array = this.parent.generate(ax, ay, aw, ah, asize, selector);

		for (int i = 0; i < asize; i++) {
			array[i] *= this.m;
			array[i] += this.a;
		}

		return array;
	}
}
