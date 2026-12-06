package com.captrojo.crwg.world.gen.noise.layer;

import com.captrojo.crwg.util.MathUtil;

public class NLayerLerp4x extends NLayer {
	private final NLayer parent;
	private double[] array;
	private double[] shrunken_sel;

	public NLayerLerp4x(final NLayer parent) {
		this.parent = parent;
	}

	@Override
	public double[] generate(
		final int ax, final int ay, final int aw, final int ah, final int asize, final double[] selector
	) {
		int p_ax = ax >> 2;
		int p_ay = ay >> 2;
		int p_aw = (aw >> 2) + 1;
		int p_ah = (ah >> 2) + 1;
		int p_asize = p_aw * p_ah;
		
		this.shrunken_sel = NLayer.createArrayIfNeeded(this.shrunken_sel, p_asize);
		for (int psx = 0; psx < p_aw; psx++) {
			for (int psy = 0; psy < p_ah; psy++) {
				int ps_idx = psx + (psy * p_aw);
				int gsx = psx << 2;
				int gsy = psy << 2;
				int gs_idx = gsx + (gsy * aw);
				/* The generated selector field is 16x16, and we cannot access
				 * values in the adjacent chunks. So, we will just use the
				 * values before them (those in the 16th row and 16th column).
				 * This should cause some issues with how the terrain looks, but
				 * those issues should be minor enough not to be visible.
				 */
				if (psx == (p_aw - 1)) {
					gs_idx--;
				}
				if (psy == (p_ah - 1)) {
					gs_idx -= aw;
				}

				this.shrunken_sel[ps_idx] = selector[gs_idx];
			}
		}
		
		double[] p_arr = this.parent.generate(p_ax, p_ay, p_aw, p_ah, p_asize, this.shrunken_sel);
		
		double[] n_arr = NLayer.createArrayIfNeeded(this.array, asize);

		for (int px = 0; px < (p_aw - 1); px++) {
			for (int py = 0; py < (p_ah - 1); py++) {
				int p_idx = px + (py * p_aw);

				double px0y0 = p_arr[p_idx];
				double px1y0 = p_arr[p_idx + 1];
				double px0y1 = p_arr[p_idx + p_aw];
				double px1y1 = p_arr[p_idx + p_aw + 1];
				double py0, py1;

				for (int snx = 0; snx < 4; snx++) {
					py0 = MathUtil.lerp_d4_i(px0y0, px1y0, snx);
					py1 = MathUtil.lerp_d4_i(px0y1, px1y1, snx);
					for (int sny = 0; sny < 4; sny++) {
						int nx = (px << 2) | snx;
						int ny = (py << 2) | sny;
						int n_idx = nx + (ny * aw);
						n_arr[n_idx] = MathUtil.lerp_d4_i(py0, py1, sny);
					}
				}
			}
		}

		return n_arr;
	}
}
