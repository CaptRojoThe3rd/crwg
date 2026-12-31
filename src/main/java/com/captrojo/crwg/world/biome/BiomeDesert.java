package com.captrojo.crwg.world.biome;

import java.util.Random;

import javax.annotation.Nullable;

import com.captrojo.crwg.event.VillageBlockPaletteEvent;
import com.captrojo.crwg.util.block.BlockMetas;
import com.captrojo.crwg.util.block.IBlockMeta;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.data.BiomeTypeCRWG;
import com.captrojo.crwg.world.biome.data.ScatteredFeatures;
import com.captrojo.crwg.world.biome.data.SoilType;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.data.GenPillarData;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.feature.FeatureGens;

import net.minecraft.init.Blocks;

public class BiomeDesert extends CRWGBiome {
	public BiomeDesert(final BiomeInfo info, final float temperature, final float rainfall) {
		super(info, temperature, rainfall);
		this.spawnableCreatureList.clear();
	}

	@Override
	protected void initDecorators(final long world_seed) {
		DecoratorOptions optns = new DecoratorOptions();

		optns.flowers = 0;
		optns.grass = 2;
		optns.grass_chance = 0.25F;
		optns.shrubs = 5;

		optns.reeds = 50;
		optns.cacti = 10;

		this.decorator.setAllOptions(optns);
	}

	@Override
	public SoilType getSoilType(final BiomeTypeCRWG bt, final int species) {
		SoilType soil_type = super.getSoilType(bt, species);
		if (soil_type == SoilType.SANDY_CLAY_LOAM) {
			return SoilType.SANDY_CLAY;
		} else if (soil_type == SoilType.SILTY_CLAY) {
			return SoilType.SANDY_LOAM;
		}
		return soil_type;
	}

	@Override
	public IBlockMeta getTopBlock(final GenPillarData pdata) {
		return BlockMetas.sand;
	}

	@Override
	public IBlockMeta getFillerBlock(final GenPillarData pdata, final boolean low) {
		return BlockMetas.sand;
	}

	@Override
	public Feature getGrassGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		if (rand.nextBoolean()) {
			return FeatureGens.dry_short_grass;
		}
		if (rand.nextBoolean()) {
			return FeatureGens.dry_tall_grass;
		}
		return FeatureGens.dry_grass;
	}

	@Override
	public Feature getBushGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return FeatureGens.bush_dead;
	}

	@Override
	public @Nullable ScatteredFeatures getScatteredFeature() {
		return ScatteredFeatures.DESERT_PYRAMID;
	}

	@Override
	public void modifyVillageBlockPalette(final VillageBlockPaletteEvent event) {
		if (event.original_block == Blocks.cobblestone) {
			event.changeBlock(BlockMetas.sandstone);
		} else if (event.original_block == Blocks.log) {
			event.changeBlock(BlockMetas.sandstone);
		} else if (event.original_block == Blocks.planks) {
			event.changeBlock(BlockMetas.cut_sandstone);
		} else if (event.original_block == Blocks.oak_stairs) {
			event.changeBlock(Blocks.sandstone_stairs);
		} else if (event.original_block == Blocks.stone_stairs) {
			event.changeBlock(Blocks.sandstone_stairs);
		} else if (event.original_block == Blocks.gravel) {
			event.changeBlock(BlockMetas.sandstone);
		} else {
			super.modifyVillageBlockPalette(event);
		}
	}
}
