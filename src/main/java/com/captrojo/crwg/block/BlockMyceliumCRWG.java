package com.captrojo.crwg.block;

import java.util.Random;

import com.captrojo.crwg.block.data.SoilBlock;
import com.captrojo.crwg.world.biome.data.SoilType;

import net.minecraft.block.Block;
import net.minecraft.block.BlockMycelium;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.item.Item;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

public class BlockMyceliumCRWG extends BlockMycelium implements SoilBlock {
	private final Block dirt_block;
	private final SoilType soil_type;

	public BlockMyceliumCRWG(final String name, final Block dirt_block, final SoilType soil_type) {
		this.dirt_block = dirt_block;
		this.soil_type = soil_type;

		this.setBlockName(name);
		this.setCreativeTab(null);
		this.setHarvestLevel("shovel", 0);
		this.setStepSound(Block.soundTypeGrass);
	}

	@Override
	@SideOnly(Side.CLIENT)
	public IIcon getIcon(final int side, final int meta) {
		if (side == 1) {
			return this.field_150200_a;
		}
		if (side == 0) {
			return this.dirt_block.getBlockTextureFromSide(0);
		}
		return this.blockIcon;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public IIcon getIcon(
		final IBlockAccess world, final int x, final int y, final int z, final int side
	) {
		if (side == 1) {
			return this.field_150200_a;
		}
		if (side == 0) {
			return this.dirt_block.getBlockTextureFromSide(side);
		}
		Material material = world.getBlock(x, y + 1, z).getMaterial();
		if (material == Material.snow || material == Material.craftedSnow) {
			return this.field_150199_b;
		}
		return this.blockIcon;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void registerBlockIcons(final IIconRegister reg) {
		this.blockIcon = reg.registerIcon(this.getTextureName() + "_side");
		this.field_150200_a = reg.registerIcon(this.getTextureName() + "_top");
		this.field_150199_b = reg.registerIcon(this.getTextureName() + "_side_snowed");
	}

	@Override
	public void updateTick(
		final World world, final int x, final int y, final int z, final Random rand
	) {
		if (world.isRemote) {
			return;
		}
		if (world.getBlockLightValue(x, y + 1, z) < 4 && world.getBlockLightOpacity(x, y + 1, z) > 2) {
			world.setBlock(x, y, z, this.dirt_block);
		} else if (world.getBlockLightValue(x, y + 1, z) >= 9) {
			for (int l = 0; l < 4; l++) {
				int x1 = x + rand.nextInt(3) - 1;
				int y1 = y + rand.nextInt(5) - 3;
				int z1 = z + rand.nextInt(3) - 1;

				if (
					world.getBlock(x1, y1, z1) == this.dirt_block
						&&
						world.getBlockMetadata(x1, y1, z1) == 0 &&
						world.getBlockLightValue(x1, y1 + 1, z1) >= 4 &&
						world.getBlockLightOpacity(x1, y1 + 1, z1) <= 2
				) {
					world.setBlock(x1, y1, z1, this);
				}
			}
		}
	}

	@Override
	public Item getItemDropped(final int meta, final Random rand, final int fortune) {
		return this.dirt_block.getItemDropped(0, rand, fortune);
	}

	@Override
	public SoilType getSoilType() {
		return this.soil_type;
	}
}
