package com.captrojo.crwg.world.customization;

public enum LandTypeMode {
	NORMAL("normal"),
	ISLANDS("islands"),
	SINGLE("single");

	public final String i18n_key;

	LandTypeMode(final String name) {
		this.i18n_key = "generator.landTypeMode." + name;
	}

	public static LandTypeMode next(final LandTypeMode mode) {
		int o = mode.ordinal() + 1;
		return values()[(o >= values().length) ? 0 : o];
	}
}