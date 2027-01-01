package com.captrojo.crwg.util;

import net.minecraft.init.Blocks;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;

public abstract class WorldUtil {
	public static boolean canMobsGrief(World world) {
		return world.getGameRules().getGameRuleBooleanValue("mobGriefing");
	}

	/* Similar to canSnowAtBody, but doesn't check if snow can actually be placed there. */
	public static boolean canSnowFallAt(World world, int x, int y, int z, boolean check_light) {
		BiomeGenBase biome = world.getBiomeGenForCoords(x, z);
		if (biome.getFloatTemperature(x, y, z) > 0.15F) {
			return false;
		}
		if (check_light) {
			return true;
		}
		return world.getSavedLightValue(EnumSkyBlock.Block, x, y, z) < 10;
	}

	public static boolean canPlaceSnowLayer(World world, int x, int y, int z) {
		return world.isAirBlock(x, y, z) && Blocks.snow_layer.canPlaceBlockAt(world, x, y, z);
	}
}
