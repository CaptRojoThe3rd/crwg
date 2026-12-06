package com.captrojo.crwg.world.gen.feature;

import com.captrojo.crwg.block.ModBlocks;
import com.captrojo.crwg.world.gen.feature.ore.OreGens;
import com.captrojo.crwg.world.gen.feature.tree.TreeGens;

import net.minecraft.init.Blocks;
import net.minecraft.world.gen.feature.WorldGenLiquids;
import net.minecraft.world.gen.feature.WorldGenReed;
import net.minecraft.world.gen.feature.WorldGenVines;
import net.minecraft.world.gen.feature.WorldGenerator;

public abstract class FeatureGens {
	public static WorldGenerator big_mushroom;

	public static WorldGenerator boulder_mossy_cobble;

	public static WorldGenerator bush;
	public static WorldGenerator bush_dead;
	public static WorldGenerator cactus;
	public static WorldGenerator cattail;

	public static WorldGenerator clover;
	public static WorldGenerator clover_large;

	public static FeatureDoublePlant dplant_sunflower;
	public static FeatureDoublePlant dplant_lilac;
	public static FeatureDoublePlant dplant_tall_grass;
	public static FeatureDoublePlant dplant_large_fern;
	public static FeatureDoublePlant dplant_rose_bush;
	public static FeatureDoublePlant dplant_peony;

	public static FeatureDoublePlant dplant_purple_nightshade;

	public static FeatureFlowers flower_dandelion;
	public static FeatureFlowers flower_poppy;
	public static FeatureFlowers flower_blue_orchid;
	public static FeatureFlowers flower_allium;
	public static FeatureFlowers flower_houstonia;
	public static FeatureFlowers flower_tulip_red;
	public static FeatureFlowers flower_tulip_orange;
	public static FeatureFlowers flower_tulip_white;
	public static FeatureFlowers flower_tulip_pink;
	public static FeatureFlowers flower_oxeye_daisy;

	public static FeatureFlowers flower_purple_owls_clover;
	public static FeatureFlowers flower_longspur_lupine;
	public static FeatureFlowers flower_silver_lupine;
	public static FeatureFlowers flower_sky_blue_lupine;
	public static FeatureFlowers flower_sage;
	public static FeatureFlowers flower_woodland_sage;
	public static FeatureFlowers flower_aqua_hyacinth;
	public static FeatureFlowers flower_cream_hyacinth;
	public static FeatureFlowers flower_crimson_hyacinth;
	public static FeatureFlowers flower_deep_blue_hyacinth;
	public static FeatureFlowers flower_pink_hyacinth;
	public static FeatureFlowers flower_salmon_pink_hyacinth;

	public static WorldGenerator liquid_water;
	public static WorldGenerator liquid_lava;

	public static WorldGenerator melon;

	public static WorldGenerator mushroom_brown;
	public static WorldGenerator mushroom_red;

	public static WorldGenerator plant_purple_bush;

	public static WorldGenerator pumpkin;

	public static WorldGenerator shallow_pond;

	public static WorldGenerator short_grass_dry_a;
	public static WorldGenerator short_grass_dry_b;
	public static WorldGenerator short_grass_dry_c;
	public static WorldGenerator short_grass_dry_d;

	public static WorldGenerator sugarcane;
	public static WorldGenerator tall_grass;

	public static WorldGenerator underwater_sand;
	public static WorldGenerator underwater_clay;
	public static WorldGenerator underwater_gravel;

	public static WorldGenerator vines;
	public static WorldGenerator waterlily;
	public static WorldGenerator waterlily_small;

