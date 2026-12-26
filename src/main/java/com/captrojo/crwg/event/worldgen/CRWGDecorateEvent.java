package com.captrojo.crwg.event.worldgen;

import java.util.Random;

import com.captrojo.crwg.world.biome.decoration.util.DecoCoords;
import com.captrojo.crwg.world.gen.GenWorld;

import net.minecraftforge.event.terraingen.DecorateBiomeEvent;

public class CRWGDecorateEvent extends DecorateBiomeEvent.Decorate {
	public final GenWorld gw;
	public final String event_desc;

	public CRWGDecorateEvent(
		final GenWorld gw,
		final Random rand,
		final DecoCoords dpos,
		final EventType event_type,
		final String event_desc
	) {
		super(gw.world(), rand, dpos.x0(), dpos.z0(), event_type);
		this.gw = gw;
		this.event_desc = event_desc;
	}
}
