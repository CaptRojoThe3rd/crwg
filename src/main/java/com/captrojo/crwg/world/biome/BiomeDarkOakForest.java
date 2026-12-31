package com.captrojo.crwg.world.biome;

import java.util.Random;

import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.GenWorldForChunkGen;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.feature.FeatureGens;
import com.captrojo.crwg.world.gen.feature.tree.TreeGens;

import net.minecraft.world.World;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

public class BiomeDarkOakForest extends CRWGBiome {
	private FeatureGens.WeightedFeatureList grass_features;

	public BiomeDarkOakForest(final BiomeInfo info, final float temperature, final float rainfall) {
		super(info, temperature, rainfall);
	}

	@Override
	protected void initDecorators(final long world_seed) {
		DecoratorOptions optns = new DecoratorOptions();
		optns.trees = 0; /* we will generate them ourselves */
		optns.grass = 4;
		this.decorator.setAllOptions(optns);
		this.grass_features = new FeatureGens.WeightedFeatureList(
			new FeatureGens.WeightedFeature(2, FeatureGens.short_grass),
			new FeatureGens.WeightedFeature(6, FeatureGens.grass),
			new FeatureGens.WeightedFeature(4, FeatureGens.damp_short_grass),
			new FeatureGens.WeightedFeature(12, FeatureGens.damp_grass)
		);
	}

	@Override
	public Feature getTreeGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		if (rand.nextInt(3) == 0) {
			return TreeGens.birch;
		}
		return TreeGens.dark_oak;
	}

	@Override
	public Feature getGrassGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return this.grass_features.getRandomFeature(rand);
	}

	@Override
	public void decorate(final World world, final Random rand, final int cx0, final int cz0) {
		/* We generate trees here to ensure they are spaced nicely and create a canopy */
		final GenWorld gw = new GenWorldForChunkGen(world);
		final BlockPos pos = new BlockPos();
		for (int xt = 0; xt < 4; xt++) {
			for (int zt = 0; zt < 4; zt++) {
				pos.x = cx0 + (xt * 4) + 9 + rand.nextInt(3);
				pos.z = cz0 + (zt * 4) + 9 + rand.nextInt(3);
				pos.y = world.getHeightValue(pos.x, pos.z);

				if (rand.nextInt(20) == 0) {
					FeatureGens.big_mushroom.generate(gw, rand, pos);
				} else {
					Feature tree = this.getTreeGen(gw, rand, pos);
					tree.generate(gw, rand, pos);
				}
			}
		}
		super.decorate(world, rand, cx0, cz0);
	}

	@Override
	@SideOnly(Side.CLIENT)
	public int getBiomeGrassColor(final int x, final int y, final int z) {
		int color = super.getBiomeGrassColor(x, y, z);
		return (color & 0xfefefe) + 0x28340a >> 1;
	}
}
