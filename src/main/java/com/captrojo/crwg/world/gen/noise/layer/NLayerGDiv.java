package com.captrojo.crwg.world.gen.noise.layer;

import net.minecraft.world.gen.layer.GenLayer;

public class NLayerGDiv extends NLayer {
	private final GenLayer parent;
	private double[] array;

	private final double divider;

	/* for optimization purposes */
	public double total_encountered;

	public NLayerGDiv(final GenLayer parent, final double divider) {
		this.parent = parent;
		this.divider = divider;
	}

	public void resetEncountered() {
		this.total_encountered = 0.0;
	}

	public boolean didWeEncounterAnything() {
		return (this.total_encountered > 0.0);
	}

	@Override
	public double[] generate(
		final int ax, final int ay, final int aw, final int ah, final int asize, final double[] selector
	) {
		int[] i_arr = this.parent.getInts(ax, ay, aw, ah);

		if (this.array == null || this.array.length < asize) {
			this.array = new double[asize];
		}

		this.total_encountered = 0.0;
		for (int i = 0; i < asize; i++) {
			double d = ((double) i_arr[i]) / this.divider;
			this.array[i] = d;
			this.total_encountered += d;
		}

		return this.array;
	}
}
