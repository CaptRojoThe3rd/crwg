package com.captrojo.crwg.world.biome.decoration.decors;

import java.util.Random;

import com.captrojo.crwg.util.func.TriArgFloatProvider;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.decoration.util.DecoCoords;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.feature.Feature;

import net.minecraftforge.event.terraingen.DecorateBiomeEvent.Decorate.EventType;

public class RandXZSeafloorDecoration extends Decoration {
	private final Decoration.FeatureProvider gen;
	private final Decoration.DecoIntProvider count;
	private final TriArgFloatProvider<GenWorld, Random, DecoCoords> chance;

	public RandXZSeafloorDecoration(
		final EventType event_type,
		final String event_desc,
		final Decoration.FeatureProvider gen,
		final Decoration.DecoIntProvider count,
		final Decoration.DecoFloatProvider chance
	) {
		super(event_type, event_desc);
		this.gen = gen;
		this.count = count;
		this.chance = chance;
	}

	@Override
	public void decorate(final GenWorld gw, final Random rand, final DecoCoords dpos) {
		final BlockPos pos = new BlockPos();
		final int count = this.count.getInt(gw, rand, dpos);
		final float chance = this.chance.getFloat(gw, rand, dpos);
		for (int c = 0; c < count; c++) {
			if (chance < 1.0F && rand.nextFloat() > chance) {
				continue;
			}
			dpos.applyRandPos(pos);
			gw.getPutGndHeight(pos);
			Feature gen = this.gen.get(gw, rand, pos);
			gen.generate(gw, rand, pos);
		}
	}
}
