package com.captrojo.crwg.world.customization;

public enum BiomeTypeMode {
	NORMAL("normal"),
	SINGLE("single");

	public final String i18n_key;

	BiomeTypeMode(final String name) {
		this.i18n_key = "generator.biomeTypeMode." + name;
	}

	public static BiomeTypeMode next(final BiomeTypeMode mode) {
		int o = mode.ordinal() + 1;
		return values()[(o >= values().length) ? 0 : o];
	}
}