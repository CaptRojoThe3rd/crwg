package com.captrojo.crwg.world.biome;

import java.util.Random;

import javax.annotation.Nullable;

import com.captrojo.crwg.event.VillageBlockPaletteEvent;
import com.captrojo.crwg.util.YVals;
import com.captrojo.crwg.util.block.BlockMetas;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.data.ScatteredFeatures;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.GenWorldForChunkGen;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.feature.FeatureGens;
import com.captrojo.crwg.world.gen.feature.tree.TreeGens;

import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;

public class BiomeJungle extends CRWGBiome {
	private final byte sparseness;
	
	private FeatureGens.WeightedFeatureList grass_features;

	public BiomeJungle(
		final BiomeInfo info, final float temperature, final float rainfall, final int sparseness
	) {
		super(info, temperature, rainfall);
		this.sparseness = (byte) sparseness;

		if (sparseness < 1) {
			this.spawnableMonsterList.add(new BiomeGenBase.SpawnListEntry(EntityOcelot.class, 2, 1, 1));
			this.spawnableCreatureList.add(new BiomeGenBase.SpawnListEntry(EntityChicken.class, 10, 4, 4));
		}
	}

	@Override
	protected void initDecorators(final long world_seed) {
		DecoratorOptions optns = new DecoratorOptions();

		if (this.sparseness == 0) {
			optns.trees = 25;
			optns.grass = 50;
			optns.flowers = 4;
		} else if (this.sparseness == 1) {
			optns.trees = 9;
			optns.grass = 34;
			optns.flowers = 3;
		} else {
			optns.trees = 4;
			optns.grass = 20;
			optns.flowers = 2;
		}
		optns.wild_crop_chance = 0.0625F;

		this.decorator.setAllOptions(optns);
		
		this.grass_features = new FeatureGens.WeightedFeatureList(
			new FeatureGens.WeightedFeature(2, FeatureGens.grass),
			new FeatureGens.WeightedFeature(1, FeatureGens.short_grass),
			new FeatureGens.WeightedFeature(4, FeatureGens.damp_grass),
			new FeatureGens.WeightedFeature(2, FeatureGens.damp_short_grass)
		);
	}

	@Override
	public Feature getTreeGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		if (rand.nextInt(10) == 0) {
			return TreeGens.oak_big;
		}
		if (rand.nextInt(4) == 0) {
			return TreeGens.jungle_shrub;
		}
		if (rand.nextInt(3) == 0) {
			return TreeGens.jungle_large;
		}
		return TreeGens.jungle_small;
	}

	@Override
	public Feature getGrassGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return this.grass_features.getRandomFeature(rand);
	}

	@Override
	public Feature getWildCropGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return FeatureGens.melon;
	}

	@Override
	public @Nullable ScatteredFeatures getScatteredFeature() {
		return ScatteredFeatures.JUNGLE_TEMPLE;
	}

	@Override
	public void modifyVillageBlockPalette(final VillageBlockPaletteEvent event) {
		if (event.original_block == Blocks.log) {
			event.changeLogBlock(BlockMetas.jungle_log);
		} else if (event.original_block == Blocks.planks) {
			event.changeBlock(BlockMetas.jungle_planks);
		} else if (event.original_block == Blocks.oak_stairs) {
			event.changeBlock(Blocks.jungle_stairs);
		} else {
			super.modifyVillageBlockPalette(event);
		}
	}

	@Override
	public void decorate(final World world, final Random rand, final int cx0, final int cz0) {
		super.decorate(world, rand, cx0, cz0);

		GenWorld gw = new GenWorldForChunkGen(world);
		BlockPos pos = new BlockPos(cx0 + 8, YVals.SEA_LVL_Y + 128, cz0 + 8);
		for (int i = 0; i < 50; i++) {
			FeatureGens.vines.generate(gw, rand, pos.offset(rand.nextInt(16), 0, rand.nextInt(16)));
		}
	}
}
