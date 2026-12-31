package com.captrojo.crwg.world.biome;

import java.util.Random;

import com.captrojo.crwg.block.ModBlocks;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.GenWorldForChunkGen;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.feature.FeatureGens;
import com.captrojo.crwg.world.gen.feature.tree.TreeGens;

import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

public class BiomeEnchantedAshForest extends CRWGBiome {
	private Feature[] flower_features;
	private FeatureGens.WeightedFeatureList grass_features;

	public BiomeEnchantedAshForest(final BiomeInfo info, final float temperature, final float rainfall) {
		super(info, temperature, rainfall);

		this.addFlower(Blocks.red_flower, 1, 3);
		this.addFlower(Blocks.red_flower, 2, 10);

		this.addFlower(ModBlocks.flower_sage, 0, 10);
		this.addFlower(ModBlocks.flower_woodland_sage, 0, 10);

		this.addFlower(ModBlocks.flower_hyacinth_aqua, 0, 10);
		this.addFlower(ModBlocks.flower_hyacinth_deepblue, 0, 10);
		this.addFlower(ModBlocks.flower_hyacinth_pink, 0, 10);
	}

	@Override
	protected void initDecorators(final long world_seed) {
		DecoratorOptions optns = new DecoratorOptions();

		optns.flowers = 3;
		optns.grass = 10;
		optns.waterlilies = 2;

		optns.trees = 5;

		this.decorator.setAllOptions(optns);
		
		this.flower_features = new Feature[] {
			FeatureGens.flower_allium,

			FeatureGens.flower_sage,
			FeatureGens.flower_woodland_sage,

			FeatureGens.flower_aqua_hyacinth,
			FeatureGens.flower_deep_blue_hyacinth,
			FeatureGens.flower_pink_hyacinth
		};
		
		this.grass_features = new FeatureGens.WeightedFeatureList(
			new FeatureGens.WeightedFeature(7, FeatureGens.grass),
			new FeatureGens.WeightedFeature(3, FeatureGens.short_grass),
			new FeatureGens.WeightedFeature(7, FeatureGens.damp_grass),
			new FeatureGens.WeightedFeature(3, FeatureGens.damp_short_grass),
			new FeatureGens.WeightedFeature(10, FeatureGens.clover_large),
			new FeatureGens.WeightedFeature(10, FeatureGens.clover)
		);
	}

	@Override
	public Feature getTreeGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		if (rand.nextInt(10) == 0) {
			return TreeGens.spruce_tiny;
		}
		return TreeGens.enchanted_ash;
	}

	@Override
	public Feature getFlowerGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		if (rand.nextInt(15) == 0) {
			return FeatureGens.flower_blue_orchid;
		}
		return this.flower_features[rand.nextInt(this.flower_features.length)];
	}

	@Override
	public Feature getGrassGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return this.grass_features.getRandomFeature(rand);
	}

	@Override
	public void decorate(final World world, final Random rand, final int cx0, final int cz0) {
		final GenWorld gw = new GenWorldForChunkGen(world);
		final BlockPos pos = new BlockPos();
		for (int i = 0; i < 2; i++) {
			pos.x = cx0 + 8 + rand.nextInt(16);
			pos.z = cz0 + 8 + rand.nextInt(16);
			pos.y = gw.getGndHeight(pos) - 1;
			FeatureGens.shallow_pond.generate(gw, rand, pos);
		}
		super.decorate(world, rand, cx0, cz0);
	}

	@Override
	@SideOnly(Side.CLIENT)
	public int getBiomeGrassColor(final int x, final int y, final int z) {
		double d0 = BiomeGenBase.plantNoise.func_151601_a((double) x * 0.0225, (double) z * 0.0225);
		if (d0 < -0.3) {
			return 0x69bc8c;
		}
		if (d0 < 0.3) {
			return 0x69bca7;
		}
		return 0x69a6bc;
	}
}
