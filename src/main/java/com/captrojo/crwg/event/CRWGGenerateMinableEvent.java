package com.captrojo.crwg.event;

import java.util.Random;

import com.captrojo.crwg.world.biome.decoration.util.DecoCoords;
import com.captrojo.crwg.world.gen.GenWorld;

import net.minecraftforge.event.terraingen.OreGenEvent;

public class CRWGGenerateMinableEvent extends OreGenEvent.GenerateMinable {
	public final GenWorld gw;
	public final String event_desc;

	/* Hopefully other mods aren't depending on the WorldGenerator being non-null... */
	public CRWGGenerateMinableEvent(
		GenWorld gw, Random rand, DecoCoords dpos, EventType event_type, String event_desc
	) {
		super(gw.world(), rand, null, dpos.x0(), dpos.z0(), event_type);
		this.gw = gw;
		this.event_desc = event_desc;
	}
}
