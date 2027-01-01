package com.captrojo.crwg.world.biome;

import java.util.Random;

import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.decoration.util.DecoCoords;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.feature.FeatureGens;
import com.captrojo.crwg.world.gen.feature.tree.TreeGens;

import net.minecraft.world.biome.BiomeGenBase;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

public class BiomeMarsh extends BiomeAbstractSwamp {
	private final int grass_color;
	private final int foliage_color;

	public BiomeMarsh(BiomeInfo info, float temperature, float rainfall, int type) {
		super(info, temperature, rainfall);

		if (type == 0) {
			this.grass_color = 0x708440;
			this.foliage_color = 0x628440;
		} else {
			this.grass_color = 0x848240;
			this.foliage_color = 0x7b8440;
		}
	}

	private int getTreeCount(GenWorld gw, Random rand, DecoCoords dpos) {
		double d = BiomeGenBase.plantNoise.func_151601_a(
			(double) dpos.x0() / 256.0,
			(double) dpos.z0() / 256.0
		);
		if (d < -0.333) {
			return 7;
		}
		return 0;
	}

	@Override
	protected void initDecorators(long world_seed) {
		super.initDecorators(world_seed);
		DecoratorOptions optns = this.decorator.getOptions(null);

		optns.grass = 60;

		optns.p_trees = this::getTreeCount;
	}

	@Override
	public Feature getTreeGen(GenWorld gw, Random rand, BlockPos pos) {
		return TreeGens.willow_black;
	}

	@Override
	public Feature getGrassGen(GenWorld gw, Random rand, BlockPos pos) {
		return rand.nextInt(4) == 0 ? super.getGrassGen(gw, rand, pos) : FeatureGens.tall_grass;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public int getBiomeGrassColor(int x, int y, int z) {
		return this.grass_color;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public int getBiomeFoliageColor(int x, int y, int z) {
		return this.foliage_color;
	}
}
