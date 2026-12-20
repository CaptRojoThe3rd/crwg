package com.captrojo.crwg.world.gen.data;

import com.captrojo.crwg.mixins.interfaces.ChunkCRWG;
import com.captrojo.crwg.world.biome.data.BiomeTypeCRWG;
import com.captrojo.crwg.world.biome.data.LandType;
import com.captrojo.crwg.world.chunk.ChnkConst;

import net.minecraft.block.Block;
import net.minecraft.world.biome.BiomeGenBase;

public class GenArrays {
	private int asize = 0;
	private GenVals gen_vals = new GenVals();

	/* block state */
	public Block[] ablock;
	public short[] ameta;

	/* biomes & climate data */
	public int[] biome_id_array;
	public BiomeGenBase[] biome_array;

	public int[] biome_type_id_array;
	public BiomeTypeCRWG[] biome_type_array;

	public int[] species_array;

	public int[] s_temperatures;
	public int[] s_rainfalls;

	/* other data */
	public int[] land_type_id_array;
	public LandType[] land_type_array;
	public LandType[] land_type_4x_array;

	public double[] soil_bumpiness_noise;
	public int[] gnd_height_map;
	public int gnd_height_avg;

	public float[] lt_base_height_tmp_s = new float[5 * 5];
	public float[] lt_height_var_tmp_s = new float[5 * 5];

	public void initCertainArraysIfNecessary(final int asize) {
		if (this.asize >= asize) {
			return;
		}
		this.asize = asize;

		this.biome_id_array = new int[asize];
		this.biome_array = new BiomeGenBase[asize];
		this.biome_type_id_array = new int[asize];
		this.biome_type_array = new BiomeTypeCRWG[asize];
		this.species_array = new int[asize];
		this.s_temperatures = new int[asize];
		this.s_rainfalls = new int[asize];
		this.land_type_id_array = new int[asize];
		this.land_type_array = new LandType[asize];
		this.gnd_height_map = new int[asize];
		
		this.land_type_4x_array = new LandType[11 * 11];
	}

	public GenVals getVals(final int idx) {
		this.gen_vals.species = this.species_array[idx];
		this.gen_vals.s_temp = this.s_temperatures[idx];
		this.gen_vals.s_rain = this.s_rainfalls[idx];
		this.gen_vals.soil_bumpiness_noise = this.soil_bumpiness_noise[idx];
		this.gen_vals.gnd_height = this.gnd_height_map[idx];
		return this.gen_vals;
	}

	public void addDataToChunk(final ChunkCRWG chunk) {
		int[] surf_data_map_a = chunk.crwg$getSurfDataMapA();
		int[] gnd_height_map = chunk.crwg$getGndHeightMap();
		for (int i = 0; i < 256; i++) {
			int v = this.land_type_id_array[i];
			v |= (this.biome_type_id_array[i] << ChnkConst.SHIFT_BIOMETYPE);

			v |= (((this.species_array[i] >> 24) & 0xff) << ChnkConst.SHIFT_SUBSPECIES);

			surf_data_map_a[i] = v;
			gnd_height_map[i] = this.gnd_height_map[i];
		}
	}
}
