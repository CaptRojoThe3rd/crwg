package com.captrojo.crwg.world.biome;

import java.util.Random;

import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.feature.FeatureGens;
import com.gtnewhorizon.gtnhlib.blockpos.BlockPos;

import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class BiomeScrubland extends BiomeCRWGBase {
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
	}

	@Override
	public WorldGenerator getBushGen(final World world, final Random rand, final BlockPos pos) {
		return (rand.nextInt(3) == 0) ? FeatureGens.bush_dead : FeatureGens.bush;
	}
}
