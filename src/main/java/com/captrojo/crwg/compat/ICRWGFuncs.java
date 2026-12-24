package com.captrojo.crwg.compat;

public interface ICRWGFuncs {
	/**
	 * Check if a coordinate is within the world border (within 30 million from (0, 0), and
	 * not outside min/max height limits)
	 */
	boolean isWithinWorld(int x, int y, int z);

	boolean isWithinWorld(int x, int z);

	/**
	 * Init the values in YConst.
	 */
	void initYVals();
}
