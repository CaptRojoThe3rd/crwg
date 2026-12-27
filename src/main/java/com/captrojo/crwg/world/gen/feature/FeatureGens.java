package com.captrojo.crwg.world.gen.feature;

import com.captrojo.crwg.block.ModBlocks;
import com.captrojo.crwg.util.block.BlockMetas;
import com.captrojo.crwg.world.gen.feature.ore.OreGens;
import com.captrojo.crwg.world.gen.feature.tree.TreeGens;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.world.gen.feature.WorldGenLiquids;
import net.minecraft.world.gen.feature.WorldGenVines;

public abstract class FeatureGens {
	public static Feature big_mushroom;

	public static Feature boulder_mossy_cobble;

	public static Feature bush;
	public static Feature bush_dead;
	public static Feature cactus;
	public static Feature cattail;

	public static Feature clover;
	public static Feature clover_large;

	public static FeatureDoublePlant dplant_sunflower;
	public static FeatureDoublePlant dplant_lilac;
	public static FeatureDoublePlant dplant_tall_grass;
	public static FeatureDoublePlant dplant_large_fern;
	public static FeatureDoublePlant dplant_rose_bush;
	public static FeatureDoublePlant dplant_peony;

	public static FeatureDoublePlant dplant_purple_nightshade;

	public static Feature fern;

	public static FeaturePlants flower_dandelion;
	public static FeaturePlants flower_poppy;
	public static FeaturePlants flower_blue_orchid;
	public static FeaturePlants flower_allium;
	public static FeaturePlants flower_houstonia;
	public static FeaturePlants flower_tulip_red;
	public static FeaturePlants flower_tulip_orange;
	public static FeaturePlants flower_tulip_white;
	public static FeaturePlants flower_tulip_pink;
	public static FeaturePlants flower_oxeye_daisy;

	public static FeaturePlants flower_purple_owls_clover;
	public static FeaturePlants flower_longspur_lupine;
	public static FeaturePlants flower_silver_lupine;
	public static FeaturePlants flower_sky_blue_lupine;
	public static FeaturePlants flower_sage;
	public static FeaturePlants flower_woodland_sage;
	public static FeaturePlants flower_aqua_hyacinth;
	public static FeaturePlants flower_cream_hyacinth;
	public static FeaturePlants flower_crimson_hyacinth;
	public static FeaturePlants flower_deep_blue_hyacinth;
	public static FeaturePlants flower_pink_hyacinth;
	public static FeaturePlants flower_salmon_pink_hyacinth;

	public static Feature liquid_water;
	public static Feature liquid_lava;

	public static Feature melon;

	public static Feature mushroom_brown;
	public static Feature mushroom_red;

	public static Feature plant_purple_bush;

	public static Feature pumpkin;

	public static Feature shallow_pond;

	public static Feature short_grass_dry_a;
	public static Feature short_grass_dry_b;
	public static Feature short_grass_dry_c;
	public static Feature short_grass_dry_d;

	public static Feature sugarcane;
	public static Feature tall_grass;

	public static Feature underwater_sand;
	public static Feature underwater_clay;
	public static Feature underwater_gravel;

	public static Feature vines;
	public static Feature waterlily;
	public static Feature waterlily_small;

