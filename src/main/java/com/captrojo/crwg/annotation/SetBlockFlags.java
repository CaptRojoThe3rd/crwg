package com.captrojo.crwg.annotation;

import static java.lang.annotation.ElementType.TYPE_USE;
import static java.lang.annotation.RetentionPolicy.CLASS;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

@Documented
@Retention(CLASS)
@Target(TYPE_USE)
public @interface SetBlockFlags {
	public static final int UPDATE_NEIGHBORS = 1;
	public static final int SEND_UPDATES = 2;
	public static final int DONT_RERENDER = 4;

	public static final int UPDATE_COMPLETELY = 3;
}
