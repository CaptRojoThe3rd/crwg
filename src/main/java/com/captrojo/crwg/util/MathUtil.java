package com.captrojo.crwg.util;

import org.joml.Vector3i;

import net.minecraft.util.MathHelper;

public abstract class MathUtil {
	public static final float PI = (float) Math.PI;
	public static final float PIx2 = PI * 2.0F;
	public static final float PId2 = PI / 2.0F;

	public static int distSquared(Vector3i pos1, Vector3i pos2) {
		int dx = pos1.x - pos2.x;
		int dy = pos1.y - pos2.y;
		int dz = pos1.z - pos2.z;
		return dx * dx + dy * dy + dz * dz;
	}

	public static int horzDistSquared(Vector3i pos1, Vector3i pos2) {
		int dx = pos1.x - pos2.x;
		int dz = pos1.z - pos2.z;
		return dx * dx + dz * dz;
	}

	public static int averageColors(
		int color_1, int color_2, float weight_of_color_1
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

	public static float sin_65536(int θ) {
		return MathHelper.SIN_TABLE[θ & 65535];
	}

	public static float cos_65536(int θ) {
		return MathHelper.SIN_TABLE[(θ + 16384) & 65535];
	}

	public static float fade_lessSteep(float x) {
		return (3 - 2 * x) * x * x;
	}

	public static float fade(float x) {
		return ((6 * x - 15) * x + 10) * x * x * x;
	}

	public static double lerp(double t, double a, double b) {
		return a + t * (b - a);
	}

	public static float lerp(float t, float a0, float a1) {
		return a0 + t * (a1 - a0);
	}

	public static float lerp2(
		float tx, float ty,
		float a00, float a10, float a01, float a11
	) {
		return lerp(ty, lerp(tx, a00, a10), lerp(tx, a01, a11));
	}

	public static float lerp3(
		float tx, float ty, float tz,
		float a000, float a100, float a010, float a110, float a001, float a101, float a011, float a111
	) {
		return lerp(tz, lerp2(tx, ty, a000, a100, a010, a110), lerp2(tx, ty, a001, a101, a011, a111));
	}

	public static float lerp_i4(int t, float a0, float a1) {
		float t0 = (float) (4 - t);
		return (a0 * t0 + a1 * t) / 4.0F;
	}

	public static float lerp2_i4(
		int tx, final int ty,
		float a00, float a10, float a01, float a11
	) {
		return lerp_i4(ty, lerp_i4(tx, a00, a10), lerp_i4(tx, a01, a11));
	}

	public static float lerp3_i4(
		int tx, int ty, int tz,
		float a000, float a100, float a010, float a110, float a001, float a101, float a011, float a111
	) {
		return lerp_i4(
			tz, lerp2_i4(tx, ty, a000, a100, a010, a110), lerp2_i4(tx, ty, a001, a101, a011, a111)
		);
	}

	public static float lerp_i8(int t, float a, float b) {
		float la = (float) (8 - t);
		float lb = (float) t;
		return (a * la + b * lb) / 8.0F;
	}

	public static double lerp_i4(double a, double b, int t) {
		double la = (double) (4 - t);
		double lb = (double) t;
		return (a * la + b * lb) / 4.0;
	}

	public static double lerp_i8(double a, double b, int t) {
		double la = (double) (8 - t);
		double lb = (double) t;
		return (a * la + b * lb) / 8.0;
	}
}
