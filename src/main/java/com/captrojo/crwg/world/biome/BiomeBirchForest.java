package com.captrojo.crwg.world.biome;

import java.util.Random;

import com.captrojo.crwg.event.VillageBlockPaletteEvent;
import com.captrojo.crwg.util.block.BlockMetas;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.GenWorldForChunkGen;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.feature.FeatureGens;
import com.captrojo.crwg.world.gen.feature.tree.TreeGens;

import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;

public class BiomeBirchForest extends CRWGBiome {
	static final byte NORMAL = 0;
	static final byte CHAPARRAL = 1;
	static final byte OLD_GROWTH = 2;

	private final int type;

	public BiomeBirchForest(
		final BiomeInfo info, final float temperature, final float rainfall, final byte type
	) {
		super(info, temperature, rainfall);
		this.type = type;

		if (type == NORMAL || type == OLD_GROWTH) {
			this.spawnableCreatureList.add(new BiomeGenBase.SpawnListEntry(EntityWolf.class, 5, 4, 4));
		}
	}

	@Override
	protected void initDecorators(final long world_seed) {
		DecoratorOptions optns = new DecoratorOptions();

		optns.boulders = 1;
		optns.boulder_chance = 0.05F;

		if (this.type == NORMAL || this.type == OLD_GROWTH) {
			optns.trees = 10;
			optns.grass = 3;
			optns.flowers = 2;
		} else {
			optns.trees = 1;
			optns.grass = 12;
			optns.flowers = 5;
		}

		this.decorator.setAllOptions(optns);
	}

	@Override
	public Feature getTreeGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		if (this.type == OLD_GROWTH) {
			return rand.nextBoolean() ? TreeGens.birch : TreeGens.birch_tall;
		}
		return TreeGens.birch;
	}

	@Override
	public void modifyVillageBlockPalette(final VillageBlockPaletteEvent event) {
		if (event.original_block == Blocks.log) {
			event.changeLogBlock(BlockMetas.birch_log);
		} else if (event.original_block == Blocks.planks) {
			event.changeBlock(BlockMetas.birch_planks);
		} else if (event.original_block == Blocks.oak_stairs) {
			event.changeBlock(Blocks.birch_stairs);
		} else {
			super.modifyVillageBlockPalette(event);
		}
	}

	@Override
	public void decorate(final World world, final Random rand, final int cx0, final int cz0) {
		GenWorld gw = new GenWorldForChunkGen(world);
		BlockPos pos = new BlockPos(cx0 + 8, 0, cz0 + 8);
		int tall_flowers = rand.nextInt(5) - 2;
		for (int i = 0; i < tall_flowers; i++) {
			Feature gen = rand.nextBoolean() ? FeatureGens.dplant_lilac : FeatureGens.dplant_peony;
			gen.generate(gw, rand, pos);
		}

		super.decorate(world, rand, cx0, cz0);
	}
}
