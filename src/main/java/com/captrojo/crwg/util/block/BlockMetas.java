package com.captrojo.crwg.util.block;

import com.captrojo.crwg.block.ModBlocks;

import net.minecraft.init.Blocks;

public abstract class BlockMetas {
	public static BlockMeta stone;
	public static BlockMeta gravel;

	public static BlockMeta snow;
	public static BlockMeta packed_ice;

	public static BlockMeta sand;
	public static BlockMeta sandstone;

	public static BlockMeta orange_sand;
	public static BlockMeta orange_sandstone;

	public static void init() {
		stone = new BlockMeta(Blocks.stone);
		gravel = new BlockMeta(Blocks.gravel);

		snow = new BlockMeta(Blocks.snow);
		packed_ice = new BlockMeta(Blocks.packed_ice);

		sand = new BlockMeta(Blocks.sand);
		sandstone = new BlockMeta(Blocks.sandstone);

		orange_sand = new BlockMeta(ModBlocks.orange_sand);
		orange_sandstone = new BlockMeta(ModBlocks.orange_sandstone);
	}
}
