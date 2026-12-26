package com.captrojo.crwg.util;

import javax.annotation.Nullable;

public abstract class RefStrs {
	public static final String[] LETTERS = "abcdefghijklmnopqrstuvwxz".split("");

	public static boolean areStrsEqual(final @Nullable String a, final @Nullable String b) {
		if (a == null && b == null) {
			return true;
		}
		if (a != null && a.equals(b)) {
			return true;
		}
		return false;
	}
}
