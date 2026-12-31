package com.captrojo.crwg.event;

import com.captrojo.crwg.util.block.IBlockMeta;

import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;

import net.minecraftforge.event.terraingen.BiomeEvent;

public class VillageBlockPaletteEvent extends BiomeEvent {
	public final VillageBlockPaletteEvent.Operation operation;
	public final World world;

	public final Block original_block;
	public final int original_meta;

	/* Block to be replaced in a fill operation (if applicable) */
	public final Block original_replace_block;

	/* Position of single block placement operation, or first corner of fill operation */
	public final int x1, y1, z1;
	/* Second corner of fill operation */
	public final int x2, y2, z2;

	public Block new_block;
	public int new_meta;

	public Block new_replace_block;
	public int new_replace_meta;

	public VillageBlockPaletteEvent(
		final World world,
		final BiomeGenBase biome,
		final Block block,
		final int meta,
		final int x1, final int y1, final int z1,
		final boolean checked
	) {
		this(
			checked ? Operation.SINGLE_BLOCK_CHECKED : Operation.SINGLE_BLOCK,
			world, biome, block, meta, null, x1, y1, z1, 0, 0, 0
		);
	}

	public VillageBlockPaletteEvent(
		final World world,
		final BiomeGenBase biome,
		final Block block,
		final Block replace_block,
		final int x1, final int y1, final int z1,
		final int x2, final int y2, final int z2
	) {
		this(Operation.FILL_AREA, world, biome, block, 0, replace_block, x1, y1, z1, x2, y2, z2);
	}

	private VillageBlockPaletteEvent(
		final VillageBlockPaletteEvent.Operation operation,
		final World world,
		final BiomeGenBase biome,
		final Block block,
		final int meta,
		final Block replace_block,
		final int x1, final int y1, final int z1,
		final int x2, final int y2, final int z2
	) {
		super(biome);
		this.operation = operation;
		this.world = world;
		this.original_block = block;
		this.original_meta = meta;
		this.original_replace_block = replace_block;
		this.x1 = x1;
		this.y1 = y1;
		this.z1 = z1;
		this.x2 = x2;
		this.y2 = y2;
		this.z2 = z2;

		this.new_block = block;
		this.new_meta = meta;
		this.new_replace_block = replace_block;
		this.new_replace_meta = 0;
	}

	public void changeLogBlock(final IBlockMeta bm) {
		this.new_meta &= ~0b11;
		this.new_meta |= bm.meta();
		this.changeBlock(bm.block());
	}

	public void changeBlock(final IBlockMeta bm) {
		this.changeBlock(bm.block(), bm.meta());
	}

	public void changeBlock(final Block block, final int meta) {
		this.setResult(Result.DENY);
		this.new_block = block;
		this.new_meta = meta;
	}

	public void changeBlock(final Block block) {
		this.setResult(Result.DENY);
		this.new_block = block;
	}

	public void changeReplaceBlock(final Block block, final int meta) {
		this.setResult(Result.DENY);
		this.new_replace_block = block;
		this.new_replace_meta = meta;
	}

	public static enum Operation {
		SINGLE_BLOCK,
		SINGLE_BLOCK_CHECKED,
		FILL_AREA
	}
}
