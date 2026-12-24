package com.captrojo.crwg.world.biome;

import com.captrojo.crwg.world.biome.info.BiomeInfo;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

public class BiomeDryGrassland extends BiomeGrassland {
	public BiomeDryGrassland(
		final BiomeInfo info, final float temperature, final float rainfall, final byte type
	) {
		super(info, temperature, rainfall, type);
	}

	@Override
	@SideOnly(Side.CLIENT)
	public int getBiomeGrassColor(int x, int y, int z) {
		return 0xccbd6a;
	}
}
