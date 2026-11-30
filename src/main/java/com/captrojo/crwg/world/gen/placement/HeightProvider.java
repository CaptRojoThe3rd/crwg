package com.captrojo.crwg.world.gen.placement;

import java.util.Random;

@FunctionalInterface
public interface HeightProvider
{
	int getHeight(final Random rand);
}
