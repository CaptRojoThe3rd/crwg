package com.captrojo.crwg.world.gen.noise;

import java.util.Random;

import com.captrojo.crwg.util.MathUtil;

import net.minecraft.util.MathHelper;

public final class PerlinNoise implements Noise {
	private static final float[] GRAD_X = new float[] {
		1.0F, -1.0F, 1.0F, -1.0F, 1.0F, -1.0F, 1.0F, -1.0F,
		0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, -1.0F, 0.0F
	};
	private static final float[] GRAD_Y = new float[] {
		1.0F, 1.0F, -1.0F, -1.0F, 0.0F, 0.0F, 0.0F, 0.0F,
		1.0F, -1.0F, 1.0F, -1.0F, 1.0F, -1.0F, 1.0F, -1.0F
	};
	private static final float[] GRAD_Z = new float[] {
		0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, -1.0F, -1.0F,
		1.0F, 1.0F, -1.0F, -1.0F, 0.0F, 1.0F, 0.0F, -1.0F
	};

	private static float grad(final int h, final float x, final float y, final float z) {
		int i = h & 15;
		return GRAD_X[i] * x + GRAD_Y[i] * y + GRAD_Z[i] * z;
	}

	private static float gradxz_quick(final int i, final float x, final float z) {
		return GRAD_X[i] * x + GRAD_Z[i] * z;
	}

	private static float fade(final float t) {
		return ((6 * t - 15) * t + 10) * t * t * t;
	}

	private final short[] permutations;
	private final double x_offset;
	private final double y_offset;
	private final double z_offset;

	public PerlinNoise(final Random rand) {
		this.permutations = new short[512];
		for (short i = 0; i < 256; i++) {
			this.permutations[i] = i;
		}
		for (short i = 0; i < 256; i++) {
			short j = (short) rand.nextInt(256);
			short tmp = this.permutations[j];
			this.permutations[i] = this.permutations[j];
			this.permutations[j] = tmp;
		}
		for (short i = 0; i < 256; i++) {
			this.permutations[i] = this.permutations[i];
		}
		this.x_offset = rand.nextDouble() * 256.0;
		this.y_offset = rand.nextDouble() * 256.0;
		this.z_offset = rand.nextDouble() * 256.0;
	}

	private final int permute(final int x) {
		return this.permutations[x & 0xff];
	}

	@Override
	public float sample(double x, double y, double z) {
		x += this.x_offset;
		y += this.y_offset;
		z += this.z_offset;
		int fx = MathHelper.floor_double(x);
		int fy = MathHelper.floor_double(y);
		int fz = MathHelper.floor_double(z);
		float rx = (float) (x - fx);
		float ry = (float) (y - fy);
		float rz = (float) (z - fz);

		int x0 = this.permute(fx);
		int x1 = this.permute(fx + 1);
		int x0y0 = this.permute(x0 + fy);
		int x0y1 = this.permute(x0 + fy + 1);
		int x1y0 = this.permute(x1 + fy);
		int x1y1 = this.permute(x1 + fy + 1);
		float f000 = grad(this.permute(x0y0 + fz), rx, ry, rz);
		float f100 = grad(this.permute(x1y0 + fz), rx - 1.0F, ry, rz);
		float f010 = grad(this.permute(x0y1 + fz), rx, ry - 1.0F, rz);
		float f110 = grad(this.permute(x1y1 + fz), rx - 1.0F, ry - 1.0F, rz);
		float f001 = grad(this.permute(x0y0 + fz + 1), rx, ry, rz);
		float f101 = grad(this.permute(x1y0 + fz + 1), rx - 1.0F, ry, rz - 1.0F);
		float f011 = grad(this.permute(x0y1 + fz + 1), rx, ry - 1.0F, rz - 1.0F);
		float f111 = grad(this.permute(x1y1 + fz + 1), rx - 1.0F, ry - 1.0F, rz - 1.0F);

		return MathUtil.lerp3(
			fade(rx), fade(ry), fade(rz), f000, f100, f010, f110, f001, f101, f011, f111
		);
	}

