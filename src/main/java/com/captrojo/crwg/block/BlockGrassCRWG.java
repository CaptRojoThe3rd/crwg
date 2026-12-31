package com.captrojo.crwg.block;

import java.util.Random;

import com.captrojo.crwg.block.data.SoilBlock;
import com.captrojo.crwg.client.render.block.BlockRenderIDs;
import com.captrojo.crwg.world.biome.data.SoilType;

import net.minecraft.block.Block;
import net.minecraft.block.BlockGrass;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.Facing;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

import net.minecraftforge.common.IPlantable;
import net.minecraftforge.common.util.ForgeDirection;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

public class BlockGrassCRWG extends BlockGrass implements SoilBlock {
	private final Block dirt_block;
	private final SoilType soil_type;

	@SideOnly(Side.CLIENT) private Block render_hack_inner;
	@SideOnly(Side.CLIENT) private Block render_hack_outer;
	@SideOnly(Side.CLIENT) private Block render_hack_item;

	public BlockGrassCRWG(final String name, final Block dirt_block, final SoilType soil_type) {
		this.dirt_block = dirt_block;
		this.soil_type = soil_type;

		this.setBlockName(name);
		this.setCreativeTab(null);
		this.setHarvestLevel("shovel", 0);
		this.setStepSound(Block.soundTypeGrass);
	}

	@SideOnly(Side.CLIENT)
	public Block renderHackInner() {
		return this.render_hack_inner;
	}

	@SideOnly(Side.CLIENT)
	public Block renderHackOuter() {
		return this.render_hack_outer;
	}

	@SideOnly(Side.CLIENT)
	public Block renderHackItem() {
		return this.render_hack_item;
	}

