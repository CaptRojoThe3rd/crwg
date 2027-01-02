package com.captrojo.crwg.item;

import java.util.List;

import com.captrojo.crwg.util.i18n.I18nHlpr;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLeaves;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemLeaves;
import net.minecraft.item.ItemStack;

public class ItemLeavesCRWG extends ItemLeaves {
	public ItemLeavesCRWG(Block block) {
		super((BlockLeaves) block);
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void addInformation(
		ItemStack stack, EntityPlayer player, List<String> list, boolean advanced_tooltips
	) {
		I18nHlpr.addItemDesc(stack, list);
	}

	@Override
	public String getUnlocalizedName(ItemStack stack) {
		return this.getUnlocalizedName();
	}
}
