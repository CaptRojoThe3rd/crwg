package com.captrojo.crwg.block;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import com.captrojo.crwg.block.data.Colorizer;
import com.captrojo.crwg.main.CRWG;
import com.captrojo.crwg.util.ItemUtil;
import com.captrojo.crwg.util.RefStrs;

import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

import net.minecraftforge.common.EnumPlantType;
import net.minecraftforge.common.IShearable;
import net.minecraftforge.common.util.ForgeDirection;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

public class BlockBushCRWG extends BlockBush implements IShearable {
	public final EnumPlantType type;

	protected int variants = 1;
	private boolean render_only_variants = false;
	private boolean shears_required = false;
	private Colorizer colorizer = Colorizer.NONE;

	private boolean slows_entities = false;
	private double entity_slow_factor = 0.3405;
	private boolean breaks_fall = false;

	private int thorns_dmg_chance = 0;
	private float thorns_dmg_amount = 1.0F;

	@SideOnly(Side.CLIENT) protected IIcon[] icons;

	public BlockBushCRWG(final String name) {
		this(name, Material.plants, EnumPlantType.Plains);
	}

	public BlockBushCRWG(final String name, final Material material, final EnumPlantType type) {
		super(material);
		this.type = type;

		this.setBlockName(name);
		this.setCreativeTab(null);
		this.setStepSound(Block.soundTypeGrass);

		this.setSize(0.4F, 0.6F);
	}

	public BlockBushCRWG setVariantCount(final int variants, final boolean render_only_variants) {
		this.variants = variants;
		this.render_only_variants = render_only_variants;
		return this;
	}

	public BlockBushCRWG setSize(final float w, final float h) {
		float r = w / 2.0F;
		this.setBlockBounds(0.5F - r, 0.0F, 0.5F - r, 0.5F + r, h, 0.5F + r);
		return this;
	}

	public BlockBushCRWG setShearsRequired() {
		this.shears_required = true;
		return this;
	}

	public BlockBushCRWG setColorizer(final Colorizer colorizer) {
		this.colorizer = colorizer;
		return this;
	}

	public BlockBushCRWG setEntitySlowdown(final double slowdown_factor, final boolean breaks_fall) {
		this.slows_entities = true;
		this.entity_slow_factor = slowdown_factor;
		this.breaks_fall = breaks_fall;
		return this;
	}

	public BlockBushCRWG setThornsDamage(final int chance /* out of 1000 */, final float amount) {
		this.thorns_dmg_chance = chance;
		this.thorns_dmg_amount = amount;
		return this;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void registerBlockIcons(final IIconRegister reg) {
		this.icons = new IIcon[this.variants];
		if (this.variants <= 1) {
			this.icons[0] = reg.registerIcon(this.textureName);
		} else {
			for (int i = 0; i < this.variants; i++) {
				this.icons[i] = reg.registerIcon(this.textureName + "_" + RefStrs.LETTERS[i]);
			}
		}
		this.blockIcon = this.icons[0];
	}

	@Override
	@SideOnly(Side.CLIENT)
	public IIcon getIcon(final int side, final int meta) {
		return this.icons[meta % this.icons.length];
	}

	@Override
	@SideOnly(Side.CLIENT)
	public IIcon getIcon(
		final IBlockAccess world, final int x, final int y, final int z, final int side
	) {
		if (!this.render_only_variants) {
			return super.getIcon(world, x, y, z, side);
		}
		int rng = (x * 197521) ^ (z * 112663) ^ (y * 408173);
		return this.getIcon(side, rng % this.variants);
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
	public Item getItemDropped(final int fortune, final Random rand, final int meta) {
		return this.shears_required ? null : super.getItemDropped(meta, rand, fortune);
	}

	@Override
	public void onEntityCollidedWithBlock(
		final World world, final int x, final int y, final int z, final Entity entity
	) {
		if (this.slows_entities && entity instanceof EntityLivingBase) {
			entity.motionX *= this.entity_slow_factor;
			entity.motionY *= this.entity_slow_factor;
			entity.motionZ *= this.entity_slow_factor;
			if (this.breaks_fall) {
				entity.fallDistance = 0;
			}
			if (this.thorns_dmg_chance != 0 && this.thorns_dmg_chance > world.rand.nextInt(1000)) {
				double dx = Math.abs(entity.posX - entity.lastTickPosX);
				double dz = Math.abs(entity.posZ - entity.lastTickPosZ);
				if (dx >= 0.003 || dz >= 0.003) {
					entity.attackEntityFrom(CRWG.DMG_SRC_BUSH, this.thorns_dmg_amount);
				}
			}
		}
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
	public EnumPlantType getPlantType(
		final IBlockAccess world, final int x, final int y, final int z
	) {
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
