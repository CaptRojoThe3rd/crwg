package com.captrojo.crwg.world.gen.feature.tree;

import java.util.Random;

import com.captrojo.crwg.block.ModBlocks;
import com.captrojo.crwg.block.WoodBlocks;
import com.captrojo.crwg.block.data.SaplingArrangement;
import com.captrojo.crwg.util.block.BlockMetas;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.feature.Feature;

import net.minecraft.init.Blocks;
import net.minecraft.world.gen.feature.WorldGenCanopyTree;
import net.minecraft.world.gen.feature.WorldGenForest;
import net.minecraft.world.gen.feature.WorldGenMegaJungle;
import net.minecraft.world.gen.feature.WorldGenSavannaTree;
import net.minecraft.world.gen.feature.WorldGenTrees;

import net.minecraftforge.common.IPlantable;

public abstract class TreeGens {
	public static Feature oak;
	public static Feature oak_big;
	public static Feature oak_swamp;
	public static Feature oak_shrub;

	public static Feature birch;
	public static Feature birch_tall;

	public static Feature spruce_tiny;
	public static Feature spruce;
	public static Feature spruce_big_a;
	public static Feature spruce_big_b;
	public static Feature spruce_shrub;

	public static Feature jungle_small;
	public static Feature jungle_large;
	public static Feature jungle_shrub;

	public static Feature acacia;
	public static Feature acacia_shrub;

	public static Feature dark_oak;

	public static Feature bald_cypress;

	public static Feature cedar_tiny_n;
	public static Feature cedar_tiny;
	public static Feature cedar_small;
	public static Feature cedar_big_a;
	public static Feature cedar_big_b;
	public static Feature cedar_shrub;

	public static Feature chroma_red_small_n;
	public static Feature chroma_red;
	public static Feature chroma_red_big;
	public static Feature chroma_red_shrub;

	public static Feature chroma_green_small_n;
	public static Feature chroma_green;
	public static Feature chroma_green_big;
	public static Feature chroma_green_shrub;

	public static Feature chroma_blue_small_n;
	public static Feature chroma_blue;
	public static Feature chroma_blue_big;
	public static Feature chroma_blue_shrub;

	public static Feature chroma_violet_small_n;
	public static Feature chroma_violet;
	public static Feature chroma_violet_big;
	public static Feature chroma_violet_shrub;

	public static Feature enchanted_ash_n;
	public static Feature enchanted_ash;

	public static Feature palm;

	public static Feature pine_tiny;
	public static Feature pine_small;
	public static Feature pine_med;
	public static Feature pine_big_a;
	public static Feature pine_big_b;
	public static Feature pine_shrub;

	public static Feature tamarack_tiny_n;
	public static Feature tamarack_tiny;

	public static Feature violet_tiny_n;
	public static Feature violet_small;
	public static Feature violet_big;

	public static Feature willow_black_n;
	public static Feature willow_black;

	public static Feature willow_white_n;
	public static Feature willow_white;

