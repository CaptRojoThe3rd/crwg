package com.captrojo.crwg.world.gen;

import com.captrojo.crwg.annotation.SetBlockFlags;
import com.captrojo.crwg.util.block.BlockMeta;
import com.captrojo.crwg.util.block.IBlockMeta;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.data.LandType;
import com.captrojo.crwg.world.gen.placement.PlacementChecks;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.world.World;

import net.minecraftforge.common.IPlantable;
import net.minecraftforge.common.util.ForgeDirection;

public interface GenWorld {
	World world();

	@SetBlockFlags int flags();

	boolean setBlock(int x, int y, int z, Block block);

	boolean setBlock(int x, int y, int z, Block block, int meta);

	boolean setBlock(int x, int y, int z, IBlockMeta bm);

	boolean setBlock(int x, int y, int z, IBlockMeta bm, int meta);

	Block getBlock(int x, int y, int z);

	int getMeta(int x, int y, int z);

	BlockMeta getBlockMeta(int x, int y, int z);

	void getPutBlockMeta(int x, int y, int z, BlockMeta reuse);

	int getTopHeight(int x, int z);

	LandType getLandType(int x, int z);

	int getSubspeciesVal(int x, int z);

	int getGndHeight(int x, int z);

	default boolean setBlock(BlockPos pos, Block block) {
		return this.setBlock(pos.x, pos.y, pos.z, block);
	}

	default boolean setBlock(BlockPos pos, Block block, int meta) {
		return this.setBlock(pos.x, pos.y, pos.z, block, meta);
	}

	default boolean setBlock(BlockPos pos, IBlockMeta bm) {
		return this.setBlock(pos.x, pos.y, pos.z, bm);
	}

	default boolean setBlock(BlockPos pos, IBlockMeta bm, int meta) {
		return this.setBlock(pos.x, pos.y, pos.z, bm, meta);
	}

	default boolean setLeafBlock(BlockPos pos, Block block) {
		if (PlacementChecks.isReplaceableByLeaves(this.world(), pos.x, pos.y, pos.z)) {
			return this.setBlock(pos, block);
		}
		return false;
	}

	default boolean setLeafBlock(BlockPos pos, IBlockMeta block) {
		if (PlacementChecks.isReplaceableByLeaves(this.world(), pos.x, pos.y, pos.z)) {
			return this.setBlock(pos, block);
		}
		return false;
	}

	default Block getBlock(BlockPos pos) {
		return this.getBlock(pos.x, pos.y, pos.z);
	}

	default int getMeta(BlockPos pos) {
		return this.getMeta(pos.x, pos.y, pos.z);
	}

	default BlockMeta getBlockMeta(BlockPos pos) {
		return this.getBlockMeta(pos.x, pos.y, pos.z);
	}

	default void getPutBlockMeta(BlockPos pos, BlockMeta reuse) {
		this.getPutBlockMeta(pos.x, pos.y, pos.z, reuse);
	}

	default int getTopHeight(BlockPos pos) {
		return this.getTopHeight(pos.x, pos.z);
	}

	default void getPutTopHeight(BlockPos pos) {
		pos.y = this.getTopHeight(pos.x, pos.z);
	}

	default LandType getLandType(BlockPos pos) {
		return this.getLandType(pos.x, pos.z);
	}

	default int getSubspeciesVal(BlockPos pos) {
		return this.getSubspeciesVal(pos.x, pos.z);
	}

	default int getGndHeight(BlockPos pos) {
		return this.getGndHeight(pos.x, pos.z);
	}

	default void getPutGndHeight(BlockPos pos) {
		pos.y = this.getGndHeight(pos.x, pos.z);
	}

	default boolean isAir(int x, int y, int z) {
		return this.world().isAirBlock(x, y, z);
	}

	default boolean isAir(BlockPos pos) {
		return this.isAir(pos.x, pos.y, pos.z);
	}

	default boolean isSolidOrLiquid(int x, int y, int z) {
		Block block = this.getBlock(x, y, z);
		return block.isOpaqueCube() || block.getMaterial().isLiquid();
	}

	default boolean isSolidOrLiquid(BlockPos pos) {
		return this.isSolidOrLiquid(pos.x, pos.y, pos.z);
	}

	default boolean isWater(BlockPos pos) {
		return this.getBlock(pos).getMaterial() == Material.water;
	}

	default boolean canStay(BlockPos pos, Block block) {
		return block.canBlockStay(this.world(), pos.x, pos.y, pos.z);
	}

	default boolean canStay(BlockPos pos, IBlockMeta bm) {
		return bm.block().canBlockStay(this.world(), pos.x, pos.y, pos.z);
	}

	default boolean canPlaceAt(BlockPos pos, Block block) {
		return block.canPlaceBlockAt(this.world(), pos.x, pos.y, pos.z);
	}

	default boolean canPlaceAt(BlockPos pos, IBlockMeta bm) {
		return bm.block().canPlaceBlockAt(this.world(), pos.x, pos.y, pos.z);
	}

	default boolean canSustain(BlockPos pos, IPlantable plant) {
		return this.getBlock(pos).canSustainPlant(
			this.world(), pos.x, pos.y, pos.z, ForgeDirection.UP, plant
		);
	}

	default void onPlantGrow(BlockPos pos) {
		this.getBlock(pos).onPlantGrow(this.world(), pos.x, pos.y - 1, pos.z, pos.x, pos.y, pos.z);
	}
}
