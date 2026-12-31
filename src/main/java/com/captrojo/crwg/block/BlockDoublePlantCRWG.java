package com.captrojo.crwg.block;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import com.captrojo.crwg.block.data.Colorizer;
import com.captrojo.crwg.client.render.block.BlockRenderIDs;
import com.captrojo.crwg.util.ItemUtil;
import com.captrojo.crwg.util.RefStrs;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.EnumPlantType;
import net.minecraftforge.common.util.ForgeDirection;

public class BlockDoublePlantCRWG extends BlockDoublePlant {
	private final EnumPlantType type;
	private final boolean is_grass;

	private int variants = 1;
	private boolean render_only_variants = false;
	private boolean shears_required = false;

	private Colorizer colorizer = Colorizer.NONE;
	public boolean non_colored_layer = false;

	@SideOnly(Side.CLIENT) private IIcon[] bottom_icons_layer_2;
	@SideOnly(Side.CLIENT) private IIcon[] top_icons_layer_2;

	private String item_texture_name = null;

	public BlockDoublePlantCRWG(final String name) {
		this(name, EnumPlantType.Plains, false);
	}

	public BlockDoublePlantCRWG(
		final String name, final EnumPlantType type, final boolean is_grass
	) {
		this.type = type;
		this.is_grass = is_grass;

		this.setBlockName(name);
		this.setCreativeTab(null);
		this.setStepSound(Block.soundTypeGrass);
	}

	public BlockDoublePlantCRWG setVariantCount(
		final int variants, final boolean render_only_variants
	) {
		this.variants = variants;
		this.render_only_variants = render_only_variants;
		return this;
	}

	public BlockDoublePlantCRWG setShearsRequired() {
		this.shears_required = true;
		return this;
	}

	public BlockDoublePlantCRWG setColorizer(
		final Colorizer colorizer, final boolean non_colored_layer
	) {
		this.colorizer = colorizer;
		this.non_colored_layer = non_colored_layer;
		return this;
	}

	public BlockDoublePlantCRWG setItemTextureName(final String item_texture_name) {
		this.item_texture_name = item_texture_name;
		return this;
	}

	@SideOnly(Side.CLIENT)
	public IIcon getIcon(final int side, final int meta, final boolean second_pass) {
		boolean upper = BlockDoublePlant.func_149887_c(meta);
		int variant = (meta & 0x7) % this.variants;
		if (second_pass) {
			return upper ? this.top_icons_layer_2[variant] : this.bottom_icons_layer_2[variant];
		}
		return upper ? this.doublePlantTopIcons[variant] : this.doublePlantBottomIcons[variant];
	}

	@SideOnly(Side.CLIENT)
	public IIcon getIcon(
		final IBlockAccess world,
		final int x, int y, final int z,
		final int side,
		final boolean second_pass
	) {
		int meta = world.getBlockMetadata(x, y, z);
		if (BlockDoublePlant.func_149887_c(meta)) {
			y--; /* So that the RNG fetches the correct texture */
		}
		if (this.render_only_variants) {
			meta &= ~0x7;
			int rng = (x * 997783) ^ (y * 317089) ^ (z * 217081);
			meta |= (rng & 0x7);
		}
		return this.getIcon(side, meta, second_pass);
	}

	@SideOnly(Side.CLIENT)
	private void registerTopBottomIcons(
		final int idx, final IIconRegister reg, final String append
	) {
		if (this.non_colored_layer) {
			this.doublePlantBottomIcons[idx] = reg.registerIcon(this.textureName + append + "_bottom_1");
			this.bottom_icons_layer_2[idx] = reg.registerIcon(this.textureName + append + "_bottom_2");
			this.doublePlantTopIcons[idx] = reg.registerIcon(this.textureName + append + "_top_1");
			this.top_icons_layer_2[idx] = reg.registerIcon(this.textureName + append + "_top_2");
		} else {
			this.doublePlantBottomIcons[idx] = reg.registerIcon(this.textureName + append + "_bottom");
			this.doublePlantTopIcons[idx] = reg.registerIcon(this.textureName + append + "_top");
		}
	}

