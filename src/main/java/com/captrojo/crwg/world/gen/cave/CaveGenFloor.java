package com.captrojo.crwg.world.gen.cave;

import java.util.Random;

import com.captrojo.crwg.util.MathUtil;
import com.captrojo.crwg.world.gen.data.GenArrays;
import com.captrojo.crwg.world.gen.noise.NoisePerlinFractal;

import net.minecraft.init.Blocks;
import net.minecraft.world.World;

/* Just fixes the caves hitting bedrock and creating a hard floor. */
public class CaveGenFloor extends CaveGenBase {
	{
		this.use_mapgen = false;
	}

	private final NoisePerlinFractal noise;
	private double[] arr;

	public CaveGenFloor(final Random rand) {
		this.noise = new NoisePerlinFractal(3, true, rand);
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
		int nx0 = chunk_x << 1;
		int nz0 = chunk_z << 1;
		this.arr = this.noise.calcArray(this.arr, nx0, nz0, 3, 3, 0.25, 0.25);

		for (int cx = 0; cx < 16; cx++) {
			for (int cz = 0; cz < 16; cz++) {
				int nx = cx >> 3;
				int nz = cz >> 3;
				int n_idx = nx + nz * 3;

				int interp_x = cx & 7;
				int interp_z = cz & 7;

				double dz0x0 = this.arr[n_idx];
				double dz0x1 = this.arr[n_idx + 1];
				double dz1x0 = this.arr[n_idx + 3];
				double dz1x1 = this.arr[n_idx + 3 + 1];

				double dz0 = MathUtil.lerp_d8_i(dz0x0, dz0x1, interp_x);
				double dz1 = MathUtil.lerp_d8_i(dz1x0, dz1x1, interp_x);

				double d = MathUtil.lerp_d8_i(dz0, dz1, interp_z);
				int h = (int) (d * 5.0) + 5;

				for (int cy = 5; cy < h; cy++) {
					int idx = cx | (cz << 4) | (cy << 8);
					arrays.ablock[idx] = Blocks.stone;
				}
			}
		}
	}
}