	public static void init() {
		OreGens.init();
		TreeGens.init();

		big_mushroom = new WorldGenBigMushroomF();

		boulder_mossy_cobble = new FeatureBlockBlob(Blocks.mossy_cobblestone);

		bush = new FeatureBush(ModBlocks.bush);
		bush_dead = new FeatureBush(Blocks.deadbush);
		cactus = new FeatureCactus();
		cattail = new FeatureCattail(ModBlocks.dplant_cattail, 0);

		clover = new FeatureTallGrass(ModBlocks.clover, 15, 1);
		clover_large = new FeatureTallGrass(ModBlocks.clover_large, 0);

		dplant_sunflower = new FeatureDoublePlant(0);
		dplant_lilac = new FeatureDoublePlant(1);
		dplant_tall_grass = new FeatureDoublePlant(2);
		dplant_large_fern = new FeatureDoublePlant(3);
		dplant_rose_bush = new FeatureDoublePlant(4);
		dplant_peony = new FeatureDoublePlant(5);

		dplant_purple_nightshade = new FeatureDoublePlant(ModBlocks.dflower_purple_nightshade, 0);

		flower_dandelion = new FeatureFlowers(Blocks.yellow_flower, 0);
		flower_poppy = new FeatureFlowers(Blocks.red_flower, 0);
		flower_blue_orchid = new FeatureFlowers(Blocks.red_flower, 1);
		flower_allium = new FeatureFlowers(Blocks.red_flower, 2);
		flower_houstonia = new FeatureFlowers(Blocks.red_flower, 3);
		flower_tulip_red = new FeatureFlowers(Blocks.red_flower, 4);
		flower_tulip_orange = new FeatureFlowers(Blocks.red_flower, 5);
		flower_tulip_white = new FeatureFlowers(Blocks.red_flower, 6);
		flower_tulip_pink = new FeatureFlowers(Blocks.red_flower, 7);
		flower_oxeye_daisy = new FeatureFlowers(Blocks.red_flower, 8);

		flower_purple_owls_clover = new FeatureFlowers(ModBlocks.flower_purple_owls_clover, 0);
		flower_longspur_lupine = new FeatureFlowers(ModBlocks.flower_longspur_lupine, 0);
		flower_silver_lupine = new FeatureFlowers(ModBlocks.flower_silver_lupine, 0);
		flower_sky_blue_lupine = new FeatureFlowers(ModBlocks.flower_sky_blue_lupine, 0);
		flower_sage = new FeatureFlowers(ModBlocks.flower_sage, 0);
		flower_woodland_sage = new FeatureFlowers(ModBlocks.flower_woodland_sage, 0);
		flower_aqua_hyacinth = new FeatureFlowers(ModBlocks.flower_hyacinth_aqua, 0);
		flower_cream_hyacinth = new FeatureFlowers(ModBlocks.flower_hyacinth_cream, 0);
		flower_crimson_hyacinth = new FeatureFlowers(ModBlocks.flower_hyacinth_crimson, 0);
		flower_deep_blue_hyacinth = new FeatureFlowers(ModBlocks.flower_hyacinth_deepblue, 0);
		flower_pink_hyacinth = new FeatureFlowers(ModBlocks.flower_hyacinth_pink, 0);
		flower_salmon_pink_hyacinth = new FeatureFlowers(ModBlocks.flower_hyacinth_salmonpink, 0);

		liquid_water = new WorldGenLiquids(Blocks.flowing_water);
		liquid_lava = new WorldGenLiquids(Blocks.flowing_lava);

		melon = new FeatureMelon(Blocks.melon_block);

		mushroom_brown = new FeatureMushrooms(Blocks.brown_mushroom, 0);
		mushroom_red = new FeatureMushrooms(Blocks.red_mushroom, 0);

		plant_purple_bush = new FeatureFlowers(ModBlocks.purple_bush, 0);

		pumpkin = new FeatureMelon(Blocks.pumpkin);

		shallow_pond = new FeatureShallowPond();

		short_grass_dry_a = new FeatureTallGrass(ModBlocks.dry_short_grass, 0);
		short_grass_dry_b = new FeatureTallGrass(ModBlocks.dry_short_grass, 1);
		short_grass_dry_c = new FeatureTallGrass(ModBlocks.dry_short_grass, 2);
		short_grass_dry_d = new FeatureTallGrass(ModBlocks.dry_short_grass, 3);

		sugarcane = new WorldGenReed();
		tall_grass = new FeatureTallGrass(Blocks.tallgrass, 1);

		underwater_sand = new WorldGenUnderwaterBlockBlob(Blocks.sand, 7, false);
		underwater_clay = new WorldGenUnderwaterBlockBlob(Blocks.clay, 4, true);
		underwater_gravel = new WorldGenUnderwaterBlockBlob(Blocks.gravel, 6, false);

		vines = new WorldGenVines();
		waterlily = new FeatureWaterlily();
		waterlily_small = new FeatureWaterlily(ModBlocks.small_waterlily);
	}
}
