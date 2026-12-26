package com.captrojo.crwg.world.biome;

import java.util.Random;

import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.feature.FeatureGens;
import com.captrojo.crwg.world.gen.feature.tree.TreeGens;

import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.util.MathHelper;
import net.minecraft.world.biome.BiomeGenBase;

public class BiomeRainbowForest extends BiomeCRWGBase {
	private static final Feature[] FLOWERS = {
		FeatureGens.flower_allium,
		FeatureGens.flower_houstonia,
		FeatureGens.flower_tulip_red,
		FeatureGens.flower_tulip_orange,
		FeatureGens.flower_tulip_white,
		FeatureGens.flower_tulip_pink,
		FeatureGens.flower_oxeye_daisy,

		FeatureGens.flower_purple_owls_clover,

		FeatureGens.flower_longspur_lupine,
		FeatureGens.flower_silver_lupine,
		FeatureGens.flower_sky_blue_lupine
	};

	private final boolean jungle;

	public BiomeRainbowForest(
		final BiomeInfo info, final float temperature, final float rainfall, final boolean jungle
	) {
		super(info, temperature, rainfall);
		this.jungle = jungle;
		this.spawnableCreatureList.add(new SpawnListEntry(EntityChicken.class, 5, 7, 14));
	}

	@Override
	protected void initDecorators(final long world_seed) {
		DecoratorOptions optns = new DecoratorOptions();

		optns.flowers = 20;
		optns.grass = 10;

		optns.trees = 25;

		optns.pumpkins = 2;

		this.decorator.setAllOptions(optns);
	}

	@Override
	public Feature getTreeGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		if (rand.nextBoolean()) {
			switch (rand.nextInt(5)) {
			case 0:
				return TreeGens.chroma_red_shrub;
			case 1:
				return TreeGens.chroma_green_shrub;
			case 2:
				return TreeGens.chroma_blue_shrub;
			case 3:
				return TreeGens.chroma_violet_shrub;
			case 4:
				return TreeGens.jungle_shrub;
			}
		}

		switch (rand.nextInt(this.jungle ? 10 : 9)) {
		case 0:
			return TreeGens.chroma_red;
		case 1:
			return TreeGens.chroma_green;
		case 2:
			return TreeGens.chroma_blue;
		case 3:
			return TreeGens.chroma_violet;
		case 4:
			return TreeGens.chroma_red_big;
		case 5:
			return TreeGens.chroma_green_big;
		case 6:
			return TreeGens.chroma_blue_big;
		case 7:
			return TreeGens.chroma_violet_big;
		case 8:
			return TreeGens.jungle_small;
		case 9:
			return TreeGens.jungle_large;
		}

		throw new IllegalStateException("Theoretically unreachable code");
	}

	@Override
	public Feature getFlowerGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		double d0 = (1.0 + BiomeGenBase.plantNoise.func_151601_a(
			(double) pos.x / 96.0, (double) pos.z / 96.0
		)) / 2.0;
		d0 = MathHelper.clamp_double(d0, 0.0, 0.9999);
		int i0 = (int) (d0 * (double) FLOWERS.length);
		return FLOWERS[i0];
	}

	@Override
	public Feature getPumpkinGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return FeatureGens.melon;
	}
}
