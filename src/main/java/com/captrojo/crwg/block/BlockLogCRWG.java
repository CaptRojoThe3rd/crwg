package com.captrojo.crwg.block;

import java.util.List;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.BlockLog;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class BlockLogCRWG extends BlockLog {
	private int flammability = 5;
	private int fire_spread_speed = 5;

	public BlockLogCRWG(final String name) {
		super();
		this.setBlockName(name);
		this.setCreativeTab(null);
	}

	public BlockLogCRWG setFlammable(final int fire_spread_speed, final int flammability) {
		this.flammability = flammability;
		this.fire_spread_speed = fire_spread_speed;
		return this;
	}

	public BlockLogCRWG setHarvestTool(final String tool, final int level) {
		this.setHarvestLevel(tool, level);
		return this;
	}

	@Override
	public int getFlammability(
		final IBlockAccess world, final int x, final int y, final int z, final ForgeDirection face
	) {
		return this.flammability;
	}

	@Override
	public int getFireSpreadSpeed(
		final IBlockAccess world, final int x, final int y, final int z, final ForgeDirection face
	) {
		return this.fire_spread_speed;
	}

	@Override
	public int damageDropped(final int meta) {
		if ((meta & 0xc) == 0xc) {
			return meta;
		}
		return meta & 0x1;
	}

	@Override
	public int onBlockPlaced(
		final World world,
		final int x, final int y, final int z,
		final int side,
		final float sx, final float sy, final float sz,
		final int meta
	) {
		if ((meta & 0xc) == 0xc) {
			return meta;
		}
		return super.onBlockPlaced(world, x, y, z, side, sx, sy, sz, meta);
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void getSubBlocks(final Item item, final CreativeTabs tab, final List<ItemStack> list) {
		list.add(new ItemStack(item, 1, 0x0));
		list.add(new ItemStack(item, 1, 0x1));
		list.add(new ItemStack(item, 1, 0xc));
		list.add(new ItemStack(item, 1, 0xd));
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void registerBlockIcons(final IIconRegister reg) {
		this.field_150167_a = new IIcon[] {
			reg.registerIcon(this.textureName + "_side"),
			reg.registerIcon(this.textureName + "_side_stripped")
		};
		this.field_150166_b = new IIcon[] {
			reg.registerIcon(this.textureName + "_end"),
			reg.registerIcon(this.textureName + "_end_stripped")
		};
	}
}