	@Override
	@SideOnly(Side.CLIENT)
	public String getItemIconName() {
		return this.item_texture_name;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void registerBlockIcons(final IIconRegister reg) {
		this.doublePlantBottomIcons = new IIcon[this.variants];
		this.doublePlantTopIcons = new IIcon[this.variants];
		if (this.non_colored_layer) {
			this.bottom_icons_layer_2 = new IIcon[this.variants];
			this.top_icons_layer_2 = new IIcon[this.variants];
		}

		if (this.variants == 1) {
			this.registerTopBottomIcons(0, reg, "");
		} else {
			for (int i = 0; i < this.variants; i++) {
				this.registerTopBottomIcons(i, reg, "_" + RefStrs.LETTERS[i]);
			}
		}
	}

	@Override
	@SideOnly(Side.CLIENT)
	public IIcon getIcon(final int side, final int meta) {
		return this.getIcon(side, meta, false);
	}

	@Override
	@SideOnly(Side.CLIENT)
	public IIcon getIcon(
		final IBlockAccess world, final int x, final int y, final int z, final int side
	) {
		return this.getIcon(world, x, y, z, side, false);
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

	@Override
	@SideOnly(Side.CLIENT)
	public void getSubBlocks(final Item item, final CreativeTabs tab, final List<ItemStack> list) {
		final int v = this.render_only_variants ? 1 : this.variants;
		for (int i = 0; i < v; i++) {
			list.add(new ItemStack(item, 1, i));
		}
	}

	@Override
	public int getRenderType() {
		return BlockRenderIDs.DOUBLE_PLANT.id;
	}

	@Override
	public Item getItemDropped(final int meta, final Random random, final int fortune) {
		return this.shears_required ? null : Item.getItemFromBlock(this);
	}

	@Override
	public void onBlockHarvested(
		final World world,
		final int x, final int y, final int z,
		final int meta,
		final EntityPlayer player
	) {
		if (func_149887_c(meta)) {
			if (world.getBlock(x, y - 1, z) == this) {
				if (!player.capabilities.isCreativeMode) {
					int bottom_meta = world.getBlockMetadata(x, y - 1, z);

					if (!this.is_grass) {
						world.func_147480_a(x, y - 1, z, true);
					} else {
						if (!world.isRemote && player.getCurrentEquippedItem() != null && player.getCurrentEquippedItem().getItem() == Items.shears) {
							/* dropTwoShortGrass */
							/* TODO: replace this */
							this.func_149886_b(world, x, y, z, bottom_meta, player);
						}

						world.setBlockToAir(x, y - 1, z);
					}
				} else {
					world.setBlockToAir(x, y - 1, z);
				}
			}
		} else if (player.capabilities.isCreativeMode && world.getBlock(x, y + 1, z) == this) {
			world.setBlock(x, y + 1, z, Blocks.air, 0, 2);
		}

		super.onBlockHarvested(world, x, y, z, meta, player);
	}

	@Override
	public int getFlammability(
		final IBlockAccess world, final int x, final int y, final int z, final ForgeDirection face
	) {
		return 100;
	}

	@Override
	public int getFireSpreadSpeed(
		final IBlockAccess world, final int x, final int y, final int z, final ForgeDirection face
	) {
		return 60;
	}

	@Override
	public EnumPlantType getPlantType(final IBlockAccess world, final int x, final int y, final int z) {
		return this.type;
	}

	@Override
	public boolean isShearable(
		final ItemStack item, final IBlockAccess world, final int x, final int y, final int z
	) {
		return this.shears_required;
	}

	@Override
	public ArrayList<ItemStack> onSheared(
		final ItemStack stack,
		final IBlockAccess world,
		final int x, final int y, final int z,
		final int fortune
	) {
		return ItemUtil.createListWithStack(new ItemStack(this));
	}
}
