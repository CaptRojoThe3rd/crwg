package com.captrojo.crwg.block;

import java.util.List;
import java.util.Random;

import com.captrojo.crwg.annotation.SaplingArrangements;
import com.captrojo.crwg.block.data.SaplingArrangement;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.GenWorldForExistingChunks;
import com.captrojo.crwg.world.gen.feature.Feature;

import net.minecraft.block.Block;
import net.minecraft.block.BlockSapling;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.world.World;

import net.minecraftforge.event.terraingen.TerrainGen;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

public class BlockSaplingCRWG extends BlockSapling {
	private final BlockSaplingCRWG.SaplingGenProvider gen_prov;
	private @SaplingArrangements int arrangements;

	public BlockSaplingCRWG(final String name, final BlockSaplingCRWG.SaplingGenProvider gen_prov) {
		this.setBlockName(name);
		this.setCreativeTab(null);
		this.setStepSound(Block.soundTypeGrass);

		this.gen_prov = gen_prov;
		this.arrangements = 0;
	}

	public BlockSaplingCRWG addSaplingArrangement(final SaplingArrangement arrangement) {
		this.arrangements = 1 << arrangement.ordinal();
		return this;
	}

	@Override
	public BlockSaplingCRWG setBlockTextureName(final String texture_name) {
		super.setBlockTextureName(texture_name);
		return this;
	}

	/**
	 * Tree growth function
	 */
	@Override
	public void func_149878_d(
		final World world, int x, int y, int z, final Random rand
	) {
		if (!TerrainGen.saplingGrowTree(world, rand, x, y, z)) {
			return;
		}

		/* Check saplings and get offset to top-left sapling (if applicable) for generation */
		/* func_149880_a checks if the correct sapling is present */
		int x_offs = 0, z_offs = 0;
		SaplingArrangement arrangement = null;
	checkloop:
		for (@SaplingArrangements int a = this.arrangements, i = 0; a != 0; a >>>= 1, i++) {
			arrangement = SaplingArrangement.values()[i];
			for (x_offs = 0; x_offs >= arrangement.xo; x_offs--) {
				for (z_offs = 0; z_offs >= arrangement.zo; z_offs--) {
					if (arrangement.check(world, x + x_offs, y, z + z_offs, this)) {
						break checkloop;
					}
				}
			}
			arrangement = null;
		}
		if (arrangement == null) {
			return;
		}

		x += x_offs;
		z += z_offs;
		
		GenWorld gw = new GenWorldForExistingChunks(world);
		BlockPos pos = new BlockPos(x, y, z);

		Feature gen = this.gen_prov.getSaplingGen(gw, rand, pos, arrangement);
		if (gen == null) {
			return;
		}

		arrangement.clear(world, x, y, z);
		if (!gen.generate(new GenWorldForExistingChunks(world), rand, new BlockPos(x, y, z))) {
			arrangement.unclear(world, x, y, z, this);
		}
	}

	@Override
	protected boolean canPlaceBlockOn(final Block ground) {
		if (this == ModBlocks.sapling_palm && ground == Blocks.sand) {
			return true;
		}
		return super.canPlaceBlockOn(ground);
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void getSubBlocks(final Item item, final CreativeTabs tab, final List<ItemStack> list) {
		list.add(new ItemStack(item));
	}

	@Override
	@SideOnly(Side.CLIENT)
	public IIcon getIcon(final int side, final int meta) {
		return this.blockIcon;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void registerBlockIcons(final IIconRegister reg) {
		this.blockIcon = reg.registerIcon(this.textureName);
	}

	@FunctionalInterface
	public static interface SaplingGenProvider {
		Feature getSaplingGen(GenWorld gw, Random rand, BlockPos pos, SaplingArrangement arrangement);
	}
}
