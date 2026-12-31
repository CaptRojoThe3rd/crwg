package com.captrojo.crwg.world.biome;

import java.util.Random;

import com.captrojo.crwg.util.block.IBlockMeta;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.data.SoilIdx;
import com.captrojo.crwg.world.biome.data.SoilType;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.data.GenPillarData;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.feature.FeatureGens;
import com.captrojo.crwg.world.gen.layer.GenLayerRand;

import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.GenLayerSmooth;
import net.minecraft.world.gen.layer.GenLayerZoom;
import net.minecraft.world.gen.layer.IntCache;

public abstract class BiomeAbstractConiferous extends CRWGBiome {
	private static final SoilIdx[] TOP_BLOCKS = {
		SoilIdx.GRASS,
		SoilIdx.GRASS,
		SoilIdx.COARSE_DIRT,
		SoilIdx.COARSE_DIRT,
		SoilIdx.PODZOL
	};
	private static final SoilIdx[] FILL_BLOCKS = {
		SoilIdx.DIRT,
		SoilIdx.DIRT,
		SoilIdx.COARSE_DIRT,
		SoilIdx.COARSE_DIRT,
		SoilIdx.DIRT
	};

	private final GenLayer genlayer_soil;

	protected final boolean old_growth;

	private FeatureGens.WeightedFeatureList grass_features;

	public BiomeAbstractConiferous(
		final BiomeInfo info,
		final float temperature,
		final float rainfall,
		final boolean old_growth
	) {
		super(info, temperature, rainfall);
		this.old_growth = old_growth;

		if (old_growth) {
			GenLayer layer = new GenLayerRand(100L, TOP_BLOCKS.length);
			layer = GenLayerZoom.magnify(110L, layer, 4);
			layer = new GenLayerSmooth(120L, layer);
			this.genlayer_soil = layer;
		} else {
			this.genlayer_soil = null;
		}
	}

	@Override
	protected void initDecorators(final long world_seed) {
		DecoratorOptions optns = new DecoratorOptions();

		optns.boulders = 1;
		optns.boulder_chance = 0.1F;

		optns.grass = this.old_growth ? 10 : 4;

		optns.trees = 4;

		if (this.old_growth) {
			this.grass_features = new FeatureGens.WeightedFeatureList(
				new FeatureGens.WeightedFeature(10, FeatureGens.grass),
				new FeatureGens.WeightedFeature(10, FeatureGens.short_grass),
				new FeatureGens.WeightedFeature(20, FeatureGens.damp_grass),
				new FeatureGens.WeightedFeature(20, FeatureGens.damp_short_grass),
				new FeatureGens.WeightedFeature(10, FeatureGens.bush),
				new FeatureGens.WeightedFeature(80, FeatureGens.fern),
				new FeatureGens.WeightedFeature(100, FeatureGens.large_fern),
				new FeatureGens.WeightedFeature(30, FeatureGens.tall_grass)
			);
		} else {
			this.grass_features = new FeatureGens.WeightedFeatureList(
				new FeatureGens.WeightedFeature(10, FeatureGens.grass),
				new FeatureGens.WeightedFeature(10, FeatureGens.short_grass),
				new FeatureGens.WeightedFeature(20, FeatureGens.damp_grass),
				new FeatureGens.WeightedFeature(20, FeatureGens.damp_short_grass),
				new FeatureGens.WeightedFeature(10, FeatureGens.bush),
				new FeatureGens.WeightedFeature(40, FeatureGens.fern)
			);
		}

		this.decorator.setAllOptions(optns);
	}

	@Override
	protected void initWithWorldSeed(final long world_seed) {
		super.initWithWorldSeed(world_seed);
		if (this.genlayer_soil != null) {
			this.genlayer_soil.initWorldGenSeed(world_seed);
		}
	}

	@Override
	protected IBlockMeta getTopBlock(final GenPillarData pdata) {
		if (!this.old_growth) {
			return super.getTopBlock(pdata);
		}
		SoilType soil = pdata.soil_type();
		IntCache.resetIntCache();
		int a = this.genlayer_soil.getInts(pdata.x(), pdata.z(), 1, 1)[0];
		IBlockMeta block = soil.get(TOP_BLOCKS[a]);
		return block;
	}

	@Override
	protected IBlockMeta getFillerBlock(final GenPillarData pdata, final boolean low) {
		if (!this.old_growth) {
			return super.getFillerBlock(pdata, low);
		}
		SoilType soil = pdata.soil_type();
		if (low) {
			return soil.get(SoilIdx.COARSE_DIRT);
		}
		IntCache.resetIntCache();
		int a = this.genlayer_soil.getInts(pdata.x(), pdata.z(), 1, 1)[0];
		IBlockMeta block = soil.get(FILL_BLOCKS[a]);
		return block;
	}

	@Override
	public Feature getGrassGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return this.grass_features.getRandomFeature(rand);
	}

	@Override
	public abstract Feature getTreeGen(final GenWorld gw, final Random rand, final BlockPos pos);
}
