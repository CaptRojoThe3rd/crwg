package com.captrojo.crwg.annotation;

import static java.lang.annotation.ElementType.TYPE_USE;
import static java.lang.annotation.RetentionPolicy.CLASS;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

@Documented
@Retention(CLASS)
@Target(TYPE_USE)
public @interface Direction {
	/* See `com.captrojo.crwg.util.position.Directions`
	 * Superset of @BlockFace
	 */

	public static final int DOWN = 0;
	public static final int UP = 1;

	public static final int NORTH = 2;
	public static final int SOUTH = 3;
	public static final int WEST = 4;
	public static final int EAST = 5;
	public static final int NE = 6;
	public static final int SE = 7;
	public static final int NW = 8;
	public static final int SW = 9;

	public static final int DN_NORTH = 10;
	public static final int DN_SOUTH = 11;
	public static final int DN_WEST = 12;
	public static final int DN_EAST = 13;
	public static final int DN_NE = 14;
	public static final int DN_SE = 15;
	public static final int DN_NW = 16;
	public static final int DN_SW = 17;

	public static final int UP_NORTH = 18;
	public static final int UP_SOUTH = 19;
	public static final int UP_WEST = 20;
	public static final int UP_EAST = 21;
	public static final int UP_NE = 22;
	public static final int UP_SE = 23;
	public static final int UP_NW = 24;
	public static final int UP_SW = 25;
}
