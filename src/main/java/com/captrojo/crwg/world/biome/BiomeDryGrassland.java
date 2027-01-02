package com.captrojo.crwg.world.biome;

import com.captrojo.crwg.world.biome.info.BiomeInfo;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

public class BiomeDryGrassland extends BiomeGrassland {
	public BiomeDryGrassland(BiomeInfo info, int type) {
		super(info, type);
	}

	@Override
	@SideOnly(Side.CLIENT)
	public int getBiomeGrassColor(int x, int y, int z) {
		return 0xccbd6a;
	}
}
