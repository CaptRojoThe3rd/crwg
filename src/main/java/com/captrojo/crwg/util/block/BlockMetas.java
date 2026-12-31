package com.captrojo.crwg.util.block;

import com.captrojo.crwg.block.ModBlocks;

import net.minecraft.init.Blocks;

public abstract class BlockMetas {
	public static IBlockMeta stone;
	public static IBlockMeta gravel;

	public static IBlockMeta snow;
	public static IBlockMeta packed_ice;

	public static IBlockMeta sand;
	public static IBlockMeta sandstone;
	public static IBlockMeta cut_sandstone;

	public static IBlockMeta orange_sand;
	public static IBlockMeta orange_sandstone;

	public static IBlockMeta oak_planks;
	public static IBlockMeta spruce_planks;
	public static IBlockMeta birch_planks;
	public static IBlockMeta jungle_planks;
	public static IBlockMeta acacia_planks;
	public static IBlockMeta dark_oak_planks;

	public static IBlockMeta oak_log;
	public static IBlockMeta spruce_log;
	public static IBlockMeta birch_log;
	public static IBlockMeta jungle_log;
	public static IBlockMeta acacia_log;
	public static IBlockMeta dark_oak_log;

	public static IBlockMeta spruce_leaf;

	public static IBlockMeta flower_dandelion;
	public static IBlockMeta flower_poppy;
	public static IBlockMeta flower_blue_orchid;
	public static IBlockMeta flower_allium;
	public static IBlockMeta flower_houstonia;
	public static IBlockMeta flower_tulip_red;
	public static IBlockMeta flower_tulip_orange;
	public static IBlockMeta flower_tulip_white;
	public static IBlockMeta flower_tulip_pink;
	public static IBlockMeta flower_oxeye_daisy;

	public static IBlockMeta melon_stem_fullygrown;
	public static IBlockMeta pumpkin_stem_fullygrown;
	public static IBlockMeta melon;
	public static IBlockMeta pumpkin;

	public static IBlockMeta tall_grass;
	public static IBlockMeta fern;

	public static IBlockMeta dry_short_grass_a;
	public static IBlockMeta dry_short_grass_b;
	public static IBlockMeta dry_short_grass_c;
	public static IBlockMeta dry_short_grass_d;

	public static void init() {
		stone = new ConstBlockMeta(Blocks.stone);
		gravel = new ConstBlockMeta(Blocks.gravel);

		snow = new ConstBlockMeta(Blocks.snow);
		packed_ice = new ConstBlockMeta(Blocks.packed_ice);

		sand = new ConstBlockMeta(Blocks.sand);
		sandstone = new ConstBlockMeta(Blocks.sandstone, 0);
		cut_sandstone = new ConstBlockMeta(Blocks.sandstone, 2);

		orange_sand = new ConstBlockMeta(ModBlocks.orange_sand);
		orange_sandstone = new ConstBlockMeta(ModBlocks.orange_sandstone);

		oak_planks = new ConstBlockMeta(Blocks.planks, 0);
		spruce_planks = new ConstBlockMeta(Blocks.planks, 1);
		birch_planks = new ConstBlockMeta(Blocks.planks, 2);
		jungle_planks = new ConstBlockMeta(Blocks.planks, 3);
		acacia_planks = new ConstBlockMeta(Blocks.planks, 4);
		dark_oak_planks = new ConstBlockMeta(Blocks.planks, 5);

		oak_log = new ConstBlockMeta(Blocks.log, 0);
		spruce_log = new ConstBlockMeta(Blocks.log, 1);
		birch_log = new ConstBlockMeta(Blocks.log, 2);
		jungle_log = new ConstBlockMeta(Blocks.log, 3);
		acacia_log = new ConstBlockMeta(Blocks.log2, 0);
		dark_oak_log = new ConstBlockMeta(Blocks.log2, 1);

		spruce_leaf = new ConstBlockMeta(Blocks.leaves, 1);

		flower_dandelion = new ConstBlockMeta(Blocks.yellow_flower);
		flower_poppy = new ConstBlockMeta(Blocks.red_flower, 0);
		flower_blue_orchid = new ConstBlockMeta(Blocks.red_flower, 1);
		flower_allium = new ConstBlockMeta(Blocks.red_flower, 2);
		flower_houstonia = new ConstBlockMeta(Blocks.red_flower, 3);
		flower_tulip_red = new ConstBlockMeta(Blocks.red_flower, 4);
		flower_tulip_orange = new ConstBlockMeta(Blocks.red_flower, 5);
		flower_tulip_white = new ConstBlockMeta(Blocks.red_flower, 6);
		flower_tulip_pink = new ConstBlockMeta(Blocks.red_flower, 7);
		flower_oxeye_daisy = new ConstBlockMeta(Blocks.red_flower, 8);

		melon_stem_fullygrown = new ConstBlockMeta(Blocks.melon_stem, 7);
		pumpkin_stem_fullygrown = new ConstBlockMeta(Blocks.pumpkin_stem, 7);
		melon = new ConstBlockMeta(Blocks.melon_block);
		pumpkin = new ConstBlockMeta(Blocks.pumpkin);

		tall_grass = new ConstBlockMeta(Blocks.tallgrass, 1);
		fern = new ConstBlockMeta(Blocks.tallgrass, 2);

		dry_short_grass_a = new ConstBlockMeta(ModBlocks.dry_grass, 0);
		dry_short_grass_b = new ConstBlockMeta(ModBlocks.dry_grass, 1);
		dry_short_grass_c = new ConstBlockMeta(ModBlocks.dry_grass, 2);
		dry_short_grass_d = new ConstBlockMeta(ModBlocks.dry_grass, 3);
	}
}
