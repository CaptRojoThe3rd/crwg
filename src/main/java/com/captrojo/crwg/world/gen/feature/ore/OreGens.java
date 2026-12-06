package com.captrojo.crwg.world.gen.feature.ore;

import java.util.List;

import com.google.common.collect.Lists;

import com.captrojo.crwg.util.YVals;
import com.captrojo.crwg.util.block.BlockReplacement;
import com.captrojo.crwg.util.block.BlockReplacer;
import com.captrojo.crwg.util.block.BlockReplacerForDirt;
import com.captrojo.crwg.world.biome.decoration.decors.Decoration;
import com.captrojo.crwg.world.gen.placement.HeightProvTrapezoid;
import com.captrojo.crwg.world.gen.placement.HeightProvUniform;

import net.minecraft.init.Blocks;
import net.minecraft.world.gen.feature.WorldGenerator;

import net.minecraftforge.event.terraingen.OreGenEvent.GenerateMinable.EventType;

public abstract class OreGens {
	private static Decoration deco_dirt;
	private static Decoration deco_gravel;

	private static Decoration deco_coal_upper;
	private static Decoration deco_coal_lower;

	private static Decoration deco_iron_upper;
	private static Decoration deco_iron_middle;
	private static Decoration deco_iron_small;

	private static Decoration deco_gold;
	public static Decoration deco_gold_mesa;

	private static Decoration deco_redstone;
	private static Decoration deco_redstone_lower;

	private static Decoration deco_lapis;
	private static Decoration deco_lapis_buried;

	public static Decoration deco_emerald_mountain;

	private static Decoration deco_diamond_small;
	private static Decoration deco_diamond_medium;
	private static Decoration deco_diamond_large;
	private static Decoration deco_diamond_buried;

