package com.captrojo.crwg.util;

import java.util.Random;

public abstract class RandUtil {
	public static int betweenInclusive(Random rand, int min, int max) {
		return rand.nextInt(max - min + 1) + min;
	}
}
