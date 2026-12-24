package com.captrojo.crwg.compat;

import com.captrojo.crwg.util.YVals;

public class CubicFuncs implements ICRWGFuncs {
	@Override
	public boolean isWithinWorld(final int x, final int y, final int z) {
		if (!this.isWithinWorld(x, z)) {
			return false;
		}
		if (y < YVals.MIN_Y_LVL || y > YVals.MAX_Y_LVL) {
			return false;
		}
		return true;
	}

	@Override
	public boolean isWithinWorld(final int x, final int z) {
		if (-30_000_000 > x || x >= 30_000_000) {
			return false;
		}
		if (-30_000_000 > z || z >= 30_000_000) {
			return false;
		}
		return true;
	}

	@Override
	public void initYVals() {
		YVals.MIN_Y_LVL = -64;
		YVals.MAX_Y_LVL = 447;
		YVals.SEA_LVL_Y = 64;

		YVals.MIN_H_LVL = 0;
		YVals.MAX_H_LVL = 511;
		YVals.SEA_LVL_H = 127;

		YVals.BOTTOM_H_LVL = 0;
		YVals.MIN_CAVE_H_LVL = 0;
		YVals.MAX_CAVE_H_LVL = 320;
		YVals.EXT_CAVE_H = 0;

		YVals.CHUNK_HEIGHT = 512;
		YVals.SUBCHUNK_COUNT = 32;
		YVals.MIN_CHUNK_Y = -4;
		YVals.MAX_CHUNK_Y = 27;
	}
}
