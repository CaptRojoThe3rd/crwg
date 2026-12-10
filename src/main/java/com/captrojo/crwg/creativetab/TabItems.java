package com.captrojo.crwg.creativetab;

import java.lang.reflect.Field;
import java.util.List;

import com.captrojo.crwg.item.ModItems;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

public class TabItems extends CreativeTabs {
	public TabItems() {
		super("crwg_items");
	}

	@SideOnly(Side.CLIENT)
	public void addItem(final Item item, final List<ItemStack> list) {
		item.getSubItems(item, this, list);
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void displayAllReleventItems(final List<ItemStack> list) {
		/* We add blocks manually because new blocks/items will have effectively scrambled
		 * IDs when loading an existing world, and that makes the creative tab look ugly.
		 */

		for (Field field : ModItems.class.getFields()) {
			Object obj;
			try {
				obj = field.get(null);
			} catch (Throwable t) {
				continue;
			}
			if (obj instanceof Item item) {
				this.addItem(item, list);
			}
		}
	}

	@Override
	@SideOnly(Side.CLIENT)
	public Item getTabIconItem() {
		return ModItems.silt_pile;
	}
}
