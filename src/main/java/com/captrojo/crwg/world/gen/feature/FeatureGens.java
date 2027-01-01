package com.captrojo.crwg.world.gen.feature;

import java.util.Random;

import com.captrojo.crwg.block.ModBlocks;
import com.captrojo.crwg.util.block.BlockMetas;
import com.captrojo.crwg.world.gen.feature.ore.OreGens;
import com.captrojo.crwg.world.gen.feature.tree.TreeGens;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.util.WeightedRandom;
import net.minecraft.world.gen.feature.WorldGenLiquids;
import net.minecraft.world.gen.feature.WorldGenVines;

public abstract class FeatureGens {
	/* GRASS + SHRUBS */

	public static Feature bush;
	public static Feature bush_dead;
	public static Feature bush_purple;

	public static Feature cattail;

	public static Feature clover;
	public static Feature clover_large;

	public static Feature damp_short_grass;
	public static Feature damp_grass;

	public static Feature dune_short_grass;
	public static Feature dune_grass;

	public static Feature dry_short_grass;
	public static Feature dry_grass;
	public static Feature dry_tall_grass;

	public static Feature fern;
	public static Feature large_fern;

	public static Feature short_grass;
	public static Feature grass;
	public static Feature tall_grass;

	public static Feature icy_short_grass;
	public static Feature icy_grass;

	public static Feature wheat_grass;

	/* FLOWERS */

	public static FeatureDoublePlant dplant_sunflower;
	public static FeatureDoublePlant dplant_lilac;
	public static FeatureDoublePlant dplant_rose_bush;
	public static FeatureDoublePlant dplant_peony;

	public static FeatureDoublePlant dplant_purple_nightshade;

	public static FeaturePlant flower_dandelion;
	public static FeaturePlant flower_poppy;
	public static FeaturePlant flower_blue_orchid;
	public static FeaturePlant flower_allium;
	public static FeaturePlant flower_houstonia;
	public static FeaturePlant flower_tulip_red;
	public static FeaturePlant flower_tulip_orange;
	public static FeaturePlant flower_tulip_white;
	public static FeaturePlant flower_tulip_pink;
	public static FeaturePlant flower_oxeye_daisy;

	public static FeaturePlant flower_purple_owls_clover;
	public static FeaturePlant flower_longspur_lupine;
	public static FeaturePlant flower_silver_lupine;
	public static FeaturePlant flower_sky_blue_lupine;
	public static FeaturePlant flower_sage;
	public static FeaturePlant flower_woodland_sage;
	public static FeaturePlant flower_aqua_hyacinth;
	public static FeaturePlant flower_cream_hyacinth;
	public static FeaturePlant flower_crimson_hyacinth;
	public static FeaturePlant flower_deep_blue_hyacinth;
	public static FeaturePlant flower_pink_hyacinth;
	public static FeaturePlant flower_salmon_pink_hyacinth;

	/* OTHER PLANTS */

	public static Feature cactus;
	public static Feature sugarcane;

	public static Feature melon;
	public static Feature pumpkin;

	public static Feature mushroom_brown;
	public static Feature mushroom_red;

	public static Feature vines;

	public static Feature waterlily;
	public static Feature waterlily_small;

	/* OTHER STUFF */

	public static Feature big_mushroom;

	public static Feature boulder_mossy_cobble;

	public static Feature liquid_water;
	public static Feature liquid_lava;

	public static Feature shallow_pond;

	public static Feature underwater_sand;
	public static Feature underwater_clay;
	public static Feature underwater_gravel;

