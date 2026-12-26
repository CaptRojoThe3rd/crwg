package com.captrojo.crwg.world.biome;

import java.util.Random;

import com.captrojo.crwg.util.YVals;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.GenWorldForChunkGen;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.feature.FeatureGens;
import com.captrojo.crwg.world.gen.feature.tree.TreeGens;

import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;

public class BiomeJungle extends BiomeCRWGBase {
	private final byte sparseness;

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
			optns.grass = 25;
			optns.flowers = 4;
		} else if (this.sparseness == 1) {
			optns.trees = 9;
			optns.grass = 17;
			optns.flowers = 3;
		} else {
			optns.trees = 4;
			optns.grass = 10;
			optns.flowers = 2;
		}
		optns.pumpkin_chance = 0.0625F;

		this.decorator.setAllOptions(optns);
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
	public Feature getPumpkinGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return FeatureGens.melon;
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
