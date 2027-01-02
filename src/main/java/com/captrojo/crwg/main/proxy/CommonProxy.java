package com.captrojo.crwg.main.proxy;

import com.captrojo.crwg.main.CommonGeneralEventHandler;
import com.captrojo.crwg.util.i18n.I18nHlpr;

import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;

public abstract class CommonProxy {
	public void preInit(FMLPreInitializationEvent event) {
	}

	public void init(FMLInitializationEvent event) {
	}

	public void postInit(FMLPostInitializationEvent event) {
	}

	public CommonGeneralEventHandler getGeneralEventHandler() {
		return new CommonGeneralEventHandler();
	}

	public abstract I18nHlpr getI18nHlpr();
}
