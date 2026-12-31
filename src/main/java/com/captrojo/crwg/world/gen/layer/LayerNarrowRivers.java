package com.captrojo.crwg.world.gen.layer;

import com.captrojo.crwg.util.cache.ArrayCaches;
import com.captrojo.crwg.world.gen.data.GConst;

public class LayerNarrowRivers extends Layer<int[], int[]> {
	public LayerNarrowRivers(final ArrayCaches caches, final Layer<int[], ?> parent) {
		super(caches, parent);
	}

	@Override
	public int[] generate(final int ax, final int ay, final int aw, final int ah) {
		int p_ax = ax - 1;
		int p_ay = ay - 1;
		int p_aw = aw + 2;
		int p_ah = ah + 2;
		int[] p_arr = this.parent.generate(p_ax, p_ay, p_aw, p_ah);
		int[] n_arr = this.getIntArray(aw * ah);

		for (int x = 0; x < aw; x++) {
			for (int y = 0; y < ah; y++) {
				int p_idx = (x + 1) + ((y + 1) * p_aw);
				int n_idx = x + (y * aw);

				int pc = p_arr[p_idx];

				if (pc != GConst.RIVERS) {
					n_arr[n_idx] = pc;
					continue;
				}

				int pn = p_arr[p_idx - p_aw];
				int ps = p_arr[p_idx + p_aw];
				int pw = p_arr[p_idx - 1];
				int pe = p_arr[p_idx + 1];

				n_arr[n_idx] = calc(GConst.RIVERS, pn, ps, pw, pe, pc);
			}
		}

		return n_arr;
	}

	private static int calc(
		final int tgt, final int pn, final int ps, final int pw, final int pe, final int pc
	) {
		/* @formatter:off */
		return (pn != tgt && pn == ps) || (pw != tgt && pw == pe)
			? pc
			: (pn != tgt && (pn == pw || pn == pe))
				? pn
				: (ps != tgt && ps == pw || ps == pe)
					? ps
					: (pw != tgt && (pw == pn || pw == ps))
						? pw
						: (pe != tgt && (pe == pn || pe == ps))
							? pe
							: (pn != tgt)
								? pn
								: (ps != tgt)
									? ps
									: (pw != tgt)
										? pw
										: (pe != tgt)
											? pe
											: pc;
		/* @formatter:on */
	}
}
