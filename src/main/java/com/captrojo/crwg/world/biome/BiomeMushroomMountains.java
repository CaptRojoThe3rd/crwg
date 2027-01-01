package com.captrojo.crwg.world.biome;

import com.captrojo.crwg.util.block.BlockMetas;
import com.captrojo.crwg.util.block.IBlockMeta;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.data.GenPillarData;
import com.captrojo.crwg.world.gen.layer.GenLayerRand;

import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.GenLayerSmooth;
import net.minecraft.world.gen.layer.GenLayerZoom;
import net.minecraft.world.gen.layer.IntCache;

public class BiomeMushroomMountains extends BiomeMushroomField {
	private final GenLayer genlayer_soil;

	public BiomeMushroomMountains(BiomeInfo info, float temperature, float rainfall) {
		super(info, temperature, rainfall, 1);

		GenLayer layer = new GenLayerRand(100L, 2);
		layer = GenLayerZoom.magnify(110L, layer, 5);
		layer = new GenLayerSmooth(120L, layer);
		this.genlayer_soil = layer;
	}

	@Override
	protected void initWithWorldSeed(long world_seed) {
		super.initWithWorldSeed(world_seed);
		this.genlayer_soil.initWorldGenSeed(world_seed);
	}

	@Override
	public IBlockMeta getTopBlock(GenPillarData pdata) {
		IntCache.resetIntCache();
		int a = this.genlayer_soil.getInts(pdata.x(), pdata.z(), 1, 1)[0];
		if (a == 0) {
			return BlockMetas.stone;
		}
		return pdata.soil_type().mycelium();
	}

	@Override
	public IBlockMeta getFillerBlock(GenPillarData pdata, boolean low) {
		IntCache.resetIntCache();
		int a = this.genlayer_soil.getInts(pdata.x(), pdata.z(), 1, 1)[0];
		if (a == 0) {
			return BlockMetas.stone;
		}
		return super.getFillerBlock(pdata, low);
	}
}
