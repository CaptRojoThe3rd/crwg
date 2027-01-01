package com.captrojo.crwg.block;

import com.captrojo.crwg.block.data.Colorizer;
import com.captrojo.crwg.block.data.SaplingArrangement;
import com.captrojo.crwg.item.Item2x2FloorPlant;
import com.captrojo.crwg.item.ItemBlockCRWG;
import com.captrojo.crwg.item.ItemDoublePlantCRWG;
import com.captrojo.crwg.item.ItemLeavesCRWG;
import com.captrojo.crwg.main.CRWG;
import com.captrojo.crwg.main.GameRegistry2;
import com.captrojo.crwg.world.gen.feature.tree.TreeGens;

import net.minecraft.block.Block;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.material.Material;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemSlab;

import net.minecraftforge.common.EnumPlantType;

import cpw.mods.fml.common.registry.GameRegistry;

public abstract class ModBlocks {
	public static Block sapling_bald_cypress;
	public static Block sapling_cedar;
	public static Block sapling_chroma_red;
	public static Block sapling_chroma_green;
	public static Block sapling_chroma_blue;
	public static Block sapling_chroma_violet;
	public static Block sapling_enchanted_ash;
	public static Block sapling_palm;
	public static Block sapling_pine;
	public static Block sapling_tamarack;
	public static Block sapling_violet;
	public static Block sapling_willow_black;
	public static Block sapling_willow_white;

	public static Block leaf_bald_cypress;
	public static Block leaf_cedar;
	public static Block leaf_chroma_red;
	public static Block leaf_chroma_green;
	public static Block leaf_chroma_blue;
	public static Block leaf_chroma_violet;
	public static Block leaf_enchanted_ash;
	public static Block leaf_palm;
	public static Block leaf_pine;
	public static Block leaf_tamarack;
	public static Block leaf_violet;
	public static Block leaf_willow_black;
	public static Block leaf_willow_white;

	public static Block short_grass;

	public static Block dry_short_grass;
	public static Block dry_grass;
	public static Block dry_tall_grass;

	public static Block damp_short_grass;
	public static Block damp_grass;

	public static Block dune_short_grass;
	public static Block dune_grass;

	public static Block wheat_grass;

	public static Block icy_short_grass;
	public static Block icy_grass;

	public static Block bush;
	public static Block purple_bush;

	public static Block flower_purple_owls_clover;
	public static Block flower_clustered_tarweed;

	public static Block flower_longspur_lupine;
	public static Block flower_silver_lupine;
	public static Block flower_sky_blue_lupine;

	public static Block flower_sage;
	public static Block flower_woodland_sage;

	public static Block flower_hyacinth_aqua;
	public static Block flower_hyacinth_cream;
	public static Block flower_hyacinth_crimson;
	public static Block flower_hyacinth_deepblue;
	public static Block flower_hyacinth_pink;
	public static Block flower_hyacinth_salmonpink;

	public static Block dflower_purple_nightshade;

	public static Block dplant_cattail;

	public static Block clover;
	public static Block clover_large;

	public static Block leaf_pile;

	public static Block small_waterlily;

	public static Block orange_sand;
	public static Block orange_sandstone;
	public static Block orange_cut_sandstone;
	public static Block orange_chiseled_sandstone;
	public static Block orange_smooth_sandstone;

	public static Block orange_sandstone_slab;
	public static Block orange_cut_sandstone_slab;
	public static Block orange_smooth_sandstone_slab;
	public static Block orange_sandstone_double_slab;
	public static Block orange_cut_sandstone_double_slab;
	public static Block orange_smooth_sandstone_double_slab;

	public static Block orange_sandstone_stairs;
	public static Block orange_smooth_sandstone_stairs;

	public static BlockSoilCauldron soil_cauldron;
	public static BlockSnowedPlant snowed_plant;