	public static void init() {
		oak = new TreeGens.FeatureTrees(false);
		oak_big = new WorldGenBigTreeF(false, 7, 20);
		oak_swamp = new WorldGenSwampTree(false, Blocks.log, Blocks.leaves);
		oak_shrub = new WorldGenTreeShrub(Blocks.log, 0, Blocks.leaves, 0);

		birch = new TreeGens.FeatureBirchTree(false, false);
		birch_tall = new TreeGens.FeatureBirchTree(false, true);

		spruce_tiny = new WorldGenSmallSpruceTree(false, Blocks.log, 1, Blocks.leaves, 1);
		spruce = new FeatureBetterBorealTree(
			BlockMetas.spruce_log, BlockMetas.spruce_leaf, (IPlantable) Blocks.sapling, 9, 17, false
		);
		spruce_big_a = new FeatureBetterBorealTree(
			BlockMetas.spruce_log, BlockMetas.spruce_leaf, (IPlantable) Blocks.sapling, 18, 32, true
		);
		spruce_big_b = new FeatureMegaBorealTree(
			BlockMetas.spruce_log, BlockMetas.spruce_leaf, (IPlantable) Blocks.sapling
		);
		spruce_shrub = new WorldGenTreeShrub(Blocks.log, 1, Blocks.leaves, 1);

		jungle_small = new TreeGens.FeatureTrees(false, 9, 3, 3, true);
		jungle_large = new TreeGens.FeatureMegaJungle(false, 10, 20, 3, 3);
		jungle_shrub = new WorldGenTreeShrub(3, 3);

		acacia = new TreeGens.FeatureSavannaTree(false);
		acacia_shrub = new WorldGenTreeShrub(Blocks.log2, 0, Blocks.leaves2, 0);

		dark_oak = new TreeGens.FeatureCanopyTree(false);

		bald_cypress = new FeatureBaldCypressTree();

		cedar_tiny_n = new WorldGenSmallSpruceTree(true, WoodBlocks.CEDAR.log, ModBlocks.leaf_cedar);
		cedar_tiny = new WorldGenSmallSpruceTree(false, WoodBlocks.CEDAR.log, ModBlocks.leaf_cedar);
		cedar_small = new FeatureBetterBorealTree(
			WoodBlocks.CEDAR.log, ModBlocks.leaf_cedar, ModBlocks.sapling_cedar, 9, 16, false
		);
		cedar_big_a = new FeatureBetterBorealTree(
			WoodBlocks.CEDAR.log, ModBlocks.leaf_cedar, ModBlocks.sapling_cedar, 18, 32, true
		);
		cedar_big_b = new FeatureMegaBorealTree(
			WoodBlocks.CEDAR.log, ModBlocks.leaf_cedar, ModBlocks.sapling_cedar
		);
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

		palm = new FeaturePalmTree();

		pine_tiny = new WorldGenSmallSpruceTree(false, WoodBlocks.PINE.log, ModBlocks.leaf_pine);
		pine_small = new FeatureBetterBorealTree(
			WoodBlocks.PINE.log, ModBlocks.leaf_pine, ModBlocks.sapling_pine, 9, 17, false
		);
		pine_med = new FeatureBetterBorealTree(
			WoodBlocks.PINE.log, ModBlocks.leaf_pine, ModBlocks.sapling_pine, 14, 22, true
		);
		pine_big_a = new FeatureBetterBorealTree(
			WoodBlocks.PINE.log, ModBlocks.leaf_pine, ModBlocks.sapling_pine, 18, 32, true
		);
		pine_big_b = new FeatureMegaBorealTree(
			WoodBlocks.PINE.log, ModBlocks.leaf_pine, ModBlocks.sapling_pine
		);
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

	public static Feature getBaldCypressSaplingGen(
		final GenWorld gw, final Random rand, final BlockPos pos, final SaplingArrangement arrangement
	) {
		return bald_cypress;
	}

	public static Feature getCedarSaplingGen(
		final GenWorld gw, final Random rand, final BlockPos pos, final SaplingArrangement arrangement
	) {
		if (arrangement == SaplingArrangement.TWOBYTWO) {
			return cedar_big_b;
		}
		return cedar_tiny_n;
	}

	public static Feature getChromaRedSaplingGen(
		final GenWorld gw, final Random rand, final BlockPos pos, final SaplingArrangement arrangement
	) {
		return chroma_red_small_n;
	}

	public static Feature getChromaGreenSaplingGen(
		final GenWorld gw, final Random rand, final BlockPos pos, final SaplingArrangement arrangement
	) {
		return chroma_green_small_n;
	}

	public static Feature getChromaBlueSaplingGen(
		final GenWorld gw, final Random rand, final BlockPos pos, final SaplingArrangement arrangement
	) {
		return chroma_blue_small_n;
	}

	public static Feature getChromaVioletSaplingGen(
		final GenWorld gw, final Random rand, final BlockPos pos, final SaplingArrangement arrangement
	) {
		return chroma_violet_small_n;
	}

	public static Feature getEnchantedAshSaplingGen(
		final GenWorld gw, final Random rand, final BlockPos pos, final SaplingArrangement arrangement
	) {
		return enchanted_ash_n;
	}

	public static Feature getPalmSaplingGen(
		final GenWorld gw, final Random rand, final BlockPos pos, final SaplingArrangement arrangement
	) {
		return palm;
	}

	public static Feature getPineSaplingGen(
		final GenWorld gw, final Random rand, final BlockPos pos, final SaplingArrangement arrangement
	) {
		if (arrangement == SaplingArrangement.TWOBYTWO) {
			return pine_big_b;
		}
		return pine_tiny;
	}

	public static Feature getTamarackSaplingGen(
		final GenWorld gw, final Random rand, final BlockPos pos, final SaplingArrangement arrangement
	) {
		return tamarack_tiny_n;
	}

	public static Feature getVioletSaplingGen(
		final GenWorld gw, final Random rand, final BlockPos pos, final SaplingArrangement arrangement
	) {
		return violet_tiny_n;
	}

	public static Feature getWillowBlackSaplingGen(
		final GenWorld gw, final Random rand, final BlockPos pos, final SaplingArrangement arrangement
	) {
		return willow_black_n;
	}

	public static Feature getWillowWhiteSaplingGen(
		final GenWorld gw, final Random rand, final BlockPos pos, final SaplingArrangement arrangement
	) {
		return willow_white_n;
	}

	private static class FeatureTrees extends WorldGenTrees implements Feature.WorldGenFeature {
		public FeatureTrees(boolean notify) {
			super(notify);
		}

		public FeatureTrees(boolean notify, int min_height, int wood_meta, int leaf_meta, boolean vines) {
			super(notify, min_height, wood_meta, leaf_meta, vines);
		}
	}

	private static class FeatureBirchTree extends WorldGenForest implements Feature.WorldGenFeature {
		public FeatureBirchTree(boolean notify, boolean old_growth) {
			super(notify, old_growth);
		}
	}

	private static class FeatureMegaJungle extends WorldGenMegaJungle implements Feature.WorldGenFeature {
		public FeatureMegaJungle(boolean notify, int base_height, int extra_height, int wood_meta, int leaf_meta) {
			super(notify, base_height, extra_height, wood_meta, leaf_meta);
		}
	}

	private static class FeatureSavannaTree extends WorldGenSavannaTree implements Feature.WorldGenFeature {
		public FeatureSavannaTree(boolean notify) {
			super(notify);
		}
	}

	private static class FeatureCanopyTree extends WorldGenCanopyTree implements Feature.WorldGenFeature {
		public FeatureCanopyTree(boolean notify) {
			super(notify);
		}
	}
}
