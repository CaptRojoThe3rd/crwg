package com.captrojo.crwg.world.gen.noise.layer;

public class NLayerAdd extends NLayer {
	private final NLayer layer1;
	private final NLayer layer2;

	public NLayerAdd(final NLayer layer1, final NLayer layer2) {
		this.layer1 = layer1;
		this.layer2 = layer2;
	}

	@Override
	public double[] generate(
		final int ax, final int ay, final int aw, final int ah, final int asize, final double[] selector
	) {
		double[] array1 = this.layer1.generate(ax, ay, aw, ah, asize, selector);
		double[] array2 = this.layer2.generate(ax, ay, aw, ah, asize, selector);

		for (int i = 0; i < asize; i++) {
			array1[i] += array2[i];
		}

		return array1;
	}
}
