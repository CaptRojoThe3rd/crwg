package com.captrojo.crwg.world.gen.cave;

import java.util.Random;

import com.captrojo.crwg.util.MathUtil;
import com.captrojo.crwg.world.gen.data.PreChunkData;
import com.captrojo.crwg.world.gen.noise.NoiseBuffer;
import com.captrojo.crwg.world.gen.noise.OctaveNoise;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public final class CaveGenDensity extends CaveGenBase {
	private final OctaveNoise noise_big;
	private final OctaveNoise noise_medium;
	private final OctaveNoise noise_small;
	private final OctaveNoise noise_barrier;
	private final NoiseBuffer buf_big;
	private final NoiseBuffer buf_medium;
	private final NoiseBuffer buf_small;
	private final NoiseBuffer buf_barrier;

	private final OctaveNoise noise_ceiling_a;
	private final OctaveNoise noise_ceiling_b;
	private final NoiseBuffer buf_ceiling_a;
	private final NoiseBuffer buf_ceiling_b;

	private float[] final_arr = new float[5 * 33 * 5];
	private int[] arr_max_height = new int[16 * 16];
	private int[] arr_max_height_coarse = new int[4 * 4];

	{
		this.use_mapgen = false;
	}

	public CaveGenDensity(final Random rand) {
		this.noise_big = new OctaveNoise(rand, 3);
		this.noise_medium = new OctaveNoise(rand, 3);
		this.noise_small = new OctaveNoise(rand, 3);
		this.noise_barrier = new OctaveNoise(rand, 3);
		this.buf_big = new NoiseBuffer(5, 33, 5, 4, 8, 4);
		this.buf_medium = new NoiseBuffer(5, 33, 5, 4, 8, 4);
		this.buf_small = new NoiseBuffer(5, 33, 5, 4, 8, 4);
		this.buf_barrier = new NoiseBuffer(5, 33, 5, 4, 8, 4);

		this.noise_ceiling_a = new OctaveNoise(rand, 3);
		this.noise_ceiling_b = new OctaveNoise(rand, 2);
		this.buf_ceiling_a = new NoiseBuffer(5, 1, 5, 4, 1, 4);
		this.buf_ceiling_b = new NoiseBuffer(5, 1, 5, 4, 1, 4);
	}

	@Override
	public void generate(
		final World world,
		final int r_chunk_x,
		final int r_chunk_z,
		final int chunk_x,
		final int chunk_z,
		final PreChunkData data
	) {
		final Block[] ablock = data.block_arr();
		int cx0 = chunk_x << 4;
		int cz0 = chunk_z << 4;

		this.buf_big.setPosAndClear(cx0, cz0);
		this.buf_medium.setPosAndClear(cx0, cz0);
		this.buf_small.setPosAndClear(cx0, cz0);
		this.buf_barrier.setPosAndClear(cx0, cz0);
		this.noise_big.addToBuf(this.buf_big, 0.03, 0.03, 0.03, 1.0F);
		this.noise_medium.addToBuf(this.buf_medium, 0.06, 0.06, 0.06, 0.5F);
		this.noise_small.addToBuf(this.buf_small, 0.09, 0.09, 0.09, 0.25F);
		this.noise_barrier.addToBuf(this.buf_barrier, 0.07, 0.07, 0.07, 1.0F);

		for (int i = 0; i < this.final_arr.length; i++) {
			float n = this.buf_big.get(i);
			n -= Math.abs(this.buf_medium.get(i));
			n -= Math.abs(this.buf_small.get(i));
			n -= Math.abs(this.buf_barrier.get(i));
			this.final_arr[i] = n;
		}

		this.buf_ceiling_a.setPosAndFill(cx0, cz0, 0.5F);
		this.buf_ceiling_b.setPosAndFill(cx0, cz0, 0.5F);
		this.noise_ceiling_a.addToBuf(this.buf_ceiling_a, 0.025, 0.025, 0.025, 0.3F);
		this.noise_ceiling_b.addToBuf(this.buf_ceiling_b, 0.025, 0.025, 0.025, 0.3F);
		for (int ucx = 0; ucx < 4; ucx++) {
			for (int ucz = 0; ucz < 4; ucz++) {
				int n_idx = ucx + (ucz * 5);
				float a00 = this.buf_ceiling_a.get(n_idx);
				float a10 = this.buf_ceiling_a.get(n_idx + 1);
				float a01 = this.buf_ceiling_a.get(n_idx + 5);
				float a11 = this.buf_ceiling_a.get(n_idx + 6);
				float b00 = this.buf_ceiling_b.get(n_idx);
				float b10 = this.buf_ceiling_b.get(n_idx + 1);
				float b01 = this.buf_ceiling_b.get(n_idx + 5);
				float b11 = this.buf_ceiling_b.get(n_idx + 6);

				for (int lcx = 0; lcx < 4; lcx++) {
					int cx = lcx | (ucx << 2);
					float az0 = MathUtil.lerp_i4(lcx, a00, a10);
					float az1 = MathUtil.lerp_i4(lcx, a01, a11);
					float bz0 = MathUtil.lerp_i4(lcx, b00, b10);
					float bz1 = MathUtil.lerp_i4(lcx, b01, b11);

					for (int lcz = 0; lcz < 4; lcz++) {
						int cz = lcz | (ucz << 2);
						float a = MathUtil.lerp_i4(lcz, az0, az1);
						float b = MathUtil.lerp_i4(lcz, bz0, bz1);

						int max_height = data.getGndHeight(cx, cz);
						max_height = Math.min(max_height, 127);
						max_height -= (int) (a * 16.0F);
						max_height -= (int) (b * 8.0F);

						this.arr_max_height[cx | (cz << 4)] = max_height;
					}
				}
				
				int c_idx = ucx | (ucz << 2);
				int idx = ucz << 2 | (ucz << 6);
				this.arr_max_height_coarse[c_idx] = this.arr_max_height[idx] + 8;
			}
		}

		for (int ucx = 0; ucx < 4; ucx++) {
			for (int ucz = 0; ucz < 4; ucz++) {
				int n_xz = ucx + (ucz * 5);
				for (int ucy = 0; ucy < 32; ucy++) {
					if (this.arr_max_height_coarse[ucx | (ucz << 2)] < ucy) {
						continue;
					}
					int n_idx = n_xz + (ucy * 25);
					float xyz000 = this.final_arr[n_idx];
					float xyz100 = this.final_arr[n_idx + 1];
					float xyz010 = this.final_arr[n_idx + 25];
					float xyz110 = this.final_arr[n_idx + 26];
					float xyz001 = this.final_arr[n_idx + 5];
					float xyz101 = this.final_arr[n_idx + 6];
					float xyz011 = this.final_arr[n_idx + 30];
					float xyz111 = this.final_arr[n_idx + 31];
					for (int lcx = 0; lcx < 4; lcx++) {
						int cx = lcx | (ucx << 2);
						float yz00 = MathUtil.lerp_i4(lcx, xyz000, xyz100);
						float yz10 = MathUtil.lerp_i4(lcx, xyz010, xyz110);
						float yz01 = MathUtil.lerp_i4(lcx, xyz001, xyz101);
						float yz11 = MathUtil.lerp_i4(lcx, xyz011, xyz111);
						for (int lcz = 0; lcz < 4; lcz++) {
							int cz = lcz | (ucz << 2);
							float y0 = MathUtil.lerp_i4(lcz, yz00, yz01);
							float y1 = MathUtil.lerp_i4(lcz, yz10, yz11);
							for (int lcy = 0; lcy < 8; lcy++) {
								int cy = lcy | (ucy << 3);
								if (this.arr_max_height[cx | (cz << 4)] < cy) {
									continue;
								}
								float n = MathUtil.lerp_i8(lcy, y0, y1);
								if (n > 0.0F) {
									int idx = cx | (cz << 4) | (cy << 8);
									ablock[idx] = Blocks.air;
								}
							}
						}
					}
				}
			}
		}
	}
}