	public static void initBlocks() {
		SoilBlocks.values();
		WoodBlocks.values();

		sapling_bald_cypress = (new BlockSaplingCRWG("bald_cypress_sapling", TreeGens::getBaldCypressSaplingGen))
			.addSaplingArrangement(SaplingArrangement.SINGLE)
			.setBlockTextureName(CRWG.ident("saplings/bald_cypress"));
		sapling_cedar = (new BlockSaplingCRWG("cedar_sapling", TreeGens::getCedarSaplingGen))
			.addSaplingArrangement(SaplingArrangement.SINGLE)
			.addSaplingArrangement(SaplingArrangement.TWOBYTWO)
			.setBlockTextureName(CRWG.ident("saplings/cedar"));
		sapling_chroma_red = (new BlockSaplingCRWG("red_chromaticus_sapling", TreeGens::getChromaRedSaplingGen))
			.addSaplingArrangement(SaplingArrangement.SINGLE)
			.setBlockTextureName(CRWG.ident("saplings/red_chromaticus"));
		sapling_chroma_green = (new BlockSaplingCRWG("green_chromaticus_sapling", TreeGens::getChromaGreenSaplingGen))
			.addSaplingArrangement(SaplingArrangement.SINGLE)
			.setBlockTextureName(CRWG.ident("saplings/green_chromaticus"));
		sapling_chroma_blue = (new BlockSaplingCRWG("blue_chromaticus_sapling", TreeGens::getChromaBlueSaplingGen))
			.addSaplingArrangement(SaplingArrangement.SINGLE)
			.setBlockTextureName(CRWG.ident("saplings/blue_chromaticus"));
		sapling_chroma_violet = (new BlockSaplingCRWG("violet_chromaticus_sapling", TreeGens::getChromaVioletSaplingGen))
			.addSaplingArrangement(SaplingArrangement.SINGLE)
			.setBlockTextureName(CRWG.ident("saplings/violet_chromaticus"));
		sapling_enchanted_ash = (new BlockSaplingCRWG("enchanted_ash_sapling", TreeGens::getEnchantedAshSaplingGen))
			.addSaplingArrangement(SaplingArrangement.TWOBYTWO)
			.setBlockTextureName(CRWG.ident("saplings/enchanted_ash"));
		sapling_palm = (new BlockSaplingCRWG("palm_sapling", TreeGens::getPalmSaplingGen))
			.addSaplingArrangement(SaplingArrangement.SINGLE)
			.setBlockTextureName(CRWG.ident("saplings/palm"));
		sapling_pine = (new BlockSaplingCRWG("pine_sapling", TreeGens::getPineSaplingGen))
			.addSaplingArrangement(SaplingArrangement.SINGLE)
			.addSaplingArrangement(SaplingArrangement.TWOBYTWO)
			.setBlockTextureName(CRWG.ident("saplings/pine"));
		sapling_tamarack = (new BlockSaplingCRWG("tamarack_sapling", TreeGens::getTamarackSaplingGen))
			.addSaplingArrangement(SaplingArrangement.SINGLE)
			.setBlockTextureName(CRWG.ident("saplings/tamarack"));
		sapling_violet = (new BlockSaplingCRWG("violet_sapling", TreeGens::getVioletSaplingGen))
			.addSaplingArrangement(SaplingArrangement.SINGLE)
			.setBlockTextureName(CRWG.ident("saplings/violet"));
		sapling_willow_black = (new BlockSaplingCRWG("black_willow_sapling", TreeGens::getWillowBlackSaplingGen))
			.addSaplingArrangement(SaplingArrangement.SINGLE)
			.setBlockTextureName(CRWG.ident("saplings/black_willow"));
		sapling_willow_white = (new BlockSaplingCRWG("white_willow_sapling", TreeGens::getWillowWhiteSaplingGen))
			.addSaplingArrangement(SaplingArrangement.SINGLE)
			.setBlockTextureName(CRWG.ident("saplings/white_willow"));

		leaf_bald_cypress = (new BlockLeavesCRWG("bald_cypress_leaves", sapling_bald_cypress))
			.setColorizer(Colorizer.biomeFoliageAvg(0x5bd626, 0.5F))
			.setBlockTextureName(CRWG.ident("leaves/bald_cypress"));
		leaf_cedar = (new BlockLeavesCRWG("cedar_leaves", sapling_cedar))
			.setColorizer(Colorizer.biomeFoliageAvg(0x4c964c, 0.66F))
			.setBlockTextureName(CRWG.ident("leaves/cedar"));
		leaf_chroma_red = (new BlockLeavesCRWG("red_chromaticus_leaves", sapling_chroma_red))
			.setColorizer(Colorizer.biomeFoliageAvg(0xc17ca4, 0.66F))
			.setBlockTextureName(CRWG.ident("leaves/red_chromaticus"));
		leaf_chroma_green = (new BlockLeavesCRWG("green_chromaticus_leaves", sapling_chroma_green))
			.setColorizer(Colorizer.biomeFoliageAvg(0x7cc194, 0.66F))
			.setBlockTextureName(CRWG.ident("leaves/green_chromaticus"));
		leaf_chroma_blue = (new BlockLeavesCRWG("blue_chromaticus_leaves", sapling_chroma_blue))
			.setColorizer(Colorizer.biomeFoliageAvg(0x7cbec1, 0.66F))
			.setBlockTextureName(CRWG.ident("leaves/blue_chromaticus"));
		leaf_chroma_violet = (new BlockLeavesCRWG("violet_chromaticus_leaves", sapling_chroma_violet))
			.setColorizer(Colorizer.biomeFoliageAvg(0x887cc1, 0.66F))
			.setBlockTextureName(CRWG.ident("leaves/violet_chromaticus"));
		leaf_enchanted_ash = (new BlockLeavesCRWG("enchanted_ash_leaves", sapling_enchanted_ash))
			.setColorizer(Colorizer.NONE)
			.setBlockTextureName(CRWG.ident("leaves/enchanted_ash"));
		leaf_palm = (new BlockLeavesCRWG("palm_leaves", sapling_palm))
			.setColorizer(Colorizer.BIOME_FOLIAGE)
			.setBlockTextureName(CRWG.ident("leaves/palm"));
		leaf_pine = (new BlockLeavesCRWG("pine_leaves", sapling_pine))
			.setColorizer(Colorizer.fixed(0x609970))
			.setBlockTextureName(CRWG.ident("leaves/pine"));
		leaf_tamarack = (new BlockLeavesCRWG("tamarack_leaves", sapling_tamarack))
			.setColorizer(Colorizer.biomeFoliageAvg(0x5db73c, 0.5F))
			.setBlockTextureName(CRWG.ident("leaves/tamarack"));
		leaf_violet = (new BlockLeavesCRWG("violet_leaves", sapling_violet))
			.setColorizer(Colorizer.BIOME_FOLIAGE)
			.setBlockTextureName(CRWG.ident("leaves/violet"));
		leaf_willow_black = (new BlockLeavesCRWG("black_willow_leaves", sapling_willow_black))
			.setColorizer(Colorizer.BIOME_FOLIAGE)
			.setBlockTextureName(CRWG.ident("leaves/black_willow"));
		leaf_willow_white = (new BlockLeavesCRWG("white_willow_leaves", sapling_willow_white))
			.setColorizer(Colorizer.BIOME_FOLIAGE)
			.setBlockTextureName(CRWG.ident("leaves/white_willow"));

		/* PLANTS */

		short_grass = (new BlockPlant("short_grass"))
			.setColorizer(Colorizer.BIOME_GRASS)
			.setVariantCount(1)
			.setShearsRequired()
			.setSize(0.8F, 0.3F)
			.setBlockTextureName(CRWG.ident("plants/short_grass"))
			.setStepSound(Block.soundTypeGrass);

		dry_short_grass = (new BlockDesertGrass("dry_short_grass"))
			.setVariantCount(3)
			.setShearsRequired()
			.setSize(0.8F, 0.3F)
			.setBlockTextureName(CRWG.ident("plants/dry_short_grass"))
			.setStepSound(Block.soundTypeGrass);
		dry_grass = (new BlockDesertGrass("dry_grass"))
			.setVariantCount(4)
			.setShearsRequired()
			.setSize(0.8F, 0.6F)
			.setRenderOffsetType(2)
			.setBlockTextureName(CRWG.ident("plants/dry_grass"))
			.setStepSound(Block.soundTypeGrass);
		dry_tall_grass = (new BlockDesertTallGrass("dry_tall_grass"))
			.setVariantCount(2, true)
			.setShearsRequired()
			.setBlockTextureName(CRWG.ident("plants/dry_tall_grass"))
			.setStepSound(Block.soundTypeGrass);

		damp_short_grass = (new BlockSeedGrass("damp_short_grass"))
			.setColorizer(Colorizer.BIOME_GRASS)
			.setVariantCount(2)
			.setShearsRequired()
			.setSize(0.8F, 0.3F)
			.setBlockTextureName(CRWG.ident("plants/damp_short_grass"))
			.setStepSound(Block.soundTypeGrass);
		damp_grass = (new BlockSeedGrass("damp_grass"))
			.setColorizer(Colorizer.BIOME_GRASS)
			.setVariantCount(2)
			.setShearsRequired()
			.setSize(0.8F, 0.6F)
			.setRenderOffsetType(2)
			.setBlockTextureName(CRWG.ident("plants/damp_grass"))
			.setStepSound(Block.soundTypeGrass);

		dune_short_grass = (new BlockDuneGrass("dune_short_grass"))
			.setColorizer(Colorizer.biomeGrassAvg(0xc9cc78, 0.2F))
			.setVariantCount(2)
			.setShearsRequired()
			.setSize(0.8F, 0.3F)
			.setBlockTextureName(CRWG.ident("plants/dune_short_grass"))
			.setStepSound(Block.soundTypeGrass);
		dune_grass = (new BlockDuneGrass("dune_grass"))
			.setColorizer(Colorizer.biomeGrassAvg(0xc9cc78, 0.2F))
			.setVariantCount(2)
			.setShearsRequired()
			.setSize(0.8F, 0.6F)
			.setBlockTextureName(CRWG.ident("plants/dune_grass"))
			.setStepSound(Block.soundTypeGrass);

		wheat_grass = (new BlockSeedGrass("wheat_grass"))
			.setColorizer(Colorizer.biomeGrassAvg(0xc3ce7d, 0.8F))
			.setVariantCount(2)
			.setShearsRequired()
			.setSize(0.8F, 0.6F)
			.setRenderOffsetType(2)
			.setBlockTextureName(CRWG.ident("plants/wheat_grass"))
			.setStepSound(Block.soundTypeGrass);

		icy_short_grass = (new BlockPlant("icy_short_grass"))
			.setVariantCount(2)
			.setShearsRequired()
			.setSize(0.8F, 0.3F)
			.setBlockTextureName(CRWG.ident("plants/icy_short_grass"))
			.setStepSound(Block.soundTypeGrass);
		icy_grass = (new BlockPlant("icy_grass"))
			.setVariantCount(3)
			.setShearsRequired()
			.setSize(0.8F, 0.6F)
			.setRenderOffsetType(2)
			.setBlockTextureName(CRWG.ident("plants/icy_grass"))
			.setStepSound(Block.soundTypeGrass);

		bush = (new BlockPlant("bush", Material.plants, EnumPlantType.Plains))
			.setSize(0.8F, 0.8F)
			.setColorizer(Colorizer.BIOME_GRASS)
			.setEntitySlowdown(0.66, false)
			.setThornsDamage(20, 1.0F)
			.setBlockTextureName(CRWG.ident("plants/bush"));
		purple_bush = (new BlockPlant("purple_bush", Material.plants, EnumPlantType.Plains))
			.setSize(0.8F, 0.8F)
			.setEntitySlowdown(0.66, false)
			.setBlockTextureName(CRWG.ident("plants/purple_bush"));

		flower_purple_owls_clover = (new BlockPlant("purple_owls_clover"))
			.setBlockTextureName(CRWG.ident("plants/flower_purple_owls_clover"));
		flower_clustered_tarweed = (new BlockPlant("clustered_tarweed"))
			.setBlockTextureName(CRWG.ident("plants/flower_clustered_tarweed"));

		flower_longspur_lupine = (new BlockPlant("longspur_lupine"))
			.setBlockTextureName(CRWG.ident("plants/flower_longspur_lupine"));
		flower_silver_lupine = (new BlockPlant("silver_lupine"))
			.setBlockTextureName(CRWG.ident("plants/flower_silver_lupine"));
		flower_sky_blue_lupine = (new BlockPlant("sky_blue_lupine"))
			.setBlockTextureName(CRWG.ident("plants/flower_sky_blue_lupine"));

		flower_sage = (new BlockPlant("sage"))
			.setBlockTextureName(CRWG.ident("plants/flower_sage"));
		flower_woodland_sage = (new BlockPlant("woodland_sage"))
			.setBlockTextureName(CRWG.ident("plants/flower_woodland_sage"));

		flower_hyacinth_aqua = (new BlockPlant("aqua_hyacinth"))
			.setSize(0.6F, 1.0F)
			.setBlockTextureName(CRWG.ident("plants/flower_hyacinth_aqua"));
		flower_hyacinth_cream = (new BlockPlant("cream_hyacinth"))
			.setSize(0.6F, 1.0F)
			.setBlockTextureName(CRWG.ident("plants/flower_hyacinth_cream"));
		flower_hyacinth_crimson = (new BlockPlant("crimson_hyacinth"))
			.setSize(0.6F, 1.0F)
			.setBlockTextureName(CRWG.ident("plants/flower_hyacinth_crimson"));
		flower_hyacinth_deepblue = (new BlockPlant("deep_blue_hyacinth"))
			.setSize(0.6F, 1.0F)
			.setBlockTextureName(CRWG.ident("plants/flower_hyacinth_deepblue"));
		flower_hyacinth_pink = (new BlockPlant("pink_hyacinth"))
			.setSize(0.6F, 1.0F)
			.setBlockTextureName(CRWG.ident("plants/flower_hyacinth_pink"));
		flower_hyacinth_salmonpink = (new BlockPlant("salmon_pink_hyacinth"))
			.setSize(0.6F, 1.0F)
			.setBlockTextureName(CRWG.ident("plants/flower_hyacinth_salmonpink"));

		dflower_purple_nightshade = (new BlockDoublePlantCRWG("purple_nightshade"))
			.setBlockTextureName(CRWG.ident("plants/double_flower_purple_nightshade"));

		dplant_cattail = (new BlockDoublePlantCRWG("cattail"))
			.setColorizer(Colorizer.BIOME_GRASS, true)
			.setItemTextureName(CRWG.ident("plants/cattail"))
			.setBlockTextureName(CRWG.ident("plants/cattail"));

		clover = (new Block2x2FloorPlant("clover"))
			.setColorizer(Colorizer.BIOME_GRASS)
			.setBlockTextureName(CRWG.ident("plants/clover"));
		clover_large = (new BlockFloorPlant("large_clover"))
			.setColorizer(Colorizer.BIOME_GRASS)
			.setBlockTextureName(CRWG.ident("plants/large_clover"));

		leaf_pile = (new Block2x2FloorPlant("leaf_pile"))
			.setColorizer(Colorizer.BIOME_FOLIAGE)
			.setBlockTextureName(CRWG.ident("plants/leaf_pile"));

		small_waterlily = (new Block2x2FloorPlant("small_waterlily", Material.plants, EnumPlantType.Water))
			.setColorizer(Colorizer.fixed(0x208030))
			.setBlockTextureName(CRWG.ident("plants/small_waterlily"));

		/* STONE BLOCKS */

		orange_sand = (new BlockOrangeSand("orange_sand"))
			.setBlockTextureName(CRWG.ident("orange_sand"))
			.setStepSound(Block.soundTypeSand);
		orange_sand.setHarvestLevel("shovel", 0);
		orange_sandstone = (new BlockWTopBottom("orange_sandstone", Material.rock))
			.setHarvestTool("pickaxe", 0)
			.setHardness(0.8F)
			.setTopIconName(CRWG.ident("orange_sandstone_smooth"))
			.setBottomIconName(CRWG.ident("orange_sandstone_bottom"))
			.setBlockTextureName(CRWG.ident("orange_sandstone_side"))
			.setStepSound(Block.soundTypeStone);
		orange_cut_sandstone = (new BlockWTopBottom("cut_orange_sandstone", Material.rock))
			.setHarvestTool("pickaxe", 0)
			.setHardness(0.8F)
			.setTopIconName(CRWG.ident("orange_sandstone_smooth"))
			.setBottomIconName(CRWG.ident("orange_sandstone_smooth"))
			.setBlockTextureName(CRWG.ident("orange_sandstone_cut"))
			.setStepSound(Block.soundTypeStone);
		orange_chiseled_sandstone = (new BlockWTopBottom("chiseled_orange_sandstone", Material.rock))
			.setHarvestTool("pickaxe", 0)
			.setHardness(0.8F)
			.setTopIconName(CRWG.ident("orange_sandstone_smooth"))
			.setBottomIconName(CRWG.ident("orange_sandstone_smooth"))
			.setBlockTextureName(CRWG.ident("orange_sandstone_chiseled"))
			.setStepSound(Block.soundTypeStone);
		orange_smooth_sandstone = (new BlockCRWG("smooth_orange_sandstone", Material.rock))
			.setHarvestTool("pickaxe", 0)
			.setHardness(0.8F)
			.setBlockTextureName(CRWG.ident("orange_sandstone_smooth"))
			.setStepSound(Block.soundTypeStone);

		orange_sandstone_slab = new BlockSlabCRWG("orange_sandstone_slab", (BlockCRWG) orange_sandstone);
		orange_cut_sandstone_slab = new BlockSlabCRWG("cut_orange_sandstone_slab", (BlockCRWG) orange_cut_sandstone);
		orange_smooth_sandstone_slab = new BlockSlabCRWG("smooth_orange_sandstone_slab", (BlockCRWG) orange_smooth_sandstone);
		orange_sandstone_double_slab = new BlockSlabCRWG("orange_sandstone_double_slab", (BlockSlabCRWG) orange_sandstone_slab);
		orange_cut_sandstone_double_slab = new BlockSlabCRWG("cut_orange_sandstone_double_slab", (BlockSlabCRWG) orange_cut_sandstone_slab);
		orange_smooth_sandstone_double_slab = new BlockSlabCRWG("smooth_orange_sandstone_double_slab", (BlockSlabCRWG) orange_smooth_sandstone_slab);

		orange_sandstone_stairs = new BlockStairsCRWG("orange_sandstone_stairs", (BlockCRWG) orange_sandstone, 0);
		orange_smooth_sandstone_stairs = new BlockStairsCRWG("smooth_orange_sandstone_stairs", (BlockCRWG) orange_smooth_sandstone, 0);

		soil_cauldron = new BlockSoilCauldron();
		snowed_plant = new BlockSnowedPlant();
	}

