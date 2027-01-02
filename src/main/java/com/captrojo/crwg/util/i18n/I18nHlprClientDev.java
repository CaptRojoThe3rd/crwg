package com.captrojo.crwg.util.i18n;

import net.minecraft.client.resources.I18n;
import net.minecraft.util.ChatComponentTranslation;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public final class I18nHlprClientDev extends I18nHlpr {
	@Override
	protected String getI(String key) {
		if (FMLCommonHandler.instance().getEffectiveSide() == Side.SERVER) {
			return "ERROR: I18n on server";
		}
		return I18n.format(key);
	}

	@Override
	protected String getfI(String key, Object... data) {
		if (FMLCommonHandler.instance().getEffectiveSide() == Side.SERVER) {
			return "ERROR: I18n on server";
		}
		return I18n.format(key, data);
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