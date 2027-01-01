package com.captrojo.crwg.world.biome;

import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

public class BiomeBog extends BiomeAbstractSwamp {
	private final int grass_color;
	private final int foliage_color;

	public BiomeBog(
		BiomeInfo info, float temperature, float rainfall, int type
	) {
		super(info, temperature, rainfall);

		if (type == 0) {
			this.grass_color = 0x6a8232;
			this.foliage_color = 0xa5af44;
		} else {
			this.grass_color = 0x93772a;
			this.foliage_color = 0x93852a;
		}
	}

	@Override
	protected void initDecorators(long world_seed) {
		super.initDecorators(world_seed);
		DecoratorOptions optns = this.decorator.getOptions(null);

		optns.flowers = 0;
		optns.grass = 20;

		optns.reeds = 0;
		optns.wild_crops = 0;

		optns.waterlily_chance = 0.3F;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public int getBiomeGrassColor(int x, int y, int z) {
		return this.grass_color;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public int getBiomeFoliageColor(int x, int y, int z) {
		return this.foliage_color;
	}
}
