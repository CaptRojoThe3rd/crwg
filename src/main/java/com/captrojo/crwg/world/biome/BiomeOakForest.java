package com.captrojo.crwg.world.biome;

import java.util.Random;

import com.captrojo.crwg.block.ModBlocks;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.GenWorldForChunkGen;
import com.captrojo.crwg.world.gen.GenWorldForExistingChunks;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.feature.FeatureDoublePlant;
import com.captrojo.crwg.world.gen.feature.FeatureGens;
import com.captrojo.crwg.world.gen.feature.FeaturePlants;
import com.captrojo.crwg.world.gen.feature.tree.TreeGens;

import net.minecraft.block.BlockFlower;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.init.Blocks;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;

public class BiomeOakForest extends BiomeCRWGBase {
	private static final FeaturePlants[] FLOWER_FOREST_FLOWERS_A = {
		FeatureGens.flower_poppy,
		FeatureGens.flower_allium,
		FeatureGens.flower_houstonia,
		FeatureGens.flower_tulip_red,
		FeatureGens.flower_tulip_orange,
		FeatureGens.flower_tulip_white,
		FeatureGens.flower_tulip_pink,
		FeatureGens.flower_oxeye_daisy,

		/* duplicate this one to make it more common */
		FeatureGens.flower_woodland_sage,
		FeatureGens.flower_woodland_sage
	};

	private static final FeaturePlants[] FLOWER_FOREST_FLOWERS_B = {
		FeatureGens.flower_sage,
		FeatureGens.flower_woodland_sage,

		FeatureGens.flower_aqua_hyacinth,
		FeatureGens.flower_cream_hyacinth,
		FeatureGens.flower_crimson_hyacinth,
		FeatureGens.flower_deep_blue_hyacinth,
		FeatureGens.flower_pink_hyacinth,
		FeatureGens.flower_salmon_pink_hyacinth
	};

	private static final FeatureDoublePlant[] FLOWER_FOREST_DOUBLE_PLANTS = {
		FeatureGens.dplant_lilac,
		FeatureGens.dplant_peony,
		FeatureGens.dplant_rose_bush,
		FeatureGens.dplant_purple_nightshade
	};

	public static final byte NORMAL = 0;
	public static final byte CHAPARRAL = 1;
	public static final byte FLOWER = 2;
	public static final byte FLOWER_CHAPARRAL = 3;

	private final int type;
	final boolean chaparral;
	final boolean flower_forest;

	public BiomeOakForest(
		final BiomeInfo info, final float temperature, final float rainfall, final byte type
	) {
		super(info, temperature, rainfall);
		this.type = type;

		this.chaparral = (type == CHAPARRAL || type == FLOWER_CHAPARRAL);
		this.flower_forest = (type == FLOWER || type == FLOWER_CHAPARRAL);

		if (type == NORMAL) {
			this.spawnableCreatureList.add(new BiomeGenBase.SpawnListEntry(EntityWolf.class, 5, 4, 4));
		} else if (type == FLOWER) {
			this.spawnableCreatureList.add(new BiomeGenBase.SpawnListEntry(EntityWolf.class, 5, 2, 3));
		}

		if (type == FLOWER || type == FLOWER_CHAPARRAL) {
			this.flowers.clear();
			for (int i = 0; i < BlockFlower.field_149859_a.length; i++) {
				this.addFlower(Blocks.red_flower, i == 1 ? 0 : i, 10);
			}
			this.addFlower(ModBlocks.flower_woodland_sage, 0, 10);
		}
	}

	private FeaturePlants[] getFlowerArray(final GenWorld world, final BlockPos pos) {
		int s = world.getSubspeciesVal(pos);
		return ((s & 1) == 0) ? FLOWER_FOREST_FLOWERS_A : FLOWER_FOREST_FLOWERS_B;
	}

	@Override
	protected void initDecorators(final long world_seed) {
		DecoratorOptions optns = new DecoratorOptions();

		optns.boulders = 1;
		optns.boulder_chance = 0.05F;

		if (this.type == NORMAL) {
			optns.trees = 10;
			optns.flowers = 3;
			optns.grass = 12;
		} else if (this.type == CHAPARRAL) {
			optns.trees = 1;
			optns.flowers = 5;
			optns.grass = 8;
		} else if (this.type == FLOWER) {
			optns.trees = 7;
			optns.flowers = 60;
			optns.grass = 2;
		} else if (this.type == FLOWER_CHAPARRAL) {
			optns.trees = 1;
			optns.flowers = 25;
			optns.grass = 2;
		}

		this.decorator.setAllOptions(optns);
	}

	@Override
	public Feature getTreeGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		if (this.chaparral) {
			return (rand.nextInt(10) == 0) ? TreeGens.oak_big : TreeGens.oak;
		}
		return TreeGens.oak_big;
	}

	@Override
	public Feature getFlowerGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		if (this.flower_forest) {
			FeaturePlants[] flower_arr = this.getFlowerArray(gw, pos);
			double d = BiomeGenBase.plantNoise.func_151601_a(
				(double) pos.x / 96.0, (double) pos.z / 96.0
			);
			d = (d + 1.0) / 2.0;
			d = MathHelper.clamp_double(d, 0.0, 0.9999);
			int i = (int) (d * (double) flower_arr.length);
			return flower_arr[i];
		}
		if (rand.nextBoolean()) {
			return FeatureGens.flower_woodland_sage;
		}
		return super.getFlowerGen(gw, rand, pos);
	}

	@Override
	public Feature getGrassGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		if (rand.nextInt(4) == 0) {
			return FeatureGens.tall_grass;
		}
		if (rand.nextInt(3) == 0) {
			return FeatureGens.clover_large;
		}
		return FeatureGens.clover;
	}

	@Override
	public void decorate(final World world, final Random rand, final int cx0, final int cz0) {
		final GenWorld gw = new GenWorldForChunkGen(world);
		final BlockPos pos = new BlockPos(cx0 + 8, 0, cz0 + 8);
		gw.getPutTopHeight(pos);
		
		int tall_flowers = rand.nextInt(5) - 3;
		if (this.flower_forest) {
			tall_flowers += 2;
		}
		for (int i = 0; i < tall_flowers; i++) {
			int f = rand.nextInt(FLOWER_FOREST_DOUBLE_PLANTS.length);
			FLOWER_FOREST_DOUBLE_PLANTS[f].generate(gw, rand, pos);
		}
		super.decorate(world, rand, cx0, cz0);
	}

	@Override
	public void plantFlower(final World world, final Random rand, final int x, final int y, final int z) {
		if (!this.flower_forest) {
			super.plantFlower(world, rand, x, y, z);
			return;
		}
		GenWorld gw = new GenWorldForExistingChunks(world);
		BlockPos pos = new BlockPos(x, y, z);
		FeaturePlants[] flower_arr = this.getFlowerArray(gw, pos);
		FeaturePlants flower = flower_arr[rand.nextInt(flower_arr.length)];
		if (gw.canStay(pos, flower.block())) {
			gw.setBlock(pos, flower.block());
		}
	}
}
