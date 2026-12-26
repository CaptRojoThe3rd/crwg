package com.captrojo.crwg.annotation;

import static java.lang.annotation.ElementType.TYPE_USE;
import static java.lang.annotation.RetentionPolicy.CLASS;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

@Documented
@Retention(CLASS)
@Target(TYPE_USE)
public @interface PillarRotMeta {
	public static final int UPDOWN = 0;
	public static final int EASTWEST = 4;
	public static final int NORTHSOUTH = 8;
	public static final int COVERED = 12;
	
	public static final byte[] DIR_TO_META = {
		UPDOWN, UPDOWN, NORTHSOUTH, NORTHSOUTH, EASTWEST, EASTWEST
	};
}
