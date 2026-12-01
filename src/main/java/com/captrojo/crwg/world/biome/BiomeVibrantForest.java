package com.captrojo.crwg.world.biome;

import java.util.Random;

import com.captrojo.crwg.mixins.interfaces.WorldCRWG;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.feature.tree.TreeGens;

import com.gtnewhorizon.gtnhlib.blockpos.BlockPos;

import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class BiomeVibrantForest extends BiomeCRWGBase
{
	public BiomeVibrantForest(final BiomeInfo info, final float temperature, final float rainfall)
	{
		super(info, temperature, rainfall);
	}

	@Override
	protected void initDecorators(final long world_seed)
	{
		DecoratorOptions optns = new DecoratorOptions();

		optns.trees = 8;

		this.decorator.setAllOptions(optns);
	}

	@Override
	public WorldGenerator getTreeGen(final World world, final Random rand, final BlockPos origin)
	{
		WorldCRWG world_crwg = (WorldCRWG) (Object) world;

		if (rand.nextInt(7) == 0) {
			int s = world_crwg.crwg$getSubspeciesVal(origin.x, origin.z) & 3;
			switch (s) {
			case 0:
				return TreeGens.spruce;
			case 1:
				return TreeGens.pine_small;
			case 2:
				return TreeGens.cedar_small;
			case 3:
				return TreeGens.tamarack_tiny;
			}
		}

		if (rand.nextInt(5) == 0) {
			return TreeGens.birch;
		}

		return rand.nextBoolean() ? TreeGens.oak_big : TreeGens.oak;
	}
}
