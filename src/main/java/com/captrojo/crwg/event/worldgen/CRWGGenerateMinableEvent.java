package com.captrojo.crwg.event.worldgen;

import java.util.Random;

import com.captrojo.crwg.world.biome.decoration.util.DecoCoords;

import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

import net.minecraftforge.event.terraingen.OreGenEvent;

public class CRWGGenerateMinableEvent extends OreGenEvent.GenerateMinable {
	public final String event_desc;

	public CRWGGenerateMinableEvent(
		final World world,
		final Random rand,
		final DecoCoords dpos,
		final WorldGenerator gen,
		final EventType event_type,
		final String event_desc
	) {
		super(world, rand, gen, dpos.get_x0(), dpos.get_z0(), event_type);
		this.event_desc = event_desc;
	}
}
