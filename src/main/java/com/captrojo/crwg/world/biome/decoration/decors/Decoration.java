package com.captrojo.crwg.world.biome.decoration.decors;

import java.util.Random;

import com.captrojo.crwg.event.worldgen.CRWGDecorateEvent;
import com.captrojo.crwg.event.worldgen.CRWGGenerateMinableEvent;
import com.captrojo.crwg.util.func.TriArgFloatProvider;
import com.captrojo.crwg.util.func.TriArgIntProvider;
import com.captrojo.crwg.util.func.TriArgProvider;
import com.captrojo.crwg.world.biome.decoration.util.DecoCoords;
import com.captrojo.crwg.world.gen.placement.HeightProvider;

import com.gtnewhorizon.gtnhlib.blockpos.BlockPos;

import cpw.mods.fml.common.eventhandler.Event;
import cpw.mods.fml.common.eventhandler.Event.Result;

import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent.Decorate;
import net.minecraftforge.event.terraingen.OreGenEvent.GenerateMinable;

public abstract class Decoration {
	@SuppressWarnings("unchecked")
	public static Decoration newRandXZ(
		final Decorate.EventType type,
		final String desc,
		final TriArgProvider<World, Random, BlockPos, WorldGenerator> p_gen,
		final int count,
		final float chance,
		TriArgIntProvider<World, Random, DecoCoords> p_count,
		TriArgFloatProvider<World, Random, DecoCoords> p_chance
	) {
		p_count = TriArgIntProvider.createDefaultIfNecessary(count, p_count);
		p_chance = TriArgFloatProvider.createDefaultIfNecessary(chance, p_chance);
		return new RandXZDecoration(type, desc, p_gen, p_count, p_chance);
	}

	@SuppressWarnings("unchecked")
	public static Decoration newRandXZGnd(
		final Decorate.EventType type,
		final String desc,
		final TriArgProvider<World, Random, BlockPos, WorldGenerator> p_gen,
		final int count,
		final float chance,
		TriArgIntProvider<World, Random, DecoCoords> p_count,
		TriArgFloatProvider<World, Random, DecoCoords> p_chance
	) {
		p_count = TriArgIntProvider.createDefaultIfNecessary(count, p_count);
		p_chance = TriArgFloatProvider.createDefaultIfNecessary(chance, p_chance);
		return new RandXZGndDecoration(type, desc, p_gen, p_count, p_chance);
	}

	@SuppressWarnings("unchecked")
	public static Decoration newRandXZSeafloor(
		final Decorate.EventType type,
		final String desc,
		final TriArgProvider<World, Random, BlockPos, WorldGenerator> p_gen,
		final int count,
		final float chance,
		TriArgIntProvider<World, Random, DecoCoords> p_count,
		TriArgFloatProvider<World, Random, DecoCoords> p_chance
	) {
		p_count = TriArgIntProvider.createDefaultIfNecessary(count, p_count);
		p_chance = TriArgFloatProvider.createDefaultIfNecessary(chance, p_chance);
		return new RandXZSeafloorDecoration(type, desc, p_gen, p_count, p_chance);
	}

	@SuppressWarnings("unchecked")
	public static Decoration newRandXYZ(
		final Decorate.EventType type,
		final String desc,
		final TriArgProvider<World, Random, BlockPos, WorldGenerator> p_gen,
		final int count,
		final float chance,
		TriArgIntProvider<World, Random, DecoCoords> p_count,
		TriArgFloatProvider<World, Random, DecoCoords> p_chance
	) {
		p_count = TriArgIntProvider.createDefaultIfNecessary(count, p_count);
		p_chance = TriArgFloatProvider.createDefaultIfNecessary(chance, p_chance);
		return new RandXYZDecoration(type, desc, p_gen, p_count, p_chance);
	}

	public static Decoration newOre(
		final GenerateMinable.EventType type,
		final String desc,
		final WorldGenerator gen,
		final HeightProvider height_prov,
		final int count,
		final float chance
	) {
		return newOre(type, desc, gen, height_prov, count, chance, null, null);
	}

	@SuppressWarnings("unchecked")
	public static Decoration newOre(
		final GenerateMinable.EventType type,
		final String desc,
		final WorldGenerator gen,
		final HeightProvider height_prov,
		final int count,
		final float chance,
		TriArgIntProvider<World, Random, DecoCoords> p_count,
		TriArgFloatProvider<World, Random, DecoCoords> p_chance
	) {
		p_count = TriArgIntProvider.createDefaultIfNecessary(count, p_count);
		p_chance = TriArgFloatProvider.createDefaultIfNecessary(chance, p_chance);
		return new OreDecoration(type, desc, gen, height_prov, p_count, p_chance);
	}

	private final Enum<?> event_type;
	private final String event_desc;

	public Decoration(final Enum<?> event_type, final String event_desc) {
		this.event_type = event_type;
		this.event_desc = event_desc;
	}

	public abstract void decorate(World world, Random rand, DecoCoords dpos);

	protected WorldGenerator getConstantGenerator() {
		throw new UnsupportedOperationException();
	}

	/* A return value of `true` indiciates decoration can proceed */
	public boolean preDecoEvent(final World world, final Random rand, final DecoCoords dpos) {
		if (this.event_type instanceof Decorate.EventType) {
			Event event = new CRWGDecorateEvent(
				world,
				rand,
				dpos,
				(Decorate.EventType) this.event_type,
				this.event_desc
			);
			MinecraftForge.TERRAIN_GEN_BUS.post(event);
			return event.getResult() != Result.DENY;
		}
		if (this.event_type instanceof GenerateMinable.EventType) {
			Event event = new CRWGGenerateMinableEvent(
				world,
				rand,
				dpos,
				this.getConstantGenerator(),
				(GenerateMinable.EventType) this.event_type,
				this.event_desc
			);
			MinecraftForge.ORE_GEN_BUS.post(event);
			return event.getResult() != Result.DENY;
		}
		return true;
	}
}
