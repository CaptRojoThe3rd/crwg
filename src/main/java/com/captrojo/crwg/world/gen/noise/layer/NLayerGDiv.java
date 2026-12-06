package com.captrojo.crwg.world.gen.noise.layer;

import net.minecraft.world.gen.layer.GenLayer;

public class NLayerGDiv extends NLayer {
	private static double[] shrunken_array;

	public static double[] getShrunken(double[] array) {
		shrunken_array = NLayer.createArrayIfNeeded(shrunken_array, 25);
		shrunken_array[0] = array[0];
		shrunken_array[1] = array[4];
		shrunken_array[2] = array[8];
		shrunken_array[3] = array[12];
		shrunken_array[4] = array[15];

		shrunken_array[5] = array[64];
		shrunken_array[6] = array[68];
		shrunken_array[7] = array[72];
		shrunken_array[8] = array[76];
		shrunken_array[9] = array[79];

		shrunken_array[10] = array[128];
		shrunken_array[11] = array[132];
		shrunken_array[12] = array[136];
		shrunken_array[13] = array[140];
		shrunken_array[14] = array[143];

		shrunken_array[15] = array[192];
		shrunken_array[16] = array[196];
		shrunken_array[17] = array[200];
		shrunken_array[18] = array[204];
		shrunken_array[19] = array[207];

		shrunken_array[20] = array[240];
		shrunken_array[21] = array[244];
		shrunken_array[22] = array[248];
		shrunken_array[23] = array[252];
		shrunken_array[24] = array[255];

		return shrunken_array;
	}
	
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
