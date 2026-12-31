package com.captrojo.crwg.world.biome;

import java.util.Random;

import com.captrojo.crwg.event.VillageBlockPaletteEvent;
import com.captrojo.crwg.util.block.BlockMetas;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.feature.FeatureGens;

import net.minecraft.init.Blocks;

public class BiomeScrubland extends CRWGBiome {
	private FeatureGens.WeightedFeatureList grass_features;

	public BiomeScrubland(final BiomeInfo info, final float temperature, final float rainfall) {
		super(info, temperature, rainfall);
	}

	@Override
	protected void initDecorators(long world_seed) {
		DecoratorOptions optns = new DecoratorOptions();

		optns.grass_chance = 0.25F;
		optns.shrubs = 20;
		optns.shrub_chance = 0.75F;

		this.decorator.setAllOptions(optns);

		this.grass_features = new FeatureGens.WeightedFeatureList(
			new FeatureGens.WeightedFeature(2, FeatureGens.grass),
			new FeatureGens.WeightedFeature(1, FeatureGens.short_grass)
		);
	}

	@Override
	public Feature getGrassGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return this.grass_features.getRandomFeature(rand);
	}

	@Override
	public Feature getBushGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return (rand.nextInt(3) == 0) ? FeatureGens.bush_dead : FeatureGens.bush;
	}

	@Override
	public void modifyVillageBlockPalette(final VillageBlockPaletteEvent event) {
		if (event.original_block == Blocks.log) {
			event.changeLogBlock(BlockMetas.acacia_log);
		} else if (event.original_block == Blocks.planks) {
			event.changeBlock(BlockMetas.acacia_planks);
		} else if (event.original_block == Blocks.oak_stairs) {
			event.changeBlock(Blocks.acacia_stairs);
		} else {
			super.modifyVillageBlockPalette(event);
		}
	}
}
