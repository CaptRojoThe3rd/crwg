package com.captrojo.crwg.util;

import net.minecraft.world.World;

public abstract class WorldUtil {
	public static boolean canMobsGrief(final World world) {
		return world.getGameRules().getGameRuleBooleanValue("mobGriefing");
	}
}
