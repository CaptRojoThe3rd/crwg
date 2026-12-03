package com.captrojo.crwg.world.biome;

import java.util.Random;

import com.captrojo.crwg.block.ModBlocks;
import com.captrojo.crwg.mixins.interfaces.WorldCRWG;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.feature.WorldGenFeature;
import com.captrojo.crwg.world.gen.feature.FeatureDoublePlant;
import com.captrojo.crwg.world.gen.feature.FeatureFlowers;
import com.captrojo.crwg.world.gen.feature.FeatureGens;
import com.captrojo.crwg.world.gen.feature.tree.TreeGens;

import com.gtnewhorizon.gtnhlib.blockpos.BlockPos;

import net.minecraft.block.BlockFlower;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.init.Blocks;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.feature.WorldGenerator;

public class BiomeOakForest extends BiomeCRWGBase {
	private static final FeatureFlowers[] FLOWER_FOREST_FLOWERS_A = {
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

	private static final FeatureFlowers[] FLOWER_FOREST_FLOWERS_B = {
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

	private FeatureFlowers[] getFlowerArray(final World world, final int x, final int y, final int z) {
		WorldCRWG world_crwg = (WorldCRWG) (Object) world;
		int s = world_crwg.crwg$getSubspeciesVal(x, z);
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
	public WorldGenerator getTreeGen(final World world, final Random rand, final BlockPos origin) {
		if (this.chaparral) {
			return (rand.nextInt(10) == 0) ? TreeGens.oak_big : TreeGens.oak;
		}
		return TreeGens.oak_big;
	}

	@Override
	public WorldGenerator getFlowerGen(final World world, final Random rand, final BlockPos origin) {
		if (this.flower_forest) {
			WorldGenFeature[] flower_arr = this.getFlowerArray(world, origin.x, origin.y, origin.z);
			double d = BiomeGenBase.plantNoise.func_151601_a(
				(double) origin.x / 96.0, (double) origin.z / 96.0
			);
			d = (d + 1.0) / 2.0;
			d = MathHelper.clamp_double(d, 0.0, 0.9999);
			int i = (int) (d * (double) flower_arr.length);
			return flower_arr[i];
		}
		if (rand.nextBoolean()) {
			return FeatureGens.flower_woodland_sage;
		}
		return super.getFlowerGen(world, rand, origin);
	}

	@Override
	public WorldGenerator getGrassGen(final World world, final Random rand, final BlockPos origin) {
		if (rand.nextInt(4) == 0) {
			return FeatureGens.tall_grass;
		}
		if (rand.nextInt(3) == 0) {
			return FeatureGens.clover_large;
		}
		return FeatureGens.clover;
	}

	@Override
	public void decorate(World world, Random rand, int cx0, int cz0) {
		final int cx8 = cx0 + 8;
		final int cz8 = cz0 + 8;
		final int y = world.getHeightValue(cx8, cz8);
		int tall_flowers = rand.nextInt(5) - 3;
		if (this.flower_forest) {
			tall_flowers += 2;
		}
		for (int i = 0; i < tall_flowers; i++) {
			int f = rand.nextInt(FLOWER_FOREST_DOUBLE_PLANTS.length);
			FLOWER_FOREST_DOUBLE_PLANTS[f].generate(world, rand, cx8, y, cz8);
		}
		super.decorate(world, rand, cx0, cz0);
	}

	@Override
	public void plantFlower(World world, Random rand, int x, int y, int z) {
		if (!this.flower_forest) {
			super.plantFlower(world, rand, x, y, z);
			return;
		}
		FeatureFlowers[] flower_arr = this.getFlowerArray(world, x, y, z);
		FeatureFlowers flower = flower_arr[rand.nextInt(flower_arr.length)];
		if (flower.block.canBlockStay(world, x, y, z)) {
			world.setBlock(x, y, z, flower.block, flower.meta, 3);
		}
	}
}