	public static void init() {
		OreGens.init();
		TreeGens.init();

		/* GRASS + SHRUBS */

		bush = new FeaturePlant(ModBlocks.bush, 4);
		bush_dead = new FeaturePlant(Blocks.deadbush, 4);
		bush_purple = new FeaturePlant(ModBlocks.purple_bush, 8);

		cattail = new FeatureCattail(8);

		clover = new Feature2x2FloorPlants(ModBlocks.clover, 8);
		clover_large = new FeaturePlant(ModBlocks.clover_large, 8);

		damp_short_grass = new FeaturePlant(ModBlocks.damp_short_grass, 8);
		damp_grass = new FeaturePlant(ModBlocks.damp_grass, 8);

		dune_short_grass = new FeaturePlant(ModBlocks.dune_short_grass, 8);
		dune_grass = new FeaturePlant(ModBlocks.dune_grass, 8);

		dry_short_grass = new FeaturePlant(ModBlocks.dry_short_grass, 8);
		dry_grass = new FeaturePlant(ModBlocks.dry_grass, 8);
		dry_tall_grass = new FeatureDoublePlant(ModBlocks.dry_tall_grass, 8);

		fern = new FeaturePlant(BlockMetas.fern, 8);
		large_fern = new FeatureDoublePlant(3, 8);

		short_grass = new FeaturePlant(ModBlocks.short_grass, 8);
		grass = new FeaturePlant(BlockMetas.tall_grass, 8);
		tall_grass = new FeatureDoublePlant(2, 8);

		icy_short_grass = new FeaturePlant(ModBlocks.icy_short_grass, 8);
		icy_grass = new FeaturePlant(ModBlocks.icy_grass, 8);

		wheat_grass = new FeaturePlant(ModBlocks.wheat_grass, 8);

		/* FLOWERS */

		dplant_sunflower = new FeatureDoublePlant(0, 16);
		dplant_lilac = new FeatureDoublePlant(1, 16);
		dplant_rose_bush = new FeatureDoublePlant(4, 16);
		dplant_peony = new FeatureDoublePlant(5, 16);

		dplant_purple_nightshade = new FeatureDoublePlant(ModBlocks.dflower_purple_nightshade, 16);

		flower_dandelion = new FeaturePlant(BlockMetas.flower_dandelion, 8);
		flower_poppy = new FeaturePlant(BlockMetas.flower_poppy, 8);
		flower_blue_orchid = new FeaturePlant(BlockMetas.flower_blue_orchid, 8);
		flower_allium = new FeaturePlant(BlockMetas.flower_allium, 8);
		flower_houstonia = new FeaturePlant(BlockMetas.flower_houstonia, 8);
		flower_tulip_red = new FeaturePlant(BlockMetas.flower_tulip_red, 8);
		flower_tulip_orange = new FeaturePlant(BlockMetas.flower_tulip_orange, 8);
		flower_tulip_white = new FeaturePlant(BlockMetas.flower_tulip_white, 8);
		flower_tulip_pink = new FeaturePlant(BlockMetas.flower_tulip_pink, 8);
		flower_oxeye_daisy = new FeaturePlant(BlockMetas.flower_oxeye_daisy, 8);

		flower_purple_owls_clover = new FeaturePlant(ModBlocks.flower_purple_owls_clover, 8);
		flower_longspur_lupine = new FeaturePlant(ModBlocks.flower_longspur_lupine, 8);
		flower_silver_lupine = new FeaturePlant(ModBlocks.flower_silver_lupine, 8);
		flower_sky_blue_lupine = new FeaturePlant(ModBlocks.flower_sky_blue_lupine, 8);
		flower_sage = new FeaturePlant(ModBlocks.flower_sage, 8);
		flower_woodland_sage = new FeaturePlant(ModBlocks.flower_woodland_sage, 8);
		flower_aqua_hyacinth = new FeaturePlant(ModBlocks.flower_hyacinth_aqua, 8);
		flower_cream_hyacinth = new FeaturePlant(ModBlocks.flower_hyacinth_cream, 8);
		flower_crimson_hyacinth = new FeaturePlant(ModBlocks.flower_hyacinth_crimson, 8);
		flower_deep_blue_hyacinth = new FeaturePlant(ModBlocks.flower_hyacinth_deepblue, 8);
		flower_pink_hyacinth = new FeaturePlant(ModBlocks.flower_hyacinth_pink, 8);
		flower_salmon_pink_hyacinth = new FeaturePlant(ModBlocks.flower_hyacinth_salmonpink, 8);

		/* OTHER PLANTS */

		cactus = new FeatureStackablePlant(Blocks.cactus, 2, 2);
		sugarcane = new FeatureStackablePlant(Blocks.reeds, 8, 2);

		melon = new FeatureWildStemCrop(BlockMetas.melon_stem_fullygrown, BlockMetas.melon, 8);
		pumpkin = new FeatureWildStemCrop(BlockMetas.pumpkin_stem_fullygrown, BlockMetas.pumpkin, 8);

		mushroom_brown = new FeatureStupidPlants(Blocks.brown_mushroom, 8);
		mushroom_red = new FeatureStupidPlants(Blocks.red_mushroom, 8);

		vines = new FeatureGens.FeatureVines();

		waterlily = new FeatureWaterlily(Blocks.waterlily);
		waterlily_small = new FeatureWaterlily(ModBlocks.small_waterlily);

		/* OTHER STUFF */

		big_mushroom = new WorldGenBigMushroomF();

		boulder_mossy_cobble = new FeatureBlockBlob(Blocks.mossy_cobblestone);

		liquid_water = new FeatureGens.FeatureLiquids(Blocks.flowing_water);
		liquid_lava = new FeatureGens.FeatureLiquids(Blocks.flowing_lava);

		shallow_pond = new FeatureShallowPond(Blocks.water);

		underwater_sand = new FeatureUnderwaterBlockBlob(Blocks.sand, 7, true);
		underwater_clay = new FeatureUnderwaterBlockBlob(Blocks.clay, 4, false);
		underwater_gravel = new FeatureUnderwaterBlockBlob(Blocks.gravel, 6, true);
	}

	public static class WeightedFeature extends WeightedRandom.Item {
		public final Feature feature;

		public WeightedFeature(final int weight, final Feature feature) {
			super(weight);
			this.feature = feature;
		}
	}

	public static class WeightedFeatureList {
		private final FeatureGens.WeightedFeature[] features;
		private final int weight_total;

		public WeightedFeatureList(final FeatureGens.WeightedFeature... features) {
			this.features = features;
			this.weight_total = WeightedRandom.getTotalWeight(features);
		}

		public Feature getRandomFeature(final Random rand) {
			WeightedRandom.Item item = WeightedRandom.getRandomItem(rand, this.features, this.weight_total);
			return ((FeatureGens.WeightedFeature) item).feature;
		}
	}

	private static class FeatureLiquids extends WorldGenLiquids implements Feature.WorldGenFeature {
		public FeatureLiquids(final Block block) {
			super(block);
		}
	}

	private static class FeatureVines extends WorldGenVines implements Feature.WorldGenFeature {
	}
}
