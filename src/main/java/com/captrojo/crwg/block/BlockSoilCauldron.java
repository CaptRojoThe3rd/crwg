package com.captrojo.crwg.block;

import java.util.Random;

import com.captrojo.crwg.client.render.block.BlockRenderIDs;
import com.captrojo.crwg.item.ModItems;
import com.captrojo.crwg.main.CRWG;
import com.captrojo.crwg.world.biome.data.SoilMaps;
import com.captrojo.crwg.world.biome.data.SoilType;

import net.minecraft.block.BlockCauldron;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.world.World;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

public class BlockSoilCauldron extends BlockCauldron {
	public static boolean hasSoil(final int meta) {
		State state = getState(meta);
		return state == State.DRY_SOIL || state == State.PROCESSING;
	}

	public static boolean hasWater(final int meta) {
		return getState(meta) == State.PROCESSING;
	}

	public static boolean hasProcCompleted(final int meta) {
		return getState(meta) == State.COMPLETED;
	}

	public static State getState(final int meta) {
		return State.values()[meta & 0b11];
	}

	public static int setState(final int meta, final State state) {
		return (meta & ~0b11) | state.ordinal();
	}

	public static SoilType getSoilType(final int meta) {
		int t = (meta & 0b111100) >> 2;
		if (t > SoilType.values().length) {
			return SoilType.CLAY_LOAM;
		}
		return SoilType.values()[t];
	}

	public static int setSoilType(final int meta, final SoilType type) {
		return (meta & ~0b111100) | ((type == null) ? 0 : type.ordinal() << 2);
	}

	@SideOnly(Side.CLIENT) public IIcon icon_processing;
	@SideOnly(Side.CLIENT) public IIcon icon_completed;

	public BlockSoilCauldron() {
		this.setBlockName("soil_cauldron");
		this.setBlockTextureName("cauldron");
		this.setHardness(2.0F);
		this.needsRandomTick = true;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void registerBlockIcons(final IIconRegister reg) {
		super.registerBlockIcons(reg);
		this.icon_processing = reg.registerIcon(CRWG.ident("soil_cauldron_processing"));
		this.icon_completed = reg.registerIcon(CRWG.ident("soil_cauldron_complete"));
	}

	@Override
	public int getRenderType() {
		return BlockRenderIDs.SOIL_CAULDRON.id;
	}

	@Override
	public void updateTick(
		final World world, final int x, final int y, final int z, final Random rand
	) {
		int meta = world.getBlockMetadata(x, y, z);
		if (getState(meta) == State.PROCESSING) {
			world.setBlockMetadataWithNotify(x, y, z, setState(meta, State.COMPLETED), 2);
			world.func_147453_f(x, y, z, this);
		}
	}

	@Override
	public boolean onBlockActivated(
		final World world,
		final int x, final int y, final int z,
		final EntityPlayer player,
		final int side,
		final float sx, final float sy, final float sz
	) {
		if (world.isRemote) {
			return true;
		}

		int meta = world.getBlockMetadata(x, y, z);
		State state = getState(meta);

		ItemStack stack = player.inventory.getCurrentItem();
		if (stack == null) {
			if (state == State.COMPLETED) {
				world.setBlock(x, y, z, Blocks.cauldron, 0, 2);
				world.func_147453_f(x, y, z, this);
				int silt = 0, clay = 0, sand = 0;
				switch (getSoilType(meta)) {
				case SANDY_LOAM:
					silt = 3;
					clay = 2;
					sand = 4;
					break;
				case SANDY_CLAY:
					silt = 1;
					clay = 4;
					sand = 4;
					break;
				case SANDY_CLAY_LOAM:
					silt = 2;
					clay = 3;
					sand = 4;
					break;
				case LOAM:
					silt = 3;
					clay = 3;
					sand = 3;
					break;
				case SILTY_LOAM:
					silt = 4;
					clay = 2;
					sand = 3;
					break;
				case SILTY_CLAY_LOAM:
					silt = 4;
					clay = 3;
					sand = 2;
					break;
				case SILTY_CLAY:
					silt = 4;
					clay = 4;
					sand = 1;
					break;
				case CLAY_LOAM:
					silt = 2;
					clay = 4;
					sand = 3;
					break;
				}
				for (int s = 0; s < silt; s++) {
					this.dropBlockAsItem(world, x, y + 1, z, new ItemStack(ModItems.silt_pile));
				}
				for (int c = 0; c < clay; c++) {
					this.dropBlockAsItem(world, x, y + 1, z, new ItemStack(Items.clay_ball));
				}
				for (int s = 0; s < sand; s++) {
					this.dropBlockAsItem(world, x, y + 1, z, new ItemStack(ModItems.sand_pile));
				}
				return true;
			}
			return false;
		}

		if (stack.getItem() == Items.potionitem) {
			if (state == State.DRY_SOIL) {
				world.setBlockMetadataWithNotify(x, y, z, setState(meta, State.PROCESSING), 2);
				world.func_147453_f(x, y, z, this);
				if (!player.capabilities.isCreativeMode) {
					player.inventory.setInventorySlotContents(
						player.inventory.currentItem, new ItemStack(Items.glass_bottle)
					);
				}
				return true;
			}
			return false;
		}

		if (stack.getItem() instanceof ItemBlock itemblock) {
			if (state == State.EMPTY) {
				SoilType st = SoilMaps.BLOCK_TO_SOIL_MAP.get(itemblock.field_150939_a);
				if (st == null) {
					return false;
				}
				world.setBlock(
					x, y, z, this, setState(setSoilType(meta, st), State.DRY_SOIL), 2
				);
				world.func_147453_f(x, y, z, this);
				if (!player.capabilities.isCreativeMode) {
					stack.stackSize--;
				}
				return true;
			}
			return false;
		}

		if (stack.getItem() == ModItems.debug_item) {
			if (state == State.PROCESSING) {
				world.setBlockMetadataWithNotify(x, y, z, setState(meta, State.COMPLETED), 2);
				world.func_147453_f(x, y, z, this);
				return true;
			}
		}

		return false;
	}

	@Override
	public void fillWithRain(final World world, final int x, final int y, final int z) {
		int meta = world.getBlockMetadata(x, y, z);
		if (getState(meta) == State.DRY_SOIL) {
			world.setBlockMetadataWithNotify(x, y, z, setState(meta, State.PROCESSING), 2);
			world.func_147453_f(x, y, z, this);
		}
	}

	@Override
	public int getComparatorInputOverride(
		final World world, final int x, final int y, final int z, final int side
	) {
		return getState(world.getBlockMetadata(x, y, z)).ordinal();
	}

	private static enum State {
		EMPTY,
		DRY_SOIL,
		PROCESSING,
		COMPLETED
	}
}
