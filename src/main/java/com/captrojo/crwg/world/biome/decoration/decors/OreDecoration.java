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
		final Enum<?> event_type,
		final String event_desc,
		final Feature gen,
		final HeightProvider height_prov,
		final Decoration.DecoIntProvider count,
		final Decoration.DecoFloatProvider chance
	) {
		super(event_type, event_desc);
		this.gen = gen;
		this.height_prov = height_prov;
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
			pos.y = this.height_prov.getHeight(rand);
			this.gen.generate(gw, rand, pos);
		}
	}
}
