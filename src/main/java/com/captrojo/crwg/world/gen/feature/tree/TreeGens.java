package com.captrojo.crwg.world.gen.feature.tree;

import java.util.Random;

import com.captrojo.crwg.block.ModBlocks;
import com.captrojo.crwg.block.WoodBlocks;

import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenCanopyTree;
import net.minecraft.world.gen.feature.WorldGenForest;
import net.minecraft.world.gen.feature.WorldGenMegaJungle;
import net.minecraft.world.gen.feature.WorldGenSavannaTree;
import net.minecraft.world.gen.feature.WorldGenTrees;
import net.minecraft.world.gen.feature.WorldGenerator;

public abstract class TreeGens {
	public static WorldGenerator oak;
	public static WorldGenerator oak_big;
	public static WorldGenerator oak_swamp;
	public static WorldGenerator oak_shrub;

	public static WorldGenerator birch;
	public static WorldGenerator birch_tall;

	public static WorldGenerator spruce_tiny;
	public static WorldGenerator spruce;
	public static WorldGenerator spruce_big;
	public static WorldGenerator spruce_shrub;

	public static WorldGenerator jungle_small;
	public static WorldGenerator jungle_large;
	public static WorldGenerator jungle_shrub;

	public static WorldGenerator acacia;
	public static WorldGenerator acacia_shrub;

	public static WorldGenerator dark_oak;

	public static WorldGenerator bald_cypress_n;
	public static WorldGenerator bald_cypress;

	public static WorldGenerator cedar_tiny_n;
	public static WorldGenerator cedar_tiny;
	public static WorldGenerator cedar_small;
	public static WorldGenerator cedar_big;
	public static WorldGenerator cedar_shrub;

	public static WorldGenerator chroma_red_small_n;
	public static WorldGenerator chroma_red;
	public static WorldGenerator chroma_red_big;
	public static WorldGenerator chroma_red_shrub;

	public static WorldGenerator chroma_green_small_n;
	public static WorldGenerator chroma_green;
	public static WorldGenerator chroma_green_big;
	public static WorldGenerator chroma_green_shrub;

	public static WorldGenerator chroma_blue_small_n;
	public static WorldGenerator chroma_blue;
	public static WorldGenerator chroma_blue_big;
	public static WorldGenerator chroma_blue_shrub;

	public static WorldGenerator chroma_violet_small_n;
	public static WorldGenerator chroma_violet;
	public static WorldGenerator chroma_violet_big;
	public static WorldGenerator chroma_violet_shrub;

	public static WorldGenerator enchanted_ash_n;
	public static WorldGenerator enchanted_ash;

	public static WorldGenerator palm_n;
	public static WorldGenerator palm;

	public static WorldGenerator pine_tiny_n;
	public static WorldGenerator pine_tiny;
	public static WorldGenerator pine_small;
	public static WorldGenerator pine_med;
	public static WorldGenerator pine_big;
	public static WorldGenerator pine_shrub;

	public static WorldGenerator tamarack_tiny_n;
	public static WorldGenerator tamarack_tiny;

	public static WorldGenerator violet_tiny_n;
	public static WorldGenerator violet_small;
	public static WorldGenerator violet_big;

	public static WorldGenerator willow_black_n;
	public static WorldGenerator willow_black;

	public static WorldGenerator willow_white_n;
	public static WorldGenerator willow_white;