	public static void init() {
		BlockReplacer dirt_replacer = new BlockReplacerForDirt(
			new BlockReplacement(Blocks.stone, Blocks.dirt)
		);
		BlockReplacer gravel_replacer = new BlockReplacer(
			new BlockReplacement(Blocks.stone, Blocks.gravel)
		);
		BlockReplacer coal_replacer = new BlockReplacer(
			new BlockReplacement(Blocks.stone, Blocks.coal_ore)
		);
		BlockReplacer iron_replacer = new BlockReplacer(
			new BlockReplacement(Blocks.stone, Blocks.iron_ore)
		);
		BlockReplacer gold_replacer = new BlockReplacer(
			new BlockReplacement(Blocks.stone, Blocks.gold_ore)
		);
		BlockReplacer redstone_replacer = new BlockReplacer(
			new BlockReplacement(Blocks.stone, Blocks.redstone_ore)
		);
		BlockReplacer lapis_replacer = new BlockReplacer(
			new BlockReplacement(Blocks.stone, Blocks.lapis_ore)
		);
		BlockReplacer emerald_replacer = new BlockReplacer(
			new BlockReplacement(Blocks.stone, Blocks.emerald_ore)
		);
		BlockReplacer diamond_replacer = new BlockReplacer(
			new BlockReplacement(Blocks.stone, Blocks.diamond_ore)
		);

		WorldGenerator gen_dirt = new FeatureOreBlob(dirt_replacer, 33, 0.0F);
		WorldGenerator gen_gravel = new FeatureOreBlob(gravel_replacer, 33, 0.0F);
		WorldGenerator gen_coal = new FeatureOreBlob(coal_replacer, 17, 0.0F);
		WorldGenerator gen_coal_buried = new FeatureOreBlob(coal_replacer, 17, 0.5F);
		WorldGenerator gen_iron = new FeatureOreBlob(iron_replacer, 9, 0.0F);
		WorldGenerator gen_iron_small = new FeatureOreBlob(iron_replacer, 4, 0.0F);
		WorldGenerator gen_gold = new FeatureOreBlob(gold_replacer, 9, 0.0F);
		WorldGenerator gen_gold_buried = new FeatureOreBlob(gold_replacer, 9, 0.5F);
		WorldGenerator gen_redstone = new FeatureOreBlob(redstone_replacer, 8, 0.0F);
		WorldGenerator gen_lapis = new FeatureOreBlob(lapis_replacer, 7, 0.0F);
		WorldGenerator gen_lapis_buried = new FeatureOreBlob(lapis_replacer, 7, 1.0F);
		WorldGenerator gen_emerald = new FeatureOreBlob(emerald_replacer, 3, 0.0F);
		WorldGenerator gen_diamond_small = new FeatureOreBlob(diamond_replacer, 4, 0.5F);
		WorldGenerator gen_diamond_medium = new FeatureOreBlob(diamond_replacer, 8, 0.5F);
		WorldGenerator gen_diamond_large = new FeatureOreBlob(diamond_replacer, 12, 0.7F);
		WorldGenerator gen_diamond_buried = new FeatureOreBlob(diamond_replacer, 8, 1.0F);

		deco_dirt = Decoration.newOre(
			EventType.DIRT, null, gen_dirt,
			new HeightProvUniform(YVals.SEA_LVL_Y - 64, YVals.SEA_LVL_Y + 96), 7, 1.0F
		);
		deco_gravel = Decoration.newOre(
			EventType.GRAVEL, null, gen_gravel,
			new HeightProvUniform(YVals.MIN_Y_LVL, YVals.MAX_Y_LVL), 14, 1.0F
		);

		deco_coal_upper = Decoration.newOre(
			EventType.COAL, "Coal Upper", gen_coal,
			new HeightProvUniform(YVals.SEA_LVL_Y + 72, YVals.MAX_Y_LVL), 30, 1.0F
		);
		deco_coal_lower = Decoration.newOre(
			EventType.COAL, "Coal Lower", gen_coal_buried,
			new HeightProvTrapezoid(YVals.SEA_LVL_Y - 64, YVals.SEA_LVL_Y + 128), 20, 1.0F
		);

		deco_iron_upper = Decoration.newOre(
			EventType.IRON, "Iron Upper", gen_iron,
			new HeightProvTrapezoid(YVals.SEA_LVL_Y + 16, YVals.SEA_LVL_Y + 320), 90, 1.0F
		);
		deco_iron_middle = Decoration.newOre(
			EventType.IRON, "Iron Middle", gen_iron,
			new HeightProvTrapezoid(YVals.SEA_LVL_Y - 80, YVals.SEA_LVL_Y - 8), 10, 1.0F
		);
		deco_iron_small = Decoration.newOre(
			EventType.IRON, "Iron Small", gen_iron_small,
			new HeightProvUniform(YVals.MIN_Y_LVL, YVals.SEA_LVL_Y + 8), 10, 1.0F
		);

		deco_gold = Decoration.newOre(
			EventType.GOLD, "Gold Basic", gen_gold_buried,
			new HeightProvTrapezoid(YVals.SEA_LVL_Y - 128, YVals.SEA_LVL_Y - 32), 4, 1.0F
		);
		deco_gold_mesa = Decoration.newOre(
			EventType.GOLD, "Gold Mesa", gen_gold,
			new HeightProvUniform(YVals.SEA_LVL_Y - 32, YVals.SEA_LVL_Y + 192), 50, 1.0F
		);

		deco_redstone = Decoration.newOre(
			EventType.REDSTONE, "Redstone Basic", gen_redstone,
			new HeightProvUniform(YVals.MIN_Y_LVL, YVals.SEA_LVL_Y - 49), 4, 1.0F
		);
		deco_redstone_lower = Decoration.newOre(
			EventType.REDSTONE, "Redstone Lower", gen_redstone,
			new HeightProvTrapezoid(YVals.MIN_Y_LVL - 32, YVals.MIN_Y_LVL + 32), 8, 1.0F
		);

		deco_lapis = Decoration.newOre(
			EventType.LAPIS, "Lapis Exposed", gen_lapis,
			new HeightProvTrapezoid(YVals.SEA_LVL_Y - 96, YVals.SEA_LVL_Y - 32), 2, 1.0F
		);
		deco_lapis_buried = Decoration.newOre(
			EventType.LAPIS, "Lapis Buried", gen_lapis_buried,
			new HeightProvUniform(YVals.MIN_Y_LVL, YVals.SEA_LVL_Y), 4, 1.0F
		);

		deco_emerald_mountain = Decoration.newOre(
			EventType.CUSTOM, "Emerald Mountain", gen_emerald,
			new HeightProvTrapezoid(YVals.SEA_LVL_Y - 80, YVals.SEA_LVL_Y + 416), 100, 1.0F
		);

		deco_diamond_small = Decoration.newOre(
			EventType.DIAMOND, "Diamond Small", gen_diamond_small,
			new HeightProvTrapezoid(YVals.MIN_Y_LVL - 80, YVals.MIN_Y_LVL + 80), 7, 1.0F
		);
		deco_diamond_medium = Decoration.newOre(
			EventType.DIAMOND, "Diamond Medium", gen_diamond_medium,
			new HeightProvTrapezoid(YVals.SEA_LVL_Y - 128, YVals.SEA_LVL_Y - 68), 2, 1.0F
		);
		deco_diamond_large = Decoration.newOre(
			EventType.DIAMOND, "Diamond Large", gen_diamond_large,
			new HeightProvTrapezoid(YVals.MIN_Y_LVL - 80, YVals.MIN_Y_LVL + 80), 1, 1.0F / 9.0F
		);
		deco_diamond_buried = Decoration.newOre(
			EventType.DIAMOND, "Diamond Buried", gen_diamond_buried,
			new HeightProvTrapezoid(YVals.MIN_Y_LVL - 80, YVals.MIN_Y_LVL + 80), 4, 1.0F
		);
	}

	public static List<Decoration> getDefaultOreGens() {
		return Lists.newArrayList(
			deco_dirt,
			deco_gravel,

			deco_coal_upper,
			deco_coal_lower,

			deco_iron_upper,
			deco_iron_middle,
			deco_iron_small,

			deco_gold,

			deco_redstone,
			deco_redstone_lower,

			deco_lapis,
			deco_lapis_buried,

			deco_diamond_small,
			deco_diamond_medium,
			deco_diamond_large,
			deco_diamond_buried
		);
	}
}
