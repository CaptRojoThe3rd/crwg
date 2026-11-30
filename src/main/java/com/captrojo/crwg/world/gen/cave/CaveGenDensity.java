package com.captrojo.crwg.world.gen.cave;

import java.util.Random;

import com.captrojo.crwg.util.MathUtil;
import com.captrojo.crwg.util.YVals;
import com.captrojo.crwg.world.gen.data.GenArrays;
import com.captrojo.crwg.world.gen.noise.NoisePerlinFractal;

import net.minecraft.world.World;
import net.minecraft.world.gen.NoiseGeneratorOctaves;

public class CaveGenDensity extends CaveGenBase
{
	private final NoiseGeneratorOctaves noise_big;
	private final NoiseGeneratorOctaves noise_medium;
	private final NoiseGeneratorOctaves noise_small;
	private final NoiseGeneratorOctaves noise_barrier;

	private final NoisePerlinFractal noise_ceiling_a;
	private final NoisePerlinFractal noise_ceiling_b;

	private double[] arr_big;
	private double[] arr_medium;
	private double[] arr_small;
	private double[] arr_barrier;
	private double[] final_arr = new double[5 * 33 * 5];

	private double[] arr_ceiling_a;
	private double[] arr_ceiling_b;

	private int[] arr_max_height = new int[16 * 16];

	{
		this.use_mapgen = false;
	}

	public CaveGenDensity(final Random rand)
	{
		this.noise_big = new NoiseGeneratorOctaves(rand, 3);
		this.noise_medium = new NoiseGeneratorOctaves(rand, 3);
		this.noise_small = new NoiseGeneratorOctaves(rand, 3);
		this.noise_barrier = new NoiseGeneratorOctaves(rand, 3);

		this.noise_ceiling_a = new NoisePerlinFractal(4, true, rand);
		this.noise_ceiling_b = new NoisePerlinFractal(3, true, rand);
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
		int nx0 = chunk_x << 2;
		int nz0 = chunk_z << 2;

		this.arr_big = this.noise_big.generateNoiseOctaves(
			this.arr_big,
			nx0 - 1, 1, nz0 - 1,
			5, 33, 5,
			0.13, 0.13, 0.13
		);
		this.arr_medium = this.noise_medium.generateNoiseOctaves(
			this.arr_medium,
			nx0 - 1, 1, nz0 - 1,
			5, 33, 5,
			0.23, 0.23, 0.23
		);
		this.arr_small = this.noise_small.generateNoiseOctaves(
			this.arr_small,
			nx0 - 1, 1, nz0 - 1,
			5, 33, 5,
			0.33, 0.33, 0.33
		);
		this.arr_barrier = this.noise_barrier.generateNoiseOctaves(
			this.arr_barrier,
			nx0 - 1, 1, nz0 - 1,
			5, 33, 5,
			0.25, 0.075, 0.25
		);

		for (int i = 0; i < final_arr.length; i++) {
			double d = this.arr_big[i];
			d -= Math.abs(this.arr_medium[i] * 0.5);
			d -= Math.abs(this.arr_small[i] * 0.25);
			d -= Math.abs(this.arr_barrier[i]);
			this.final_arr[i] = d;
		}

		this.arr_ceiling_a = this.noise_ceiling_a.calcArray(this.arr_ceiling_a, nx0, nz0, 5, 5, 0.4, 0.4);
		this.arr_ceiling_b = this.noise_ceiling_b.calcArray(this.arr_ceiling_b, nx0, nz0, 5, 5, 0.2, 0.2);

		for (int cx = 0; cx < 16; cx++) {
			for (int cz = 0; cz < 16; cz++) {
				double dx0z0, dx0z1, dx1z0, dx1z1;
				double dx0, dx1;
				double d;

				int idx = cx | (cz << 4);

				int nx = cx >> 2;
				int nz = cz >> 2;
				int n_idx = nx + (nz * 5);

				int interp_x = cx & 3;
				int interp_z = cz & 3;

				int max_height = arrays.gnd_height_map[idx] - YVals.MIN_Y_LVL;
				max_height = Math.min(max_height, 127);

				dx0z0 = this.arr_ceiling_a[n_idx];
				dx0z1 = this.arr_ceiling_a[n_idx + 5];
				dx1z0 = this.arr_ceiling_a[n_idx + 1];
				dx1z1 = this.arr_ceiling_a[n_idx + 1 + 5];
				dx0 = MathUtil.lerp_d4_i(dx0z0, dx0z1, interp_z);
				dx1 = MathUtil.lerp_d4_i(dx1z0, dx1z1, interp_z);
				d = MathUtil.lerp_d4_i(dx0, dx1, interp_x);
				max_height -= (int) (d * 16.0);

				dx0z0 = this.arr_ceiling_b[n_idx];
				dx0z1 = this.arr_ceiling_b[n_idx + 5];
				dx1z0 = this.arr_ceiling_b[n_idx + 1];
				dx1z1 = this.arr_ceiling_b[n_idx + 1 + 5];
				dx0 = MathUtil.lerp_d4_i(dx0z0, dx0z1, interp_z);
				dx1 = MathUtil.lerp_d4_i(dx1z0, dx1z1, interp_z);
				d = MathUtil.lerp_d4_i(dx0, dx1, interp_x);
				max_height -= (int) (d * 8.0);

				this.arr_max_height[idx] = max_height;
			}
		}

		for (int cx = 0; cx < 16; cx++) {
			for (int cz = 0; cz < 16; cz++) {
				int xz_idx = cx | (cz << 4);
				for (int cy = 5; cy < 128; cy++) {
					if (cy > this.arr_max_height[xz_idx]) {
						continue;
					}

					int idx = xz_idx | (cy << 8);

					int nx = cx >> 2;
					int ny = cy >> 2;
					int nz = cz >> 2;
					int n_idx = ny + (nz * 33) + (nx * 165);

					int interp_x = cx & 3;
					int interp_y = cy & 3;
					int interp_z = cz & 3;

					double dx0z0y0 = this.final_arr[n_idx];
					double dx0z0y1 = this.final_arr[n_idx + 1];
					double dx0z1y0 = this.final_arr[n_idx + 33];
					double dx0z1y1 = this.final_arr[n_idx + 33 + 1];
					double dx1z0y0 = this.final_arr[n_idx + 165];
					double dx1z0y1 = this.final_arr[n_idx + 165 + 1];
					double dx1z1y0 = this.final_arr[n_idx + 165 + 33];
					double dx1z1y1 = this.final_arr[n_idx + 165 + 33 + 1];

					double dx0z0 = MathUtil.lerp_d4_i(dx0z0y0, dx0z0y1, interp_y);
					double dx0z1 = MathUtil.lerp_d4_i(dx0z1y0, dx0z1y1, interp_y);
					double dx1z0 = MathUtil.lerp_d4_i(dx1z0y0, dx1z0y1, interp_y);
					double dx1z1 = MathUtil.lerp_d4_i(dx1z1y0, dx1z1y1, interp_y);

					double dx0 = MathUtil.lerp_d4_i(dx0z0, dx0z1, interp_z);
					double dx1 = MathUtil.lerp_d4_i(dx1z0, dx1z1, interp_z);

					double d = MathUtil.lerp_d4_i(dx0, dx1, interp_x);

					if (d > 0.0) {
						this.dig(arrays, idx, cy);
					}
				}
			}
		}
	}
}
