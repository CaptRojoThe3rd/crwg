package com.captrojo.crwg.world.gen.cave;

import java.util.Random;

import com.captrojo.crwg.util.MathUtil;
import com.captrojo.crwg.util.YVals;
import com.captrojo.crwg.world.gen.data.PreChunkData;
import com.captrojo.crwg.world.gen.noise.NoiseBuffer;
import com.captrojo.crwg.world.gen.noise.OctaveNoise;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public final class CaveGenCrevice extends CaveGenBase {
	{
		this.use_mapgen = false;
	}

	private final OctaveNoise noise_crevice;
	private final OctaveNoise noise_select;
	private final NoiseBuffer buf_crevice;
	private final NoiseBuffer buf_select;

	public CaveGenCrevice(final Random rand) {
		this.noise_crevice = new OctaveNoise(rand, 4);
		this.noise_select = new OctaveNoise(rand, 3);
		this.buf_crevice = new NoiseBuffer(3, 65, 3, 8, 8, 8);
		this.buf_select = new NoiseBuffer(3, 65, 3, 8, 8, 8);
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

		this.buf_crevice.setPosAndClear(cx0, cz0);
		this.buf_select.setPosAndClear(cx0, cz0);
		this.noise_crevice.addToBuf(this.buf_crevice, 0.25, 0.5, 0.25, 1.0F);
		this.noise_select.addToBuf(this.buf_select, 0.3, 0.3, 0.3, 3.5F);

		for (int ucx = 0; ucx < 2; ucx++) {
			for (int ucz = 0; ucz < 2; ucz++) {
				int n_xz = ucx + ucz * 3;
				for (int ucy = 0; ucy < 64; ucy++) {
					int n_idx = n_xz + ucy * 9;

					float c000 = this.buf_crevice.get(n_idx);
					float c100 = this.buf_crevice.get(n_idx + 1);
					float c010 = this.buf_crevice.get(n_idx + 9);
					float c110 = this.buf_crevice.get(n_idx + 10);
					float c001 = this.buf_crevice.get(n_idx + 3);
					float c101 = this.buf_crevice.get(n_idx + 4);
					float c011 = this.buf_crevice.get(n_idx + 12);
					float c111 = this.buf_crevice.get(n_idx + 13);

					float s000 = this.buf_select.get(n_idx);
					float s100 = this.buf_select.get(n_idx + 1);
					float s010 = this.buf_select.get(n_idx + 9);
					float s110 = this.buf_select.get(n_idx + 10);
					float s001 = this.buf_select.get(n_idx + 3);
					float s101 = this.buf_select.get(n_idx + 4);
					float s011 = this.buf_select.get(n_idx + 12);
					float s111 = this.buf_select.get(n_idx + 13);

					for (int lcx = 0; lcx < 8; lcx++) {
						int cx = lcx | (ucx << 3);

						float cyz00 = MathUtil.lerp_i8(lcx, c000, c100);
						float cyz10 = MathUtil.lerp_i8(lcx, c010, c110);
						float cyz01 = MathUtil.lerp_i8(lcx, c001, c101);
						float cyz11 = MathUtil.lerp_i8(lcx, c011, c111);

						float syz00 = MathUtil.lerp_i8(lcx, s000, s100);
						float syz10 = MathUtil.lerp_i8(lcx, s010, s110);
						float syz01 = MathUtil.lerp_i8(lcx, s001, s101);
						float syz11 = MathUtil.lerp_i8(lcx, s011, s111);

						for (int lcz = 0; lcz < 8; lcz++) {
							int cz = lcz | (ucz << 3);
							int gnd_h = data.getGndHeight(cx, cz);

							float cy0 = MathUtil.lerp_i8(lcz, cyz00, cyz01);
							float cy1 = MathUtil.lerp_i8(lcz, cyz10, cyz11);

							float sy0 = MathUtil.lerp_i8(lcz, syz00, syz01);
							float sy1 = MathUtil.lerp_i8(lcz, syz10, syz11);

							for (int lcy = 0; lcy < 8; lcy++) {
								int cy = lcy | (ucy << 3);

								float c_offs;
								int a = cy - YVals.SEA_LVL_H;
								if (a <= 0) {
									c_offs = 0.0F;
								} else {
									c_offs = (float) a / 384.0F * 0.333F;
								}
								float c_req = 0.666F - c_offs;
								float c_req_lax = c_req + 0.075F;

								float c = MathUtil.lerp_i8(lcy, cy0, cy1);
								float s = MathUtil.lerp_i8(lcy, sy0, sy1);

								boolean air = (s > 2.25F);
								boolean water = (s < -3.25F);
								boolean stone = (s >= -3.25F && s < -3.0F);

								if (!water && !air && !stone) {
									continue;
								} else if (water && cy > (gnd_h - 8)) {
									continue;
								} else if (air && gnd_h < 130 && cy > (gnd_h - 6)) {
									continue;
								} else if (stone && cy > gnd_h) {
									continue;
								}

								if (c > c_req || c < -c_req) {
									if ((c > c_req_lax || c < -c_req_lax) && water) {
										int idx = cx | (cz << 4) | (cy << 8);
										ablock[idx] = Blocks.stone;
									}
									continue;
								}

								int idx = cx | (cz << 4) | (cy << 8);
								if (air && ablock[idx] != Blocks.stone) {
									ablock[idx] = Blocks.air;
								} else if (water) {
									if (ablock[idx] != Blocks.air) {
										ablock[idx] = Blocks.water;
									} else {
										ablock[idx] = Blocks.stone;
									}
								} else if (stone) {
									ablock[idx] = Blocks.stone;
								}
							}
						}
					}
				}
			}
		}
	}
}
