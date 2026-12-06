package com.captrojo.crwg.item;

import java.util.List;

import com.captrojo.crwg.world.biome.data.SoilType;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class ItemSoilBlock extends ItemBlockCRWG {
	private final SoilType soil_type;

	public ItemSoilBlock(final Block block, final SoilType soil_type) {
		super(block);
		this.soil_type = soil_type;
	}
	
	@Override
	@SideOnly(Side.CLIENT)
	public void addInformation(
		final ItemStack stack,
		final EntityPlayer player,
		final List<String> list,
		final boolean advanced_tooltips
	) {
		list.add(this.soil_type.getItemDesc());
		super.addInformation(stack, player, list, advanced_tooltips);
	}
}
