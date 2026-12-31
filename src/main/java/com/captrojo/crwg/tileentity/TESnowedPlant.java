package com.captrojo.crwg.tileentity;

import javax.annotation.Nullable;

import com.captrojo.crwg.block.ModBlocks;

import net.minecraft.block.Block;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.MathHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class TESnowedPlant extends TileEntity {
	public Block plant_block;
	public int snow_layers;

	public TESnowedPlant() {
	}

	public TESnowedPlant(final Block plant_block) {
		this.plant_block = plant_block;
	}

	public void breakBlock(final World world, final boolean drop) {
		final int x = this.xCoord, y = this.yCoord, z = this.zCoord;
		if (this.plant_block instanceof BlockDoublePlant) {
			int meta = world.getBlockMetadata(x, y, z);
			if (BlockDoublePlant.func_149887_c(meta) && this.snow_layers == 0) {
				world.setBlock(x, y, z, Blocks.air, 0, 2);
				world.setBlock(x, y - 1, z, Blocks.snow_layer, this.snow_layers - 1, 3);
				this.plant_block.dropBlockAsItem(world, x, y, z, meta, 0);
				return;
			}
		}
		this.meltSnow(world, drop);
	}

	public void meltSnow(final World world, final boolean drop) {
		final int x = this.xCoord, y = this.yCoord, z = this.zCoord;
		int meta = world.getBlockMetadata(x, y, z);
		if (drop) {
			ModBlocks.snowed_plant.dropBlockAsItem(world, x, y, z, 0, 0);
		}
		if (this.plant_block instanceof BlockDoublePlant) {
			if (BlockDoublePlant.func_149887_c(meta)) {
				this.snow_layers = 0;
			} else {
				world.setBlock(x, y, z, this.plant_block, meta, 2);
				world.setBlock(x, y + 1, z, this.plant_block, meta | 0b1000, 2);
			}
		} else {
			world.setBlock(x, y, z, this.plant_block, meta, 3);
		}
	}

	public void addSnow(final World world) {
		final int x = this.xCoord, y = this.yCoord, z = this.zCoord;
		if (this.plant_block instanceof BlockDoublePlant) {
			int meta = world.getBlockMetadata(x, y, z);
			if (BlockDoublePlant.func_149887_c(meta)) {
				TESnowedPlant te = TESnowedPlant.get(world, x, y - 1, z);
				if (te == null) {
					this.invalidate();
					world.setBlockToAir(x, y, z);
				}
				if (te.canAddSnow()) {
					te.addSnow(world);
					return;
				}
			}
		}
		this.snow_layers++;
		world.markBlockForUpdate(x, y, z);
	}

	public boolean canAddSnow() {
		return this.snow_layers < 8;
	}

	@Override
	public void readFromNBT(final NBTTagCompound nbt) {
		super.readFromNBT(nbt);
		this.plant_block = Block.getBlockById(nbt.getInteger("Block"));
		if (this.plant_block == null) {
			this.plant_block = Blocks.air;
			this.invalidate();
		}
		this.snow_layers = MathHelper.clamp_int(nbt.getByte("Snow"), 0, 8);
	}

	@Override
	public void writeToNBT(final NBTTagCompound nbt) {
		super.writeToNBT(nbt);
		nbt.setInteger("Block", Block.getIdFromBlock(this.plant_block));
		nbt.setByte("Snow", (byte) this.snow_layers);
	}

	@Override
	public Packet getDescriptionPacket() {
		NBTTagCompound nbt = new NBTTagCompound();
		this.writeToNBT(nbt);
		return new S35PacketUpdateTileEntity(this.xCoord, this.yCoord, this.zCoord, 0, nbt);
	}

	@Override
	public void onDataPacket(final NetworkManager net, final S35PacketUpdateTileEntity packet) {
		this.readFromNBT(packet.func_148857_g());
	}

	@Override
	public boolean canUpdate() {
		return false;
	}

	public static @Nullable TESnowedPlant get(final IBlockAccess world, final int x, final int y, final int z) {
		if (world.getTileEntity(x, y, z) instanceof TESnowedPlant te) {
			return te;
		}
		return null;
	}

	public static void initAt(
		final World world,
		final int x, final int y, final int z,
		final Block block,
		final int meta,
		final int snow_level
	) {
		world.setBlock(x, y, z, ModBlocks.snowed_plant, meta, 3);
		TESnowedPlant te = get(world, x, y, z);
		if (te != null) {
			te.plant_block = block;
			te.snow_layers = snow_level;
		}
	}
}
