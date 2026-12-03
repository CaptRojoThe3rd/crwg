package com.captrojo.crwg.util;

import net.minecraft.util.MathHelper;

public abstract class MathUtil {
	public static final float PI = (float) Math.PI;
	public static final float PIx2 = PI * 2.0F;
	public static final float PId2 = PI / 2.0F;

	public static int averageColors(
		final int color_1, final int color_2, final float weight_of_color_1
	) {
		float weight_of_color_2 = 1.0F - weight_of_color_1;

		int r1 = (color_1 >> 16) & 0xff;
		int g1 = (color_1 >> 8) & 0xff;
		int b1 = (color_1) & 0xff;

		int r2 = (color_2 >> 16) & 0xff;
		int g2 = (color_2 >> 8) & 0xff;
		int b2 = (color_2) & 0xff;

		int rf = (int) (((float) r1 * weight_of_color_1) + ((float) r2 * weight_of_color_2));
		int gf = (int) (((float) g1 * weight_of_color_1) + ((float) g2 * weight_of_color_2));
		int bf = (int) (((float) b1 * weight_of_color_1) + ((float) b2 * weight_of_color_2));

		return (rf << 16) | (gf << 8) | (bf);
	}

	public static float sin_65536(final int θ) {
		return MathHelper.SIN_TABLE[θ & 65535];
	}

	public static float cos_65536(final int θ) {
		return MathHelper.SIN_TABLE[(θ + 16384) & 65535];
	}

	public static double lerp_d4_i(final double a, final double b, final int l) {
		double la = (double) (4 - l);
		double lb = (double) l;
		return (a * la + b * lb) / 4.0;
	}

	public static double lerp_d8_i(final double a, final double b, final int l) {
		double la = (double) (8 - l);
		double lb = (double) l;
		return (a * la + b * lb) / 8.0;
	}
}