	public static void registerBlocks() {
		for (SoilBlocks type : SoilBlocks.values()) {
			type.registerBlocks();
		}
		for (WoodBlocks type : WoodBlocks.values()) {
			type.registerBlocks();
		}

		registerBlock(sapling_bald_cypress);
		registerBlock(sapling_cedar);
		registerBlock(sapling_chroma_red);
		registerBlock(sapling_chroma_green);
		registerBlock(sapling_chroma_blue);
		registerBlock(sapling_chroma_violet);
		registerBlock(sapling_enchanted_ash);
		registerBlock(sapling_palm);
		registerBlock(sapling_pine);
		registerBlock(sapling_tamarack);
		registerBlock(sapling_violet);
		registerBlock(sapling_willow_black);
		registerBlock(sapling_willow_white);

		registerBlock(leaf_bald_cypress, new ItemLeavesCRWG(leaf_bald_cypress));
		registerBlock(leaf_cedar, new ItemLeavesCRWG(leaf_cedar));
		registerBlock(leaf_chroma_red, new ItemLeavesCRWG(leaf_chroma_red));
		registerBlock(leaf_chroma_green, new ItemLeavesCRWG(leaf_chroma_green));
		registerBlock(leaf_chroma_blue, new ItemLeavesCRWG(leaf_chroma_blue));
		registerBlock(leaf_chroma_violet, new ItemLeavesCRWG(leaf_chroma_violet));
		registerBlock(leaf_enchanted_ash, new ItemLeavesCRWG(leaf_enchanted_ash));
		registerBlock(leaf_palm, new ItemLeavesCRWG(leaf_palm));
		registerBlock(leaf_pine, new ItemLeavesCRWG(leaf_pine));
		registerBlock(leaf_tamarack, new ItemLeavesCRWG(leaf_tamarack));
		registerBlock(leaf_violet, new ItemLeavesCRWG(leaf_violet));
		registerBlock(leaf_willow_black, new ItemLeavesCRWG(leaf_willow_black));
		registerBlock(leaf_willow_white, new ItemLeavesCRWG(leaf_willow_white));

		registerBlock(dry_short_grass);
		registerBlock(dry_grass);
		registerBlock(dry_tall_grass, ItemDoublePlantCRWG.class);

		registerBlock(damp_short_grass);
		registerBlock(damp_grass);

		registerBlock(dune_short_grass);
		registerBlock(dune_grass);

		registerBlock(wheat_grass);

		registerBlock(icy_short_grass);
		registerBlock(icy_grass);

		registerBlock(bush);
		registerBlock(purple_bush);

		registerBlock(flower_purple_owls_clover);
		registerBlock(flower_clustered_tarweed);

		registerBlock(flower_longspur_lupine);
		registerBlock(flower_silver_lupine);
		registerBlock(flower_sky_blue_lupine);

		registerBlock(flower_sage);
		registerBlock(flower_woodland_sage);

		registerBlock(flower_hyacinth_aqua);
		registerBlock(flower_hyacinth_cream);
		registerBlock(flower_hyacinth_crimson);
		registerBlock(flower_hyacinth_deepblue);
		registerBlock(flower_hyacinth_pink);
		registerBlock(flower_hyacinth_salmonpink);

		registerBlock(dflower_purple_nightshade, ItemDoublePlantCRWG.class);

		registerBlock(dplant_cattail, ItemDoublePlantCRWG.class);

		registerBlock(clover, new Item2x2FloorPlant(clover, false));
		registerBlock(clover_large);

		registerBlock(leaf_pile, new Item2x2FloorPlant(leaf_pile, false));

		registerBlock(small_waterlily, new Item2x2FloorPlant(small_waterlily, true));

		registerBlock(orange_sand);
		registerBlock(orange_sandstone);
		registerBlock(orange_cut_sandstone);
		registerBlock(orange_chiseled_sandstone);
		registerBlock(orange_smooth_sandstone);

		registerSlabs(orange_sandstone_slab, orange_sandstone_double_slab);
		registerSlabs(orange_cut_sandstone_slab, orange_cut_sandstone_double_slab);
		registerSlabs(orange_smooth_sandstone_slab, orange_smooth_sandstone_double_slab);

		registerBlock(orange_sandstone_stairs);
		registerBlock(orange_smooth_sandstone_stairs);

		registerBlock(soil_cauldron, (ItemBlock) null);
		registerBlock(snowed_plant, (ItemBlock) null);
	}

