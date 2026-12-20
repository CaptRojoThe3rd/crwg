package com.captrojo.crwg.world.gen.data;

import com.captrojo.crwg.world.biome.data.BiomeTypeCRWG;
import com.captrojo.crwg.world.biome.data.SoilType;

public final class GenPillarData {
	private int x;
	private int z;
	private int cx;
	private int cz;
	private int gnd_height;
	private BiomeTypeCRWG biome_type;
	private SoilType soil_type;
	private int species;
	private double soil_lvl;

	public void set(
		final int x, final int z,
		final int cx, final int cz,
		final int gnd,
		final BiomeTypeCRWG bt,
		final SoilType st,
		final int species,
		final double soil_lvl
	) {
		this.x = x;
		this.z = z;
		this.cx = cx;
		this.cz = cz;
		this.gnd_height = gnd;
		this.biome_type = bt;
		this.soil_type = st;
		this.species = species;
		this.soil_lvl = soil_lvl;
	}

	public int x() {
		return this.x;
	}

	public int z() {
		return this.z;
	}

	public int cx() {
		return this.cx;
	}

	public int cz() {
		return this.cz;
	}

	public int gnd_height() {
		return this.gnd_height;
	}

	public BiomeTypeCRWG biome_type() {
		return this.biome_type;
	}

	public SoilType soil_type() {
		return this.soil_type;
	}

	public int species() {
		return this.species;
	}

	public double soil_lvl() {
		return this.soil_lvl;
	}
}
