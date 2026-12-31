package com.captrojo.crwg.world.biome;

import java.util.Random;

import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.feature.tree.TreeGens;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

public class BiomeFen extends BiomeAbstractSwamp {
	private final Feature tree_1;
	private final Feature tree_2;
	private final Feature shrub;
	private final int grass_color;
	private final int foliage_color;

	public BiomeFen(
		final BiomeInfo info, final float temperature, final float rainfall, final int type
	) {
		super(info, temperature, rainfall);

		if (type == 0) {
			this.tree_1 = TreeGens.spruce_tiny;
			this.tree_2 = TreeGens.cedar_tiny;
			this.shrub = TreeGens.cedar_shrub;
			this.grass_color = 0x9bb759;
			this.foliage_color = 0x88b759;
		} else {
			this.tree_1 = TreeGens.tamarack_tiny;
			this.tree_2 = TreeGens.pine_tiny;
			this.shrub = TreeGens.pine_shrub;
			this.grass_color = 0xb7b459;
			this.foliage_color = 0xabb759;
		}
	}

	@Override
	protected void initDecorators(final long world_seed) {
		super.initDecorators(world_seed);
		DecoratorOptions optns = this.decorator.getOptions(null);

		optns.flowers = 0;
		optns.grass = 10;
		optns.tall_grass = 30;

		optns.trees = 6;

		optns.reeds = 0;
		optns.wild_crops = 1;
		optns.wild_crop_chance = 0.01F;

		optns.waterlily_chance = 0.2F;
	}

	@Override
	public Feature getTreeGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		if (rand.nextInt(12) == 0) {
			return this.tree_1;
		}
		if (rand.nextInt(6) == 0) {
			return this.tree_2;
		}
		return this.shrub;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public int getBiomeGrassColor(final int x, final int y, final int z) {
		return this.grass_color;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public int getBiomeFoliageColor(final int x, final int y, final int z) {
		return this.foliage_color;
	}
}
