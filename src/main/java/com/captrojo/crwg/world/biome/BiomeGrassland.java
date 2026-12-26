package com.captrojo.crwg.world.biome;

import java.util.Random;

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

public class BiomeGrassland extends BiomeCRWGBase {
	static final byte TYPE_PLAIN = 0;
	static final byte TYPE_SUNFLOWER = 1;
	static final byte TYPE_DRY = 2;
	static final byte TYPE_COLD = 3;

	private final byte type;

	public BiomeGrassland(
		final BiomeInfo info, final float temperature, final float rainfall, final byte type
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
		optns.grass = 10;
		optns.tall_grass = 2;
		optns.tall_grass_chance = 1.0F;
		optns.shrubs = 1;

		optns.trees = 1;
		optns.tree_chance = 0.05F;

		if (this.type == TYPE_DRY) {
			optns.pumpkins = 0;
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
		if (this.type != TYPE_DRY && rand.nextInt(5) == 0) {
			return FeatureGens.clover;
		}
		return FeatureGens.tall_grass;
	}

	@Override
	public Feature getTallGrassGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return FeatureGens.dplant_tall_grass;
	}
}
