package com.captrojo.crwg.world.biome;

import java.util.Random;

import com.captrojo.crwg.util.YVals;
import com.captrojo.crwg.util.block.BlockMeta;
import com.captrojo.crwg.util.block.BlockMetas;
import com.captrojo.crwg.util.block.IBlockMeta;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.data.SoilIdx;
import com.captrojo.crwg.world.biome.data.SoilType;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.data.GenPillarData;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.feature.ore.OreGens;
import com.captrojo.crwg.world.gen.feature.tree.TreeGens;
import com.captrojo.crwg.world.gen.layer.GenLayerRand;

import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.GenLayerSmooth;
import net.minecraft.world.gen.layer.GenLayerZoom;
import net.minecraft.world.gen.layer.IntCache;

public class BiomeSparseTemperateMountains extends BiomeCRWGBase {
	private static final SoilIdx[] TOP_BLOCKS = {SoilIdx.GRASS, SoilIdx.GRASS, SoilIdx.COARSE_DIRT, null};
	private static final SoilIdx[] FILL_BLOCKS = {SoilIdx.DIRT, SoilIdx.DIRT, SoilIdx.COARSE_DIRT, null};

	private final GenLayer genlayer_soil;

	public BiomeSparseTemperateMountains(
		final BiomeInfo info, final float temperature, final float rainfall
	) {
		super(info, temperature, rainfall);

		GenLayer layer = new GenLayerRand(100L, TOP_BLOCKS.length);
		layer = GenLayerZoom.magnify(110L, layer, 4);
		layer = new GenLayerSmooth(120L, layer);
		this.genlayer_soil = layer;
	}

	@Override
	protected void initDecorators(final long world_seed) {
		DecoratorOptions optns = new DecoratorOptions();

		optns.grass = 5;
		optns.flowers = 2;

		optns.trees = 1;
		optns.tree_chance = 0.4F;

		optns.liquid_waters = 0;
		optns.liquid_lavas = 0;

		this.decorator.setAllOptions(optns);
	}

	@Override
	protected void addAdditionalDecorations(final long world_seed) {
		this.decorator.addOreDecoration(OreGens.deco_emerald_mountain);
	}

	@Override
	protected void initWithWorldSeed(final long world_seed) {
		super.initWithWorldSeed(world_seed);
		this.genlayer_soil.initWorldGenSeed(world_seed);
	}

	@Override
	public IBlockMeta getTopBlock(final GenPillarData pdata) {
		IntCache.resetIntCache();
		int a = this.genlayer_soil.getInts(pdata.x(), pdata.z(), 1, 1)[0];
		if (a <= 1 && pdata.gnd_height() > (YVals.SEA_LVL_Y + 192)) {
			return BlockMetas.stone;
		}
		SoilType soil = pdata.soil_type();
		BlockMeta block = soil.get(TOP_BLOCKS[a]);
		if (block == null) {
			return BlockMetas.stone;
		}
		return block;
	}

	@Override
	public IBlockMeta getFillerBlock(final GenPillarData pdata, final boolean low) {
		IntCache.resetIntCache();
		int a = this.genlayer_soil.getInts(pdata.x(), pdata.z(), 1, 1)[0];
		if (a <= 1 && pdata.gnd_height() > (YVals.SEA_LVL_Y + 192)) {
			return BlockMetas.stone;
		}
		SoilType soil = pdata.soil_type();
		BlockMeta block = soil.get(FILL_BLOCKS[a]);
		if (block == null) {
			return BlockMetas.stone;
		}
		if (low) {
			return soil.get(SoilIdx.COARSE_DIRT);
		}
		return block;
	}

	@Override
	public Feature getTreeGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return rand.nextBoolean() ? TreeGens.spruce : TreeGens.oak_big;
	}
}
