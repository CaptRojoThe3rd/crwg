package com.captrojo.crwg.annotation;

import static java.lang.annotation.ElementType.TYPE_USE;
import static java.lang.annotation.RetentionPolicy.CLASS;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

@Documented
@Retention(CLASS)
@Target(TYPE_USE)
public @interface BlockFace {
	/* 0: DOWN
	 * 1: UP
	 * 2: NORTH
	 * 3: SOUTH
	 * 4: WEST
	 * 5: EAST
	 * 
	 * See `net.minecraft.util.Facing` and `net.minecraftforge.common.util.ForgeDirection`
	 */
}
