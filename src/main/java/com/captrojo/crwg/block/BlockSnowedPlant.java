package com.captrojo.crwg.block;

import java.util.ArrayList;
import java.util.Random;

import com.captrojo.crwg.client.render.block.BlockRenderIDs;
import com.captrojo.crwg.tileentity.TESnowedPlant;

import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.BlockFarmland;
import net.minecraft.block.BlockSnow;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

import net.minecraftforge.common.EnumPlantType;
import net.minecraftforge.common.IPlantable;
import net.minecraftforge.common.util.ForgeDirection;

import cpw.mods.fml.common.Optional;
import jss.notfine.util.IFaceObstructionCheckHelper;

@Optional.Interface(iface = "jss.notfine.util.IFaceObstructionCheckHelper", modid = "angelica")
public class BlockSnowedPlant extends BlockSnow implements
	ITileEntityProvider, IPlantable, IFaceObstructionCheckHelper {

	public BlockSnowedPlant() {
		this.setBlockName("snowed_plant");
		this.setCreativeTab(null);
		this.setStepSound(Block.soundTypeSnow);
		this.setHardness(Blocks.snow_layer.blockHardness);
		this.setHarvestLevel("shovel", 0);
	}

	protected void checkAndDropBlock(final World world, final int x, final int y, final int z) {
		if (!this.canBlockStay(world, x, y, z)) {
			this.dropBlockAsItem(world, x, y, z, world.getBlockMetadata(x, y, z), 0);
			world.setBlock(x, y, z, Blocks.air, 0, 2);
		}
	}

	@Override
	public int getRenderType() {
		return BlockRenderIDs.SNOWED_PLANT.id;
	}

	@Override
	public AxisAlignedBB getCollisionBoundingBoxFromPool(
		final World world, final int x, final int y, final int z
	) {
		TESnowedPlant te = TESnowedPlant.get(world, x, y, z);
		int layers = (te == null) ? 0 : te.snow_layers;
		if (layers == 0) {
			return null;
		}
		double height = (double) (layers - 1) / 8.0;
		return AxisAlignedBB.getBoundingBox(
			(double) x + this.minX, (double) y + this.minY, (double) z + this.minZ,
			(double) x + this.maxX, (double) y + height, (double) z + this.maxZ
		);
	}

	@Override
	public void setBlockBoundsBasedOnState(final IBlockAccess world, final int x, final int y, final int z) {
		TESnowedPlant te = TESnowedPlant.get(world, x, y, z);
		if (te == null || te.snow_layers == 0) {
			this.func_150154_b(7);
		} else {
			this.func_150154_b(te.snow_layers - 1);
		}
	}

	@Override
	public void onNeighborBlockChange(
		final World world, final int x, final int y, final int z, final Block neighbor
	) {
		super.onNeighborBlockChange(world, x, y, z, neighbor);
		this.checkAndDropBlock(world, x, y, z);
	}

	@Override
	public void updateTick(final World world, final int x, final int y, final int z, final Random random) {
		if (world.getSavedLightValue(EnumSkyBlock.Block, x, y, z) > 11) {
			TileEntity te0 = world.getTileEntity(x, y, z);
			if (!(te0 instanceof TESnowedPlant te)) {
				world.setBlockToAir(x, y, z);
				return;
			}
			te.meltSnow(world, false);
		}
		this.checkAndDropBlock(world, x, y, z);
	}

	@Override
	public boolean canPlaceBlockAt(final World world, final int x, final int y, final int z) {
		Block below = world.getBlock(x, y - 1, z);
		if (below == this) {
			return true;
		} else if (below instanceof BlockFarmland) {
			return true;
		}
		return super.canPlaceBlockAt(world, x, y, z) && this.canBlockStay(world, x, y, z);
	}

	@Override
	public boolean canBlockStay(final World world, final int x, final int y, final int z) {
		TESnowedPlant te = TESnowedPlant.get(world, x, y, z);
		if (te == null) {
			return false;
		}
		Block below = world.getBlock(x, y - 1, z);
		if (below == this) {
			return true;
		}
		return below.canSustainPlant(
			world, x, y - 1, z, ForgeDirection.UP, (IPlantable) te.plant_block
		);
	}

	@Override
	public ArrayList<ItemStack> getDrops(
		final World world, final int x, final int y, final int z, final int meta, final int fortune
	) {
		ArrayList<ItemStack> ret = new ArrayList<ItemStack>();
		TESnowedPlant te = TESnowedPlant.get(world, x, y, z);
		int count = (te == null) ? 0 : te.snow_layers;
		for (int i = 0; i < count; i++) {
			Item item = this.getItemDropped(meta, world.rand, fortune);
			if (item != null) {
				ret.add(new ItemStack(item, 1, this.damageDropped(meta)));
			}
		}
		return ret;
	}

	@Override
	public boolean isReplaceable(final IBlockAccess world, final int x, final int y, final int z) {
		return false;
	}

	@Override
	public TileEntity createNewTileEntity(final World world, final int meta) {
		return new TESnowedPlant();
	}

	@Override
	public EnumPlantType getPlantType(final IBlockAccess world, final int x, final int y, final int z) {
		TESnowedPlant te = TESnowedPlant.get(world, x, y, z);
		return (te == null) ? null : ((IPlantable) te.plant_block).getPlantType(world, x, y, z);
	}

	@Override
	public Block getPlant(final IBlockAccess world, final int x, final int y, final int z) {
		TESnowedPlant te = TESnowedPlant.get(world, x, y, z);
		return (te == null) ? null : te.plant_block;
	}

	@Override
	public int getPlantMetadata(final IBlockAccess world, final int x, final int y, final int z) {
		return world.getBlockMetadata(x, y, z);
	}

	@Optional.Method(modid = "angelica")
	@Override
	public boolean isFaceNonObstructing(
		final IBlockAccess world,
		final int x, final int y, final int z,
		final int side,
		final double other_min_x, final double other_min_y, final double other_min_z,
		final double other_max_x, final double other_max_y, final double other_max_z
	) {
		if (this.getRenderBlockPass() == 1) {
			return true;
		}
		TESnowedPlant te = TESnowedPlant.get(world, x, y, z);
		int snow_layers = (te == null) ? 0 : te.snow_layers;
		switch (side) {
		case 0:
			return snow_layers != 8;
		case 1:
			return false;
		default:
			return other_max_y > ((float) snow_layers * 0.125F);
		}
	}

	public static boolean tryPlaceAt(final World world, final int x, final int y, final int z) {
		Block block = world.getBlock(x, y, z);
		if (block instanceof BlockBush) {
			int meta = world.getBlockMetadata(x, y, z);
			if (block instanceof BlockDoublePlant) {
				if (BlockDoublePlant.func_149887_c(meta)) {
					meta = world.getBlockMetadata(x, y - 1, z);
					TESnowedPlant.initAt(world, x, y - 1, z, block, meta, 1);
					TESnowedPlant.initAt(world, x, y, z, block, meta | 0b1000, 0);
				} else {
					TESnowedPlant.initAt(world, x, y, z, block, meta, 1);
					TESnowedPlant.initAt(world, x, y + 1, z, block, meta | 0b1000, 0);
				}
			} else {
				TESnowedPlant.initAt(world, x, y, z, block, meta, 1);
			}
		} else if (block == ModBlocks.snowed_plant) {
			TESnowedPlant te = TESnowedPlant.get(world, x, y, z);
			if (te == null) {
				world.setBlock(x, y, z, Blocks.air, 0, 4);
				return false;
			}
			if (!te.canAddSnow()) {
				return false;
			}
			te.addSnow(world);
		} else {
			return false;
		}
		return true;
	}
}
