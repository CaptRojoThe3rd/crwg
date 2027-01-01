package com.captrojo.crwg.world.biome;

import java.util.Random;

import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.feature.tree.TreeGens;

import net.minecraft.world.biome.BiomeGenBase;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

public class BiomeCypressSwamp extends BiomeAbstractSwamp {
	public BiomeCypressSwamp(BiomeInfo info, float temperature, float rainfall) {
		super(info, temperature, rainfall);
		this.waterColorMultiplier = 0x9ffc4e;
	}

	@Override
	protected void initDecorators(long world_seed) {
		super.initDecorators(world_seed);
		DecoratorOptions optns = this.decorator.getOptions(null);
		optns.trees = 4;
		optns.grass = 6;
		optns.flowers = 0;
	}

	@Override
	public Feature getTreeGen(GenWorld gw, Random rand, BlockPos pos) {
		return TreeGens.bald_cypress;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public int getBiomeGrassColor(int x, int y, int z) {
		double d0 = BiomeGenBase.plantNoise.func_151601_a((double) x * 0.01, (double) z * 0.01);
		return (d0 < -0.1) ? 0x428c32 : 0x6f9e50;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public int getBiomeFoliageColor(int x, int y, int z) {
		return 0x6f9e50;
	}
}