	public static void init() {
		OreGens.init();
		TreeGens.init();

		big_mushroom = new WorldGenBigMushroomF();

		boulder_mossy_cobble = new FeatureBlockBlob(Blocks.mossy_cobblestone);

		bush = new FeaturePlants(ModBlocks.bush, 4);
		bush_dead = new FeaturePlants(Blocks.deadbush, 4);
		cactus = new FeatureStackablePlant(Blocks.cactus, 2, 2);
		cattail = new FeatureCattail(8);

		clover = new Feature2x2FloorPlants(ModBlocks.clover, 8);
		clover_large = new FeaturePlants(ModBlocks.clover_large, 8);

		dplant_sunflower = new FeatureDoublePlant(0, 16);
		dplant_lilac = new FeatureDoublePlant(1, 16);
		dplant_tall_grass = new FeatureDoublePlant(2, 16);
		dplant_large_fern = new FeatureDoublePlant(3, 16);
		dplant_rose_bush = new FeatureDoublePlant(4, 16);
		dplant_peony = new FeatureDoublePlant(5, 16);

		dplant_purple_nightshade = new FeatureDoublePlant(ModBlocks.dflower_purple_nightshade, 16);

		fern = new FeaturePlants(BlockMetas.fern, 16);

		flower_dandelion = new FeaturePlants(BlockMetas.flower_dandelion, 8);
		flower_poppy = new FeaturePlants(BlockMetas.flower_poppy, 8);
		flower_blue_orchid = new FeaturePlants(BlockMetas.flower_blue_orchid, 8);
		flower_allium = new FeaturePlants(BlockMetas.flower_allium, 8);
		flower_houstonia = new FeaturePlants(BlockMetas.flower_houstonia, 8);
		flower_tulip_red = new FeaturePlants(BlockMetas.flower_tulip_red, 8);
		flower_tulip_orange = new FeaturePlants(BlockMetas.flower_tulip_orange, 8);
		flower_tulip_white = new FeaturePlants(BlockMetas.flower_tulip_white, 8);
		flower_tulip_pink = new FeaturePlants(BlockMetas.flower_tulip_pink, 8);
		flower_oxeye_daisy = new FeaturePlants(BlockMetas.flower_oxeye_daisy, 8);

		flower_purple_owls_clover = new FeaturePlants(ModBlocks.flower_purple_owls_clover, 8);
		flower_longspur_lupine = new FeaturePlants(ModBlocks.flower_longspur_lupine, 8);
		flower_silver_lupine = new FeaturePlants(ModBlocks.flower_silver_lupine, 8);
		flower_sky_blue_lupine = new FeaturePlants(ModBlocks.flower_sky_blue_lupine, 8);
		flower_sage = new FeaturePlants(ModBlocks.flower_sage, 8);
		flower_woodland_sage = new FeaturePlants(ModBlocks.flower_woodland_sage, 8);
		flower_aqua_hyacinth = new FeaturePlants(ModBlocks.flower_hyacinth_aqua, 8);
		flower_cream_hyacinth = new FeaturePlants(ModBlocks.flower_hyacinth_cream, 8);
		flower_crimson_hyacinth = new FeaturePlants(ModBlocks.flower_hyacinth_crimson, 8);
		flower_deep_blue_hyacinth = new FeaturePlants(ModBlocks.flower_hyacinth_deepblue, 8);
		flower_pink_hyacinth = new FeaturePlants(ModBlocks.flower_hyacinth_pink, 8);
		flower_salmon_pink_hyacinth = new FeaturePlants(ModBlocks.flower_hyacinth_salmonpink, 8);

		liquid_water = new FeatureGens.FeatureLiquids(Blocks.flowing_water);
		liquid_lava = new FeatureGens.FeatureLiquids(Blocks.flowing_lava);

		melon = new FeatureWildStemCrop(BlockMetas.melon_stem_fullygrown, BlockMetas.melon, 8);

		mushroom_brown = new FeatureStupidPlants(Blocks.brown_mushroom, 8);
		mushroom_red = new FeatureStupidPlants(Blocks.red_mushroom, 8);

		plant_purple_bush = new FeaturePlants(ModBlocks.purple_bush, 8);

		pumpkin = new FeatureWildStemCrop(BlockMetas.pumpkin_stem_fullygrown, BlockMetas.pumpkin, 8);

		shallow_pond = new FeatureShallowPond(Blocks.water);

		short_grass_dry_a = new FeaturePlants(BlockMetas.dry_short_grass_a, 16);
		short_grass_dry_b = new FeaturePlants(BlockMetas.dry_short_grass_b, 16);
		short_grass_dry_c = new FeaturePlants(BlockMetas.dry_short_grass_c, 16);
		short_grass_dry_d = new FeaturePlants(BlockMetas.dry_short_grass_d, 16);

		sugarcane = new FeatureStackablePlant(Blocks.reeds, 8, 2);
		tall_grass = new FeaturePlants(BlockMetas.tall_grass, 16);

		underwater_sand = new FeatureUnderwaterBlockBlob(Blocks.sand, 7, true);
		underwater_clay = new FeatureUnderwaterBlockBlob(Blocks.clay, 4, false);
		underwater_gravel = new FeatureUnderwaterBlockBlob(Blocks.gravel, 6, true);

		vines = new FeatureGens.FeatureVines();
		waterlily = new FeatureWaterlily(Blocks.waterlily);
		waterlily_small = new FeatureWaterlily(ModBlocks.small_waterlily);
	}

	private static class FeatureLiquids extends WorldGenLiquids implements Feature.WorldGenFeature {
		public FeatureLiquids(final Block block) {
			super(block);
		}
	}

	private static class FeatureVines extends WorldGenVines implements Feature.WorldGenFeature {
	}
}
