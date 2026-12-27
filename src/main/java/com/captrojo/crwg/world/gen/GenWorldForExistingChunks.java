package com.captrojo.crwg.world.gen;

import com.github.bsideup.jabel.Desugar;

import com.captrojo.crwg.annotation.SetBlockFlags;
import com.captrojo.crwg.mixins.interfaces.WorldCRWG;
import com.captrojo.crwg.util.block.BlockMeta;
import com.captrojo.crwg.util.block.IBlockMeta;
import com.captrojo.crwg.world.biome.data.LandType;

import net.minecraft.block.Block;
import net.minecraft.world.World;

@Desugar
public record GenWorldForExistingChunks(World world, WorldCRWG world_crwg) implements GenWorld {
	public GenWorldForExistingChunks(final World world) {
		this(world, (WorldCRWG) world);
	}

	@Override
	public @SetBlockFlags int flags() {
		return 3;
	}

	@Override
	public boolean setBlock(final int x, final int y, final int z, final Block block) {
		return this.world.setBlock(x, y, z, block, 0, 3);
	}

	@Override
	public boolean setBlock(final int x, final int y, final int z, final Block block, final int meta) {
		return this.world.setBlock(x, y, z, block, meta, 3);
	}

	@Override
	public boolean setBlock(final int x, final int y, final int z, final IBlockMeta bm) {
		return this.world.setBlock(x, y, z, bm.block(), bm.meta(), 3);
	}

	@Override
	public boolean setBlock(final int x, final int y, final int z, final IBlockMeta bm, final int meta) {
		return this.world.setBlock(x, y, z, bm.block(), bm.meta() | meta, 3);
	}

	@Override
	public Block getBlock(final int x, final int y, final int z) {
		return this.world.getBlock(x, y, z);
	}

	@Override
	public int getMeta(final int x, final int y, final int z) {
		return this.world.getBlockMetadata(x, y, z);
	}

	@Override
	public BlockMeta getBlockMeta(final int x, final int y, final int z) {
		return new BlockMeta(this.getBlock(x, y, z), this.getMeta(x, y, z));
	}

	@Override
	public void getPutBlockMeta(final int x, final int y, final int z, final BlockMeta reuse) {
		reuse.block = this.getBlock(x, y, z);
		reuse.meta = this.getMeta(x, y, z);
	}

	@Override
	public int getTopHeight(final int x, final int z) {
		return this.world.getHeightValue(x, z);
	}

	@Override
	public LandType getLandType(final int x, final int z) {
		return this.world_crwg.crwg$getLandType(x, z);
	}

	@Override
	public int getSubspeciesVal(final int x, final int z) {
		return this.world_crwg.crwg$getSubspeciesVal(x, z);
	}

	@Override
	public int getGndHeight(final int x, final int z) {
		return this.world_crwg.crwg$getGndHeight(x, z);
	}

}