	public static void init() {
		oak = new WorldGenTrees(false);
		oak_big = new WorldGenBigTreeF(false, 7, 20);
		oak_swamp = new WorldGenSwampTree(false, Blocks.log, Blocks.leaves);
		oak_shrub = new WorldGenTreeShrub(Blocks.log, 0, Blocks.leaves, 0);

		birch = new WorldGenForest(false, false);
		birch_tall = new WorldGenForest(false, true);

		spruce_tiny = new WorldGenSmallSpruceTree(false, Blocks.log, 1, Blocks.leaves, 1);
		spruce = new WorldGenTallTree(false, 9, 17, false, false, Blocks.log, 1, Blocks.leaves, 1);
		spruce_big = new WorldGenTallTree(false, 18, 35, true, true, Blocks.log, 1, Blocks.leaves, 1);
		spruce_shrub = new WorldGenTreeShrub(Blocks.log, 1, Blocks.leaves, 1);

		jungle_small = new WorldGenTrees(false, 9, 3, 3, true);
		jungle_large = new WorldGenMegaJungle(false, 10, 20, 3, 3);
		jungle_shrub = new WorldGenTreeShrub(3, 3);

		acacia = new WorldGenSavannaTree(false);
		acacia_shrub = new WorldGenTreeShrub(Blocks.log2, 0, Blocks.leaves2, 0);

		dark_oak = new WorldGenCanopyTree(false);

		bald_cypress_n = new WorldGenBaldCypressTree(true);
		bald_cypress = new WorldGenBaldCypressTree(false);

		cedar_tiny_n = new WorldGenSmallSpruceTree(true, WoodBlocks.CEDAR.log, ModBlocks.leaf_cedar);
		cedar_tiny = new WorldGenSmallSpruceTree(false, WoodBlocks.CEDAR.log, ModBlocks.leaf_cedar);
		cedar_small = new WorldGenTallTree(false, 9, 16, false, false, WoodBlocks.CEDAR.log, ModBlocks.leaf_cedar);
		cedar_big = new WorldGenTallTree(false, 18, 35, true, true, WoodBlocks.CEDAR.log, ModBlocks.leaf_cedar);
		cedar_shrub = new WorldGenTreeShrub(WoodBlocks.CEDAR.log, ModBlocks.leaf_cedar);

		chroma_red_small_n = new WorldGenBigTreeF(true, 5, 8, WoodBlocks.CHROMA_RED.log, ModBlocks.leaf_chroma_red);
		chroma_red = new WorldGenBigTreeF(false, 6, 16, WoodBlocks.CHROMA_RED.log, ModBlocks.leaf_chroma_red);
		chroma_red_big = (new WorldGenBigTreeF(false, 10, 18, WoodBlocks.CHROMA_RED.log, ModBlocks.leaf_chroma_red)).big();
		chroma_red_shrub = new WorldGenTreeShrub(WoodBlocks.CHROMA_RED.log, ModBlocks.leaf_chroma_red);

		chroma_green_small_n = new WorldGenBigTreeF(true, 5, 8, WoodBlocks.CHROMA_GREEN.log, ModBlocks.leaf_chroma_green);
		chroma_green = new WorldGenBigTreeF(false, 6, 16, WoodBlocks.CHROMA_GREEN.log, ModBlocks.leaf_chroma_green);
		chroma_green_big = (new WorldGenBigTreeF(false, 10, 18, WoodBlocks.CHROMA_GREEN.log, ModBlocks.leaf_chroma_green)).big();
		chroma_green_shrub = new WorldGenTreeShrub(WoodBlocks.CHROMA_GREEN.log, ModBlocks.leaf_chroma_green);

		chroma_blue_small_n = new WorldGenBigTreeF(true, 5, 8, WoodBlocks.CHROMA_BLUE.log, ModBlocks.leaf_chroma_blue);
		chroma_blue = new WorldGenBigTreeF(false, 6, 16, WoodBlocks.CHROMA_BLUE.log, ModBlocks.leaf_chroma_blue);
		chroma_blue_big = (new WorldGenBigTreeF(false, 10, 18, WoodBlocks.CHROMA_BLUE.log, ModBlocks.leaf_chroma_blue)).big();
		chroma_blue_shrub = new WorldGenTreeShrub(WoodBlocks.CHROMA_BLUE.log, ModBlocks.leaf_chroma_blue);

		chroma_violet_small_n = new WorldGenBigTreeF(true, 5, 8, WoodBlocks.CHROMA_VIOLET.log, ModBlocks.leaf_chroma_violet);
		chroma_violet = new WorldGenBigTreeF(false, 6, 16, WoodBlocks.CHROMA_VIOLET.log, ModBlocks.leaf_chroma_violet);
		chroma_violet_big = (new WorldGenBigTreeF(false, 10, 18, WoodBlocks.CHROMA_VIOLET.log, ModBlocks.leaf_chroma_violet)).big();
		chroma_violet_shrub = new WorldGenTreeShrub(WoodBlocks.CHROMA_VIOLET.log, ModBlocks.leaf_chroma_violet);

		enchanted_ash_n = (new WorldGenBigTreeF(true, 12, 18, WoodBlocks.ENCHANTED_ASH.log, ModBlocks.leaf_enchanted_ash)).big();
		enchanted_ash = (new WorldGenBigTreeF(false, 12, 18, WoodBlocks.ENCHANTED_ASH.log, ModBlocks.leaf_enchanted_ash)).big();

		palm_n = new FeaturePalmTree(true);
		palm = new FeaturePalmTree(false);

		pine_tiny_n = new WorldGenSmallSpruceTree(true, WoodBlocks.PINE.log, ModBlocks.leaf_pine);
		pine_tiny = new WorldGenSmallSpruceTree(false, WoodBlocks.PINE.log, ModBlocks.leaf_pine);
		pine_small = new WorldGenTallTree(false, 9, 17, false, false, WoodBlocks.PINE.log, ModBlocks.leaf_pine);
		pine_med = new WorldGenTallTree(false, 18, 25, true, true, WoodBlocks.PINE.log, ModBlocks.leaf_pine);
		pine_big = new WorldGenTallTree(false, 25, 42, true, true, WoodBlocks.PINE.log, ModBlocks.leaf_pine);
		pine_shrub = new WorldGenTreeShrub(WoodBlocks.PINE.log, ModBlocks.leaf_pine);

		tamarack_tiny_n = new WorldGenSmallSpruceTree(true, WoodBlocks.TAMARACK.log, ModBlocks.leaf_tamarack);
		tamarack_tiny = new WorldGenSmallSpruceTree(false, WoodBlocks.TAMARACK.log, ModBlocks.leaf_tamarack);

		violet_tiny_n = new WorldGenSmallSpruceTree(true, WoodBlocks.VIOLET.log, ModBlocks.leaf_violet);
		violet_small = new WorldGenTallThinPineTree(false, WoodBlocks.VIOLET.log, ModBlocks.leaf_violet, 20, 28);
		violet_big = new WorldGenTallThinPineTree(false, WoodBlocks.VIOLET.log, ModBlocks.leaf_violet, 25, 35);

		willow_black_n = new WorldGenSwampTree(true, WoodBlocks.WILLOW.log, ModBlocks.leaf_willow_black);
		willow_black = new WorldGenSwampTree(false, WoodBlocks.WILLOW.log, ModBlocks.leaf_willow_black);

		willow_white_n = new WorldGenSwampTree(true, WoodBlocks.WILLOW.log, ModBlocks.leaf_willow_white);
		willow_white = new WorldGenSwampTree(false, WoodBlocks.WILLOW.log, ModBlocks.leaf_willow_white);
	}

