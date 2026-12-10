package com.captrojo.crwg.item;

import com.captrojo.crwg.main.CRWG;

import net.minecraft.item.Item;

import cpw.mods.fml.common.registry.GameRegistry;

public abstract class ModItems {
	public static Item debug_item;

	public static Item silt_pile;
	public static Item sand_pile;

	public static void initItems() {
		debug_item = new ItemDebug();

		silt_pile = (new Item())
			.setUnlocalizedName("silt_pile")
			.setTextureName(CRWG.ident("silt_pile"));
		sand_pile = (new Item())
			.setUnlocalizedName("sand_pile")
			.setTextureName(CRWG.ident("sand_pile"));
	}

	public static void registerItems() {
		GameRegistry.registerItem(debug_item, debug_item.getUnlocalizedName());

		GameRegistry.registerItem(silt_pile, silt_pile.getUnlocalizedName());
		GameRegistry.registerItem(sand_pile, sand_pile.getUnlocalizedName());
	}
}