	@Override
	public void addToBuf(
		final NoiseBuffer buffer,
		final double x_scale,
		final double y_scale,
		final double z_scale,
		final float amplitude
	) {
		float d000xz = 0.0F;
		float d100xz = 0.0F;
		float d010xz = 0.0F;
		float d110xz = 0.0F;
		float d001xz = 0.0F;
		float d101xz = 0.0F;
		float d011xz = 0.0F;
		float d111xz = 0.0F;
		float g000y = 0.0F;
		float g100y = 0.0F;
		float g010y = 0.0F;
		float g110y = 0.0F;
		float g001y = 0.0F;
		float g101y = 0.0F;
		float g011y = 0.0F;
		float g111y = 0.0F;

		for (int iz = 0; iz < buffer.z_size; iz++) {
			double z = buffer.z_pos(iz) * z_scale + this.z_offset;
			int fz = MathHelper.floor_double(z);
			float rz = (float) (z - fz);

			for (int ix = 0; ix < buffer.x_size; ix++) {
				double x = buffer.x_pos(ix) * x_scale + this.x_offset;
				int fx = MathHelper.floor_double(x);
				int x0 = this.permute(fx);
				int x1 = this.permute(fx + 1);
				float rx = (float) (x - fx);

				int last_fy = Integer.MIN_VALUE;

				int idx = ix + (iz * buffer.x_size);

				for (int iy = 0; iy < buffer.y_size; iy++) {
					double y = buffer.y_pos(iy) * y_scale + this.y_offset;
					int fy = MathHelper.floor_double(y);
					float ry = (float) (y - fy);

					if (fy != last_fy) {
						last_fy = fy;

						int g;

						int x0y0 = this.permute(x0 + fy);
						int x0y1 = this.permute(x0 + fy + 1);
						int x1y0 = this.permute(x1 + fy);
						int x1y1 = this.permute(x1 + fy + 1);

						g = this.permute(x0y0 + fz) & 15;
						d000xz = gradxz_quick(g, rx, rz);
						g000y = GRAD_Y[g];

						g = this.permute(x1y0 + fz) & 15;
						d100xz = gradxz_quick(g, rx - 1.0F, rz);
						g100y = GRAD_Y[g];

						g = this.permute(x0y1 + fz) & 15;
						d010xz = gradxz_quick(g, rx, rz);
						g010y = GRAD_Y[g];

						g = this.permute(x1y1 + fz) & 15;
						d110xz = gradxz_quick(g, rx - 1.0F, rz);
						g110y = GRAD_Y[g];

						g = this.permute(x0y0 + fz + 1) & 15;
						d001xz = gradxz_quick(g, rx, rz - 1.0F);
						g001y = GRAD_Y[g];

						g = this.permute(x1y0 + fz + 1) & 15;
						d101xz = gradxz_quick(g, rx - 1.0F, rz - 1.0F);
						g101y = GRAD_Y[g];

						g = this.permute(x0y1 + fz + 1) & 15;
						d011xz = gradxz_quick(g, rx, rz - 1.0F);
						g011y = GRAD_Y[g];

						g = this.permute(x1y1 + fz + 1) & 15;
						d111xz = gradxz_quick(g, rx - 1.0F, rz - 1.0F);
						g111y = GRAD_Y[g];
					}

					float v = MathUtil.lerp3(
						fade(rx),
						fade(ry),
						fade(rz),
						d000xz + g000y * ry,
						d100xz + g100y * ry,
						d010xz + g010y * (ry - 1.0F),
						d110xz + g110y * (ry - 1.0F),
						d001xz + g001y * ry,
						d101xz + g101y * ry,
						d011xz + g011y * (ry - 1.0F),
						d111xz + g111y * (ry - 1.0F)
					);
					buffer.add(idx, v * amplitude);

					idx += buffer.y_inc;
				}
			}
		}
	}
}