	public static WorldGenerator getBaldCypressSaplingGen(
		final World world, final Random rand, final int x, final int y, final int z
	) {
		return bald_cypress_n;
	}

	public static WorldGenerator getCedarSaplingGen(
		final World world, final Random rand, final int x, final int y, final int z
	) {
		return cedar_tiny_n;
	}

	public static WorldGenerator getChromaRedSaplingGen(
		final World world, final Random rand, final int x, final int y, final int z
	) {
		return chroma_red_small_n;
	}

	public static WorldGenerator getChromaGreenSaplingGen(
		final World world, final Random rand, final int x, final int y, final int z
	) {
		return chroma_green_small_n;
	}

	public static WorldGenerator getChromaBlueSaplingGen(
		final World world, final Random rand, final int x, final int y, final int z
	) {
		return chroma_blue_small_n;
	}

	public static WorldGenerator getChromaVioletSaplingGen(
		final World world, final Random rand, final int x, final int y, final int z
	) {
		return chroma_violet_small_n;
	}

	public static WorldGenerator getEnchantedAshSaplingGen(
		final World world, final Random rand, final int x, final int y, final int z
	) {
		return enchanted_ash_n;
	}

	public static WorldGenerator getPalmSaplingGen(
		final World world, final Random rand, final int x, final int y, final int z
	) {
		return palm_n;
	}

	public static WorldGenerator getPineSaplingGen(
		final World world, final Random rand, final int x, final int y, final int z
	) {
		return pine_tiny_n;
	}

	public static WorldGenerator getTamarackSaplingGen(
		final World world, final Random rand, final int x, final int y, final int z
	) {
		return tamarack_tiny_n;
	}

	public static WorldGenerator getVioletSaplingGen(
		final World world, final Random rand, final int x, final int y, final int z
	) {
		return violet_tiny_n;
	}

	public static WorldGenerator getWillowBlackSaplingGen(
		final World world, final Random rand, final int x, final int y, final int z
	) {
		return willow_black_n;
	}

	public static WorldGenerator getWillowWhiteSaplingGen(
		final World world, final Random rand, final int x, final int y, final int z
	) {
		return willow_white_n;
	}
}
