package com.captrojo.crwg.world.biome;

import java.util.Random;

import com.captrojo.crwg.event.VillageBlockPaletteEvent;
import com.captrojo.crwg.util.block.BlockMetas;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.feature.tree.TreeGens;

import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.init.Blocks;
import net.minecraft.world.biome.BiomeGenBase;

public class BiomeSavanna extends CRWGBiome {
	public BiomeSavanna(final BiomeInfo info, final float temperature, final float rainfall) {
		super(info, temperature, rainfall);
		this.spawnableCreatureList.add(new BiomeGenBase.SpawnListEntry(EntityHorse.class, 1, 2, 6));
	}

	@Override
	protected void initDecorators(final long world_seed) {
		DecoratorOptions optns = new DecoratorOptions();

		optns.flowers = 4;
		optns.grass = 20;
		optns.tall_grass = 7;

		optns.trees = 2;
		optns.tree_chance = 0.55F;

		this.decorator.setAllOptions(optns);
		
		
	}

	@Override
	public Feature getTreeGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		if (rand.nextInt(5) == 0) {
			return TreeGens.oak;
		}
		return TreeGens.acacia;
	}

	@Override
	public void modifyVillageBlockPalette(final VillageBlockPaletteEvent event) {
		if (event.original_block == Blocks.log) {
			event.changeLogBlock(BlockMetas.acacia_log);
		} else if (event.original_block == Blocks.planks) {
			event.changeBlock(BlockMetas.acacia_planks);
		} else if (event.original_block == Blocks.oak_stairs) {
			event.changeBlock(Blocks.acacia_stairs);
		} else {
			super.modifyVillageBlockPalette(event);
		}
	}
}
