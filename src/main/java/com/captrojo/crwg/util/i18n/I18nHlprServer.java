package com.captrojo.crwg.util.i18n;

import net.minecraft.util.ChatComponentTranslation;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

@SideOnly(Side.SERVER)
public final class I18nHlprServer extends I18nHlpr {
	@Override
	protected String getI(String key) {
		return "ERROR: I18n on server";
	}

	@Override
	protected String getfI(String key, Object... data) {
		return "ERROR: I18n on server";
	}

	@Override
	protected ChatComponentTranslation chatI(String key) {
		return new ChatComponentTranslation(key);
	}

	@Override
	protected ChatComponentTranslation chatfI(String key, Object... data) {
		return new ChatComponentTranslation(key, data);
	}
}