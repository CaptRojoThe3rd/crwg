package com.captrojo.crwg.world.biome.decoration.decors;

import java.util.Random;

import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.decoration.util.DecoCoords;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.placement.HeightProvider;

public class OreDecoration extends Decoration {
	private final Feature gen;
	private final HeightProvider height_prov;
	private final Decoration.DecoIntProvider count;
	private final Decoration.DecoFloatProvider chance;

	public OreDecoration(
		Enum<?> event_type,
		String event_desc,
		Feature gen,
		HeightProvider height_prov,
		Decoration.DecoIntProvider count,
		Decoration.DecoFloatProvider chance
	) {
		super(event_type, event_desc);
		this.gen = gen;
		this.height_prov = height_prov;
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
			pos.y = this.height_prov.getHeight(rand);
			this.gen.generate(gw, rand, pos);
		}
	}
}
