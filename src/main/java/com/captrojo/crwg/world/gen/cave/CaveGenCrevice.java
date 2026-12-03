package com.captrojo.crwg.world.gen.cave;

import java.util.Random;

import com.captrojo.crwg.util.MathUtil;
import com.captrojo.crwg.util.YVals;
import com.captrojo.crwg.world.gen.data.GenArrays;

import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.world.gen.NoiseGeneratorOctaves;

public class CaveGenCrevice extends CaveGenBase {
	{
		this.use_mapgen = false;
	}

	private final NoiseGeneratorOctaves noise_crevice;
	private final NoiseGeneratorOctaves noise_select;

	private double[] arr_crevice;
	private double[] arr_select;

	public CaveGenCrevice(final Random rand) {
		this.noise_crevice = new NoiseGeneratorOctaves(rand, 4);
		this.noise_select = new NoiseGeneratorOctaves(rand, 3);
	}

	@Override
	public void generate(
		final World world,
		final int r_chunk_x,
		final int r_chunk_z,
		final int chunk_x,
		final int chunk_z,
		final GenArrays arrays
	) {
		int nx0_crv = chunk_x << 2;
		int nz0_crv = chunk_z << 2;
		int nx0_sel = chunk_x << 1;
		int nz0_sel = chunk_z << 1;

		this.arr_crevice = this.noise_crevice.generateNoiseOctaves(
			this.arr_crevice,
			nx0_crv, 1, nz0_crv,
			5, 65, 5,
			0.25, 0.5, 0.25
		);
		this.arr_select = this.noise_select.generateNoiseOctaves(
			this.arr_select,
			nx0_sel, 1, nz0_sel,
			3, 65, 3,
			0.3, 0.3, 0.3
		);

		for (int cx = 0; cx < 16; cx++) {
			for (int cz = 0; cz < 16; cz++) {
				int xz_idx = cx | (cz << 4);
				int gnd_h = arrays.gnd_height_map[xz_idx];
				for (int cy = 5; cy < 512; cy++) {
					double d_offs;
					int a = cy - YVals.SEA_LVL_H;
					if (a <= 0) {
						d_offs = 0.0;
					} else {
						d_offs = (double) a / 384.0 * 0.333;
					}
					double d_req = 0.666 - d_offs;
					double d_req_lax = d_req + 0.075;

					double dx0z0y0, dx0z0y1, dx0z1y0, dx0z1y1;
					double dx1z0y0, dx1z0y1, dx1z1y0, dx1z1y1;
					double dx0z0, dx0z1, dx1z0, dx1z1;
					double dx0, dx1;
					double d;

					int ny = cy >> 3;
					int nx_crv = cx >> 2;
					int nz_crv = cz >> 2;
					int nx_sel = cx >> 3;
					int nz_sel = cz >> 3;
					int crv_idx = ny + (nz_crv * 65) + (nx_crv * 5 * 65);
					int sel_idx = ny + (nz_sel * 65) + (nx_sel * 3 * 65);

					int interp_y = cy & 7;
					int interp_x_crv = cx & 3;
					int interp_z_crv = cz & 3;
					int interp_x_sel = cx & 7;
					int interp_z_sel = cz & 7;

					dx0z0y0 = this.arr_select[sel_idx];
					dx0z0y1 = this.arr_select[sel_idx + 1];
					dx0z1y0 = this.arr_select[sel_idx + 65];
					dx0z1y1 = this.arr_select[sel_idx + 65 + 1];
					dx1z0y0 = this.arr_select[sel_idx + 195];
					dx1z0y1 = this.arr_select[sel_idx + 195 + 1];
					dx1z1y0 = this.arr_select[sel_idx + 195 + 65];
					dx1z1y1 = this.arr_select[sel_idx + 195 + 65 + 1];

					dx0z0 = MathUtil.lerp_d8_i(dx0z0y0, dx0z0y1, interp_y);
					dx0z1 = MathUtil.lerp_d8_i(dx0z1y0, dx0z1y1, interp_y);
					dx1z0 = MathUtil.lerp_d8_i(dx1z0y0, dx1z0y1, interp_y);
					dx1z1 = MathUtil.lerp_d8_i(dx1z1y0, dx1z1y1, interp_y);

					dx0 = MathUtil.lerp_d8_i(dx0z0, dx0z1, interp_z_sel);
					dx1 = MathUtil.lerp_d8_i(dx1z0, dx1z1, interp_z_sel);

					d = MathUtil.lerp_d8_i(dx0, dx1, interp_x_sel);
					boolean air = (d > 2.25);
					boolean water = (d < -3.25);
					boolean stone = (d >= -3.25 && d < -3.0);

					if (!water && !air && !stone) {
						continue;
					} else if (water && cy > (gnd_h - 8)) {
						continue;
					} else if (air && gnd_h < 130 && cy > (gnd_h - 6)) {
						continue;
					} else if (stone && cy > gnd_h) {
						continue;
					}

					dx0z0y0 = this.arr_crevice[crv_idx];
					dx0z0y1 = this.arr_crevice[crv_idx + 1];
					dx0z1y0 = this.arr_crevice[crv_idx + 65];
					dx0z1y1 = this.arr_crevice[crv_idx + 65 + 1];
					dx1z0y0 = this.arr_crevice[crv_idx + 325];
					dx1z0y1 = this.arr_crevice[crv_idx + 325 + 1];
					dx1z1y0 = this.arr_crevice[crv_idx + 325 + 65];
					dx1z1y1 = this.arr_crevice[crv_idx + 325 + 65 + 1];

					dx0z0 = MathUtil.lerp_d8_i(dx0z0y0, dx0z0y1, interp_y);
					dx0z1 = MathUtil.lerp_d8_i(dx0z1y0, dx0z1y1, interp_y);
					dx1z0 = MathUtil.lerp_d8_i(dx1z0y0, dx1z0y1, interp_y);
					dx1z1 = MathUtil.lerp_d8_i(dx1z1y0, dx1z1y1, interp_y);

					dx0 = MathUtil.lerp_d4_i(dx0z0, dx0z1, interp_z_crv);
					dx1 = MathUtil.lerp_d4_i(dx1z0, dx1z1, interp_z_crv);

					d = MathUtil.lerp_d4_i(dx0, dx1, interp_x_crv);

					int idx = xz_idx | (cy << 8);

					if (d > d_req || d < -d_req) {
						if ((d > d_req_lax || d < -d_req_lax) && water) {
							arrays.ablock[idx] = Blocks.stone;
						}
						continue;
					}

					if (air) {
						this.dig(arrays, idx, cy);
					} else if (water) {
						if (arrays.ablock[idx] != Blocks.air) {
							arrays.ablock[idx] = Blocks.water;
						} else {
							arrays.ablock[idx] = Blocks.stone;
						}
					} else if (stone) {
						arrays.ablock[idx] = Blocks.stone;
					}
				}
			}
		}
	}
}
