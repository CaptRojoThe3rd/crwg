package com.captrojo.crwg.block;

import java.util.List;
import java.util.Random;

import com.captrojo.crwg.block.data.Colorizer;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLeaves;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;

public class BlockLeavesCRWG extends BlockLeaves {
	private final Block sapling;
	private Colorizer colorizer = Colorizer.BIOME_FOLIAGE;

	public BlockLeavesCRWG(final String name, final Block sapling) {
		this.setBlockName(name);
		this.setCreativeTab(null);
		this.setStepSound(Block.soundTypeGrass);

		this.sapling = sapling;
	}

	public BlockLeavesCRWG setColorizer(final Colorizer colorizer) {
		this.colorizer = colorizer;
		return this;
	}

	@Override
	public boolean isOpaqueCube() {
		return false;
	}

	@Override
	public String[] func_150125_e() {
		return null;
	}

	@Override
	public Item getItemDropped(final int meta, final Random random, final int fortune) {
		return Item.getItemFromBlock(this.sapling);
	}

	@Override
	public int damageDropped(final int meta) {
		return 0;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void getSubBlocks(final Item item, final CreativeTabs tab, final List<ItemStack> list) {
		list.add(new ItemStack(item));
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void registerBlockIcons(final IIconRegister reg) {
		this.field_150129_M[0] = new IIcon[] {reg.registerIcon(this.textureName)};
		this.field_150129_M[1] = new IIcon[] {reg.registerIcon(this.textureName + "_opaque")};
	}

	@Override
	@SideOnly(Side.CLIENT)
	public IIcon getIcon(final int side, final int meta) {
		this.field_150121_P = Minecraft.getMinecraft().gameSettings.fancyGraphics;
		int i = this.field_150121_P ? 0 : 1;
		return this.field_150129_M[i][0];
	}

	@Override
	@SideOnly(Side.CLIENT)
	public int getRenderColor(final int meta) {
		return this.colorizer.getRenderColor();
	}

	@Override
	@SideOnly(Side.CLIENT)
	public int colorMultiplier(final IBlockAccess world, final int x, final int y, final int z) {
		return this.colorizer.colorMultipler(world, x, y, z);
	}
}