	static void registerBlock(final Block block) {
		GameRegistry.registerBlock(block, ItemBlockCRWG.class, block.getUnlocalizedName());
	}

	static void registerBlock(final Block block, final Class<? extends ItemBlock> item_class) {
		GameRegistry.registerBlock(block, item_class, block.getUnlocalizedName());
	}

	static void registerBlock(final Block block, final ItemBlock item) {
		GameRegistry2.registerBlock(block, item, block.getUnlocalizedName());
	}

	static void registerSlabs(final Block single_slab, final Block double_slab) {
		GameRegistry2.registerBlock(single_slab, makeSlabItem(single_slab, double_slab, false), single_slab.getUnlocalizedName());
		GameRegistry2.registerBlock(double_slab, makeSlabItem(single_slab, double_slab, true), double_slab.getUnlocalizedName());
	}

	static Item makeSlabItem(final Block single_slab, final Block double_slab, final boolean is_double) {
		if (is_double) {
			return new ItemSlab(double_slab, (BlockSlab) single_slab, (BlockSlab) double_slab, false);
		}
		return new ItemSlab(single_slab, (BlockSlab) single_slab, (BlockSlab) double_slab, true);
	}

	public static boolean isModGrassBlock(final Block block) {
		return (block instanceof BlockGrassCRWG);
	}

	public static boolean isModDirtBlock(final Block block) {
		/* The Eclipse formatter can be dumb sometimes, and this code is in a place
		 * that is edited frequently.
		 */

		/* @formatter:off */
		return (
			block instanceof BlockDirtCRWG
			|| block instanceof BlockPodzol
			|| block instanceof BlockFarmlandCRWG
		);
		/* @formatter:on */
	}

	public static boolean isModFarmlandBlock(final Block block) {
		return (block instanceof BlockFarmlandCRWG);
	}
}