	@SideOnly(Side.CLIENT)
	public IIcon getSideOverlayIcon() {
		return this.field_149994_N;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public IIcon getIcon(
		final IBlockAccess world, final int x, final int y, final int z, final int side
	) {
		if (side == 1) {
			return this.field_149991_b;
		}
		if (side == 0) {
			return this.dirt_block.getBlockTextureFromSide(side);
		}
		Material mat = world.getBlock(x, y + 1, z).getMaterial();
		return mat != Material.snow && mat != Material.craftedSnow ? this.blockIcon : this.field_149993_M;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void registerBlockIcons(final IIconRegister reg) {
		super.registerBlockIcons(reg);
		this.render_hack_inner = new RenderHackInner(this);
		this.render_hack_outer = new RenderHackOuter(this);
	}

	@Override
	public int getRenderType() {
		return BlockRenderIDs.GRASS_BLOCK.id;
	}

	@Override
	public Item getItemDropped(final int meta, final Random random, final int fortune) {
		return Item.getItemFromBlock(this.dirt_block);
	}

	@Override
	public void onPlantGrow(
		final World world,
		final int x, final int y, final int z,
		final int source_x, final int source_y, final int source_z
	) {
		world.setBlock(x, y, z, this.dirt_block);
	}

	@Override
	public boolean canSustainPlant(
		final IBlockAccess world,
		final int x, final int y, final int z,
		final ForgeDirection direction,
		final IPlantable plantable
	) {
		switch (plantable.getPlantType(world, x, y, z)) {
		case Plains:
			return true;
		case Beach:
			boolean hasWater = (
				world.getBlock(x - 1, y, z).getMaterial() == Material.water
				|| world.getBlock(x + 1, y, z).getMaterial() == Material.water
				|| world.getBlock(x, y, z - 1).getMaterial() == Material.water
				|| world.getBlock(x, y, z + 1).getMaterial() == Material.water
			);
			return hasWater;
		default:
			return super.canSustainPlant(world, x, y, z, direction, plantable);
		}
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
						&& world.getBlockMetadata(x1, y1, z1) == 0
						&& world.getBlockLightValue(x1, y1 + 1, z1) >= 4
						&& world.getBlockLightOpacity(x1, y1 + 1, z1) <= 2
				) {
					world.setBlock(x1, y1, z1, this);
				}
			}
		}
	}

	@Override
	public void func_149853_b(
		final World world, final Random rand, final int x, final int y, final int z
	) {
		int l = 0;

		while (l < 128) {
			int x1 = x;
			int y1 = y + 1;
			int z1 = z;
			int l1 = 0;

			while (true) {
				if (l1 < l / 16) {
					x1 += rand.nextInt(3) - 1;
					y1 += (rand.nextInt(3) - 1) * rand.nextInt(3) / 2;
					z1 += rand.nextInt(3) - 1;

					if (world.getBlock(x1, y1 - 1, z1) == this && !world.getBlock(x1, y1, z1).isNormalCube()) {
						l1++;
						continue;
					}
				} else if (world.getBlock(x1, y1, z1).getMaterial() == Material.air) {
					if (rand.nextInt(8) != 0) {
						if (Blocks.tallgrass.canBlockStay(world, x1, y1, z1)) {
							world.setBlock(x1, y1, z1, Blocks.tallgrass, 1, 3);
						}
					} else {
						world.getBiomeGenForCoords(x1, z1).plantFlower(world, rand, x1, y1, z1);
					}
				}

				l++;
				break;
			}
		}
	}

	@Override
	public SoilType getSoilType() {
		return this.soil_type;
	}

	private static class RenderHackInner extends Block {
		private final BlockGrassCRWG parent_block;

		private RenderHackInner(final BlockGrassCRWG parent_block) {
			super(parent_block.getMaterial());
			this.parent_block = parent_block;
		}

		@Override
		@SideOnly(Side.CLIENT)
		public IIcon getIcon(final int side, final int meta) {
			return this.parent_block.getIcon(side, meta);
		}

		@Override
		@SideOnly(Side.CLIENT)
		public IIcon getIcon(
			final IBlockAccess world, final int x, final int y, final int z, final int side
		) {
			if (side == 0) {
				return this.parent_block.dirt_block.getBlockTextureFromSide(0);
			}
			Material mat = world.getBlock(x, y + 1, z).getMaterial();
			if (mat == Material.snow || mat == Material.craftedSnow) {
				return this.parent_block.field_149993_M;
			}
			return this.parent_block.blockIcon;
		}

		@Override
		@SideOnly(Side.CLIENT)
		public boolean shouldSideBeRendered(
			final IBlockAccess world, final int x, final int y, final int z, final int side
		) {
			if (side == 1) {
				return false;
			}
			return this.parent_block.shouldSideBeRendered(world, x, y, z, side);
		}
	}

	private static class RenderHackOuter extends Block {
		private final BlockGrassCRWG parent_block;

		private RenderHackOuter(final BlockGrassCRWG parent_block) {
			super(parent_block.getMaterial());
			this.parent_block = parent_block;
		}

		@Override
		@SideOnly(Side.CLIENT)
		public IIcon getIcon(final int side, final int meta) {
			if (side == 1) {
				return this.parent_block.field_149991_b;
			}
			return this.parent_block.field_149994_N;
		}

		@Override
		@SideOnly(Side.CLIENT)
		public IIcon getIcon(
			final IBlockAccess world, final int x, final int y, final int z, final int side
		) {
			if (side == 1) {
				return this.parent_block.field_149991_b;
			}
			return this.parent_block.field_149994_N;
		}

		@Override
		@SideOnly(Side.CLIENT)
		public boolean shouldSideBeRendered(
			final IBlockAccess world, final int x, final int y, final int z, final int side
		) {
			if (side == 0) {
				return false;
			}
			if (side != 1 && !RenderBlocks.fancyGrass) {
				return false;
			}
			int xa = x - Facing.offsetsXForSide[side];
			int za = z - Facing.offsetsZForSide[side];
			Material mat = world.getBlock(xa, y + 1, za).getMaterial();
			if (mat == Material.snow || mat == Material.craftedSnow) {
				return false;
			}
			return this.parent_block.shouldSideBeRendered(world, x, y, z, side);
		}

		@Override
		@SideOnly(Side.CLIENT)
		public int getBlockColor() {
			return this.parent_block.getBlockColor();
		}

		@Override
		@SideOnly(Side.CLIENT)
		public int getRenderColor(final int meta) {
			return this.parent_block.getRenderColor(meta);
		}

		@Override
		@SideOnly(Side.CLIENT)
		public int colorMultiplier(
			final IBlockAccess world, final int x, final int y, final int z
		) {
			return this.parent_block.colorMultiplier(world, x, y, z);
		}
	}
}
