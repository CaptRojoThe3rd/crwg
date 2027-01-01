package com.captrojo.crwg.world.biome.decoration.decors;

import java.util.Random;

import com.captrojo.crwg.util.YVals;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.decoration.util.DecoCoords;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.feature.Feature;

import net.minecraftforge.event.terraingen.DecorateBiomeEvent.Decorate.EventType;

public class RandXZGndDecoration extends Decoration {
	private final Decoration.FeatureProvider gen;
	private final Decoration.DecoIntProvider count;
	private final Decoration.DecoFloatProvider chance;

	public RandXZGndDecoration(
		EventType event_type,
		String event_desc,
		Decoration.FeatureProvider gen,
		Decoration.DecoIntProvider count,
		Decoration.DecoFloatProvider chance
	) {
		super(event_type, event_desc);
		this.gen = gen;
		this.count = count;
		this.chance = chance;
	}

	@Override
	public void decorate(GenWorld gw, Random rand, DecoCoords dpos) {
		BlockPos pos = new BlockPos();
		int count = this.count.getInt(gw, rand, dpos);
		float chance = this.chance.getFloat(gw, rand, dpos);
		for (int c = 0; c < count; c++) {
			if (chance < 1.0F && rand.nextFloat() > chance) {
				continue;
			}
			dpos.applyRandPos(pos);
			gw.getPutGndHeight(pos);
			if (pos.y < YVals.SEA_LVL_Y) {
				continue;
			}
			Feature gen = this.gen.get(gw, rand, pos);
			gen.generate(gw, rand, pos);
		}
	}
}
