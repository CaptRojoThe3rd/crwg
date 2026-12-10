package com.captrojo.crwg.creativetab;

import java.lang.reflect.Field;
import java.util.List;

import com.captrojo.crwg.block.ModBlocks;
import com.captrojo.crwg.block.WoodBlocks;
import com.captrojo.crwg.world.biome.data.SoilType;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class TabBlocks extends CreativeTabs {
	public TabBlocks() {
		super("crwg_blocks");
	}

	@SideOnly(Side.CLIENT)
	public void addBlock(final Block block, final List<ItemStack> list) {
		block.getSubBlocks(Item.getItemFromBlock(block), this, list);
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void displayAllReleventItems(final List<ItemStack> list) {
		/* We add blocks manually because new blocks/items will have effectively scrambled
		 * IDs when loading an existing world, and that makes the creative tab look ugly.
		 */

		for (SoilType type : SoilType.values()) {
			if (type == SoilType.CLAY_LOAM) {
				continue;
			}
			list.add(type.dirt().createItemStack(1));
			list.add(type.coarse_dirt().createItemStack(1));
			list.add(type.grass().createItemStack(1));
			list.add(type.mycelium().createItemStack(1));
			list.add(type.podzol().createItemStack(1));
			list.add(type.farmland().createItemStack(1));
		}
		for (WoodBlocks type : WoodBlocks.values()) {
			type.addWoodBlocksToList(list);
		}

		for (Field field : ModBlocks.class.getFields()) {
			Object obj;
			try {
				obj = field.get(null);
			} catch (Throwable t) {
				continue;
			}
			if (obj instanceof Block block) {
				if (Item.getItemFromBlock(block) == null) {
					continue;
				}
				this.addBlock(block, list);
			}
		}
	}

	@Override
	@SideOnly(Side.CLIENT)
	public Item getTabIconItem() {
		return Item.getItemFromBlock(WoodBlocks.PALM.planks);
	}
}
