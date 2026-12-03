package com.captrojo.crwg.config;

import java.io.File;

import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.common.config.Property;

public abstract class ModConfig {
	private static Configuration _config;
	public static String _category;

	public static void load(File file) {
		_config = new Configuration(file);
	}

	public static void save() {
		_config.save();
	}

	public static void setCategoryComment(final String comment) {
		_config.setCategoryComment(_category, comment);
	}

	public static int getInt(
		final String name, final String comment, final int default_value
	) {
		Property prop = _config.get(_category, name, default_value);
		prop.comment = comment;
		return prop.getInt();
	}

	public static int[] getIntList(
		final String name, final String comment, final int[] default_value
	) {
		Property prop = _config.get(_category, name, default_value);
		prop.comment = comment;
		return prop.getIntList();
	}

	public static double getDouble(
		final String name, final String comment, final double default_value
	) {
		Property prop = _config.get(_category, name, default_value);
		prop.comment = comment;
		return prop.getDouble();
	}

	public static boolean getBool(
		final String name, final String comment, final boolean default_value
	) {
		Property prop = _config.get(_category, name, default_value);
		prop.comment = comment;
		return prop.getBoolean();
	}

	public static String getString(
		final String name, final String comment, final String default_value
	) {
		Property prop = _config.get(_category, name, default_value);
		prop.comment = comment;
		return prop.getString();
	}

	public static String[] getStringList(
		final String name, final String comment, final String[] default_value
	) {
		Property prop = _config.get(_category, name, default_value);
		prop.comment = comment;
		return prop.getStringList();
	}
}