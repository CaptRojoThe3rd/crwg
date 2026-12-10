package com.captrojo.crwg.block;

import com.captrojo.crwg.block.data.SoilBlock;
import com.captrojo.crwg.world.biome.data.SoilType;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

public class BlockPodzol extends BlockCRWG implements SoilBlock {
	@SideOnly(Side.CLIENT) private IIcon side_icon;
	@SideOnly(Side.CLIENT) private IIcon top_icon;

	private final Block grass_block;
	private final SoilType soil_type;

	public BlockPodzol(final String name, final Block grass_block, final SoilType soil_type) {
		super(name, Material.ground);
		this.grass_block = grass_block;
		this.soil_type = soil_type;

		this.setHarvestLevel("shovel", 0);
		this.setStepSound(Block.soundTypeGravel);
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void registerBlockIcons(final IIconRegister reg) {
		this.blockIcon = this.grass_block.getIcon(0, 0);
		this.side_icon = reg.registerIcon(this.textureName + "_side");
		this.top_icon = reg.registerIcon(this.textureName + "_top");
	}

	@Override
	@SideOnly(Side.CLIENT)
	public IIcon getIcon(final int side, final int meta) {
		if (side == 1) {
			return this.top_icon;
		}
		if (side != 0) {
			return this.side_icon;
		}
		return this.blockIcon;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public IIcon getIcon(
		final IBlockAccess world, final int x, final int y, final int z, final int side
	) {
		if (side == 1) {
			return this.top_icon;
		}
		if (side != 0) {
			Material mat = world.getBlock(x, y, z).getMaterial();
			if (mat == Material.snow || mat == Material.craftedSnow) {
				return this.grass_block.getIcon(world, x, y, z, side);
			}
			return this.side_icon;
		}
		return this.blockIcon;
	}

	@Override
	public SoilType getSoilType() {
		return this.soil_type;
	}
}
