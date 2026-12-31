package com.captrojo.crwg.world.biome;

import java.util.Random;

import com.captrojo.crwg.event.VillageBlockPaletteEvent;
import com.captrojo.crwg.util.block.BlockMetas;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.feature.FeatureGens;
import com.captrojo.crwg.world.gen.feature.tree.TreeGens;

import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.init.Blocks;
import net.minecraft.world.biome.BiomeGenBase;

public class BiomeGrassland extends CRWGBiome {
	static final int TYPE_PLAIN = 0;
	static final int TYPE_SUNFLOWER = 1;
	static final int TYPE_DRY = 2;
	static final int TYPE_COLD = 3;

	private final int type;

	private FeatureGens.WeightedFeatureList grass_features;

	public BiomeGrassland(
		final BiomeInfo info, final float temperature, final float rainfall, final int type
	) {
		super(info, temperature, rainfall);
		this.type = type;

		this.spawnableCreatureList.add(new BiomeGenBase.SpawnListEntry(EntityHorse.class, 5, 2, 6));

		if (type == TYPE_PLAIN || type == TYPE_SUNFLOWER) {
			this.flowers.clear();
			this.addFlower(Blocks.red_flower, 4, 3);
			this.addFlower(Blocks.red_flower, 5, 3);
			this.addFlower(Blocks.red_flower, 6, 3);
			this.addFlower(Blocks.red_flower, 7, 3);
			this.addFlower(Blocks.red_flower, 0, 20);
			this.addFlower(Blocks.red_flower, 3, 20);
			this.addFlower(Blocks.red_flower, 8, 20);
			this.addFlower(Blocks.yellow_flower, 0, 30);
		}
	}

	@Override
	protected void initDecorators(final long world_seed) {
		DecoratorOptions optns = new DecoratorOptions();

		if (this.type == TYPE_SUNFLOWER) {
			optns.flowers = 15;
		} else if (this.type == TYPE_PLAIN) {
			optns.flowers = 4;
		} else {
			optns.flowers = 0;
		}
		optns.grass = 40;
		optns.shrubs = 2;

		optns.trees = 1;
		optns.tree_chance = 0.05F;

		if (this.type == TYPE_DRY) {
			optns.wild_crops = 0;
		}

		if (this.type == TYPE_PLAIN || this.type == TYPE_SUNFLOWER) {
			this.grass_features = new FeatureGens.WeightedFeatureList(
				new FeatureGens.WeightedFeature(3, FeatureGens.short_grass),
				new FeatureGens.WeightedFeature(12, FeatureGens.grass),
				new FeatureGens.WeightedFeature(1, FeatureGens.damp_short_grass),
				new FeatureGens.WeightedFeature(6, FeatureGens.damp_grass),
				new FeatureGens.WeightedFeature(8, FeatureGens.wheat_grass),
				new FeatureGens.WeightedFeature(8, FeatureGens.clover)
			);
		} else if (this.type == TYPE_DRY) {
			this.grass_features = new FeatureGens.WeightedFeatureList(
				new FeatureGens.WeightedFeature(2, FeatureGens.short_grass),
				new FeatureGens.WeightedFeature(6, FeatureGens.grass),
				new FeatureGens.WeightedFeature(6, FeatureGens.wheat_grass)
			);
		} else if (this.type == TYPE_COLD) {
			this.grass_features = new FeatureGens.WeightedFeatureList(
				new FeatureGens.WeightedFeature(4, FeatureGens.short_grass),
				new FeatureGens.WeightedFeature(6, FeatureGens.grass),
				new FeatureGens.WeightedFeature(5, FeatureGens.damp_short_grass),
				new FeatureGens.WeightedFeature(8, FeatureGens.damp_grass),
				new FeatureGens.WeightedFeature(4, FeatureGens.clover)
			);
		}

		this.decorator.setAllOptions(optns);
	}

	@Override
	public Feature getTreeGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		if (this.type == TYPE_DRY) {
			return TreeGens.acacia_shrub;
		}
		if (this.type == TYPE_COLD) {
			return TreeGens.spruce_shrub;
		}
		return TreeGens.oak_shrub;
	}

	@Override
	public Feature getFlowerGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		if (this.type == TYPE_SUNFLOWER) {
			return FeatureGens.dplant_sunflower;
		}
		return super.getFlowerGen(gw, rand, pos);
	}

	@Override
	public Feature getGrassGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		if (rand.nextInt(8) == 0) {
			return FeatureGens.tall_grass;
		}
		return this.grass_features.getRandomFeature(rand);
	}

	@Override
	public void modifyVillageBlockPalette(final VillageBlockPaletteEvent event) {
		if (this.type != TYPE_COLD) {
			super.modifyVillageBlockPalette(event);
		} else {
			if (event.original_block == Blocks.log) {
				event.changeLogBlock(BlockMetas.spruce_log);
			} else if (event.original_block == Blocks.planks) {
				event.changeBlock(BlockMetas.spruce_planks);
			} else if (event.original_block == Blocks.oak_stairs) {
				event.changeBlock(Blocks.spruce_stairs);
			} else {
				super.modifyVillageBlockPalette(event);
			}
		}
	}
}
