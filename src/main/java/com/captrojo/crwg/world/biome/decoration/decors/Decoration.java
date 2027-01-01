package com.captrojo.crwg.world.biome.decoration.decors;

import java.util.Random;

import com.captrojo.crwg.event.CRWGDecorateEvent;
import com.captrojo.crwg.event.CRWGGenerateMinableEvent;
import com.captrojo.crwg.util.func.TriArgFloatProvider;
import com.captrojo.crwg.util.func.TriArgIntProvider;
import com.captrojo.crwg.util.func.TriArgProvider;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.decoration.util.DecoCoords;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.placement.HeightProvider;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent.Decorate;
import net.minecraftforge.event.terraingen.OreGenEvent.GenerateMinable;

import cpw.mods.fml.common.eventhandler.Event;
import cpw.mods.fml.common.eventhandler.Event.Result;

public abstract class Decoration {
	public static interface DecoIntProvider extends TriArgIntProvider<GenWorld, Random, DecoCoords> {
		public static DecoIntProvider createDefaultIfNecessary(int i, DecoIntProvider p) {
			if (p != null) {
				return p;
			}
			return (GenWorld gw, Random rand, DecoCoords dpos) -> {
				return i;
			};
		}
	}

	public static interface DecoFloatProvider extends TriArgFloatProvider<GenWorld, Random, DecoCoords> {
		public static DecoFloatProvider createDefaultIfNecessary(float f, DecoFloatProvider p) {
			if (p != null) {
				return p;
			}
			return (GenWorld gw, Random rand, DecoCoords dpos) -> {
				return f;
			};
		}
	}

	public static interface FeatureProvider extends TriArgProvider<GenWorld, Random, BlockPos, Feature> {
	}

	public static Decoration newRandXZ(
		Decorate.EventType type,
		String desc,
		Decoration.FeatureProvider p_gen,
		int count,
		float chance,
		Decoration.DecoIntProvider p_count,
		Decoration.DecoFloatProvider p_chance
	) {
		p_count = Decoration.DecoIntProvider.createDefaultIfNecessary(count, p_count);
		p_chance = Decoration.DecoFloatProvider.createDefaultIfNecessary(chance, p_chance);
		return new RandXZDecoration(type, desc, p_gen, p_count, p_chance);
	}

	public static Decoration newRandXZGnd(
		Decorate.EventType type,
		String desc,
		Decoration.FeatureProvider p_gen,
		int count,
		float chance,
		Decoration.DecoIntProvider p_count,
		Decoration.DecoFloatProvider p_chance
	) {
		p_count = Decoration.DecoIntProvider.createDefaultIfNecessary(count, p_count);
		p_chance = Decoration.DecoFloatProvider.createDefaultIfNecessary(chance, p_chance);
		return new RandXZGndDecoration(type, desc, p_gen, p_count, p_chance);
	}

	public static Decoration newRandXZSeafloor(
		Decorate.EventType type,
		String desc,
		Decoration.FeatureProvider p_gen,
		int count,
		float chance,
		Decoration.DecoIntProvider p_count,
		Decoration.DecoFloatProvider p_chance
	) {
		p_count = Decoration.DecoIntProvider.createDefaultIfNecessary(count, p_count);
		p_chance = Decoration.DecoFloatProvider.createDefaultIfNecessary(chance, p_chance);
		return new RandXZSeafloorDecoration(type, desc, p_gen, p_count, p_chance);
	}

	public static Decoration newRandXYZ(
		Decorate.EventType type,
		String desc,
		Decoration.FeatureProvider p_gen,
		int count,
		float chance,
		Decoration.DecoIntProvider p_count,
		Decoration.DecoFloatProvider p_chance
	) {
		p_count = Decoration.DecoIntProvider.createDefaultIfNecessary(count, p_count);
		p_chance = Decoration.DecoFloatProvider.createDefaultIfNecessary(chance, p_chance);
		return new RandXYZDecoration(type, desc, p_gen, p_count, p_chance);
	}

	public static Decoration newOre(
		GenerateMinable.EventType type,
		String desc,
		Feature gen,
		HeightProvider height_prov,
		int count,
		float chance
	) {
		return newOre(type, desc, gen, height_prov, count, chance, null, null);
	}

	public static Decoration newOre(
		GenerateMinable.EventType type,
		String desc,
		Feature gen,
		HeightProvider height_prov,
		int count,
		float chance,
		Decoration.DecoIntProvider p_count,
		Decoration.DecoFloatProvider p_chance
	) {
		p_count = Decoration.DecoIntProvider.createDefaultIfNecessary(count, p_count);
		p_chance = Decoration.DecoFloatProvider.createDefaultIfNecessary(chance, p_chance);
		return new OreDecoration(type, desc, gen, height_prov, p_count, p_chance);
	}

	private final Enum<?> event_type;
	private final String event_desc;

	public Decoration(Enum<?> event_type, String event_desc) {
		this.event_type = event_type;
		this.event_desc = event_desc;
	}

	public abstract void decorate(GenWorld GenWorld, Random rand, DecoCoords dpos);

	/* A return value of `true` indiciates decoration can proceed */
	public boolean preDecoEvent(GenWorld gw, Random rand, DecoCoords dpos) {
		if (this.event_type instanceof Decorate.EventType) {
			Event event = new CRWGDecorateEvent(
				gw,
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
				gw,
				rand,
				dpos,
				(GenerateMinable.EventType) this.event_type,
				this.event_desc
			);
			MinecraftForge.ORE_GEN_BUS.post(event);
			return event.getResult() != Result.DENY;
		}
		return true;
	}
}
