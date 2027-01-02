package com.captrojo.crwg.main.proxy;

import com.captrojo.crwg.util.i18n.I18nHlpr;
import com.captrojo.crwg.util.i18n.I18nHlprServer;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

@SideOnly(Side.SERVER)
public class ServerProxy extends CommonProxy {
	@Override
	public I18nHlpr getI18nHlpr() {
		return new I18nHlprServer();
	}
}
