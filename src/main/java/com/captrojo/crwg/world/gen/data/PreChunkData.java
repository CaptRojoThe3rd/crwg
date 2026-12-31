package com.captrojo.crwg.world.gen.data;

import com.falsepattern.endlessids.mixin.helpers.ChunkBiomeHook;

import com.captrojo.crwg.compat.ModList;
import com.captrojo.crwg.mixins.interfaces.ChunkCRWG;
import com.captrojo.crwg.util.YVals;
import com.captrojo.crwg.util.block.IBlockMeta;
import com.captrojo.crwg.world.biome.data.BiomeTypeCRWG;
import com.captrojo.crwg.world.biome.data.LandType;
import com.captrojo.crwg.world.biome.data.SoilType;
import com.captrojo.crwg.world.chunk.ChnkConst;
import com.captrojo.crwg.world.gen.noise.NoiseBuffer;

import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;

public final class PreChunkData {
	/* generation working data */
	private NoiseBuffer terrain_noise_buf;
	private NoiseBuffer pv_noise_buf;
	private float[] pv_noise_lerped;
	private NoiseBuffer subwoofer_noise_buf;
	private float[] subwoofer_noise_lerped;
	private double[] soil_lvl_arr;
	private LandType[] lt_4x_arr;

	private float[] lt_bh_tmp;
	private float[] lt_hv_tmp;
	private float[] lt_pf_tmp;
	private float[] lt_sf_tmp;

	private float[] lt_bh_lerped;
	private float[] lt_hv_lerped;
	private float[] lt_pf_lerped;
	private float[] lt_sf_lerped;

	/* data that actually ends up in the chunk */
	private Block[] block_arr;
	private int[] meta_arr;

	private BiomeGenBase[] biome_arr;
	private BiomeTypeCRWG[] biome_type_arr;
	private LandType[] land_type_arr;
	private SoilType[] soil_type_arr;

	private int[] species_arr;
	private int[] gnd_height_arr;

	public int gnd_height_avg;

	public PreChunkData() {
		this.terrain_noise_buf = new NoiseBuffer(5, 65, 5, 4, 8, 4);
		this.pv_noise_buf = new NoiseBuffer(5, 1, 5, 4, 1, 4);
		this.pv_noise_lerped = new float[256];
		this.subwoofer_noise_buf = new NoiseBuffer(5, 1, 5, 4, 1, 4);
		this.subwoofer_noise_lerped = new float[256];
		this.soil_lvl_arr = new double[256];
		this.lt_4x_arr = new LandType[11 * 11];

		this.lt_bh_tmp = new float[5 * 5];
		this.lt_hv_tmp = new float[5 * 5];
		this.lt_pf_tmp = new float[5 * 5];
		this.lt_sf_tmp = new float[5 * 5];
		
		this.lt_bh_lerped = new float[16 * 16];
		this.lt_hv_lerped = new float[16 * 16];
		this.lt_pf_lerped = new float[16 * 16];
		this.lt_sf_lerped = new float[16 * 16];

		this.block_arr = new Block[16 * 16 * 512];
		this.meta_arr = new int[16 * 16 * 512];

		this.biome_arr = new BiomeGenBase[256];
		this.biome_type_arr = new BiomeTypeCRWG[256];
		this.land_type_arr = new LandType[256];
		this.soil_type_arr = new SoilType[256];

		this.species_arr = new int[256];
		this.gnd_height_arr = new int[256];
	}

	public NoiseBuffer terrain_noise_buf() {
		return this.terrain_noise_buf;
	}

	public NoiseBuffer pv_noise_buf() {
		return this.pv_noise_buf;
	}

	public float[] pv_noise_lerped() {
		return this.pv_noise_lerped;
	}

	public NoiseBuffer subwoofer_noise_buf() {
		return this.subwoofer_noise_buf;
	}

	public float[] subwoofer_noise_lerped() {
		return this.subwoofer_noise_lerped;
	}

	public double[] soil_lvl_arr() {
		return this.soil_lvl_arr;
	}

	public LandType[] lt_4x_arr() {
		return this.lt_4x_arr;
	}

	public float[] lt_bh_tmp() {
		return this.lt_bh_tmp;
	}

	public float[] lt_hv_tmp() {
		return this.lt_hv_tmp;
	}

	public float[] lt_pf_tmp() {
		return this.lt_pf_tmp;
	}

	public float[] lt_sf_tmp() {
		return this.lt_sf_tmp;
	}

	public float[] lt_bh_lerped() {
		return this.lt_bh_lerped;
	}

	public float[] lt_hv_lerped() {
		return this.lt_hv_lerped;
	}

	public float[] lt_pf_lerped() {
		return this.lt_pf_lerped;
	}

	public float[] lt_sf_lerped() {
		return this.lt_sf_lerped;
	}

	public Block[] block_arr() {
		return this.block_arr;
	}

	public int[] meta_arr() {
		return this.meta_arr;
	}

	public void givePillarData(final GenPillarData data, final int x, final int z) {
		final int cx = x & 15;
		final int cz = z & 15;
		data.set(
			x, z, cx, cz,
			this.getGndHeight(cx, cz),
			this.getBiomeType(cx, cz),
			this.getSoilType(cx, cz),
			this.getSpecies(cx, cz),
			this.soil_lvl_arr[idx(cx, cz)]
		);
	}

	public void setBlock(final int x, final int y, final int z, final IBlockMeta block) {
		int idx = idx(x, y, z);
		this.block_arr[idx] = block.block();
		this.meta_arr[idx] = block.meta();
	}

	public void setBlock(final int x, final int y, final int z, final Block block) {
		this.block_arr[idx(x, y, z)] = block;
	}

	public Block getBlock(final int x, final int y, final int z) {
		return this.block_arr[idx(x, y, z)];
	}

	public void setMeta(final int x, final int y, final int z, final int meta) {
		this.meta_arr[idx(x, y, z)] = meta;
	}

	public int getMeta(final int x, final int y, final int z) {
		return this.meta_arr[idx(x, y, z)];
	}

	public BiomeGenBase getBiome(final int x, final int z) {
		return this.biome_arr[idx(x, z)];
	}

	public BiomeTypeCRWG getBiomeType(final int x, final int z) {
		return this.biome_type_arr[idx(x, z)];
	}

	public LandType getLandType(final int x, final int z) {
		return this.land_type_arr[idx(x, z)];
	}

	public SoilType getSoilType(final int x, final int z) {
		return this.soil_type_arr[idx(x, z)];
	}

	public void setSoilType(final int x, final int z, final SoilType type) {
		this.soil_type_arr[idx(x, z)] = type;
	}

	public int getSpecies(final int x, final int z) {
		return this.species_arr[idx(x, z)];
	}

	public void setGndHeight(final int x, final int z, final int height) {
		this.gnd_height_arr[idx(x, z)] = height;
	}

	public int getGndHeight(final int x, final int z) {
		return this.gnd_height_arr[idx(x, z)];
	}

	public void unpackLongArray(final long[] larr) {
		final LandType[] LT_ENUM = LandType.values();
		final BiomeTypeCRWG[] BT_ENUM = BiomeTypeCRWG.values();

		for (int i = 0; i < 256; i++) {
			long l = larr[i];

			int biome_id = (int) (l & 0xffff);
			this.biome_arr[i] = BiomeGenBase.getBiome(biome_id);

			int species = (int) l & 0xffff0000;
			this.species_arr[i] = species;

			int land_type_id = (int) (l >>> 32) & 0x3f;
			this.land_type_arr[i] = LT_ENUM[land_type_id];

			int biome_type_id = (int) (l >>> 38) & 0x3f;
			BiomeTypeCRWG biome_type = BT_ENUM[biome_type_id];
			this.biome_type_arr[i] = biome_type;
		}
	}

	public Chunk createChunk(final World world, final int chunk_x, final int chunk_z) {
		Chunk chunk = new Chunk(world, chunk_x, chunk_z);

		ExtendedBlockStorage[] ebs_arr = new ExtendedBlockStorage[32];
		for (int chunk_y = YVals.MIN_CHUNK_Y; chunk_y < YVals.MAX_CHUNK_Y; chunk_y++) {
			int chunk_h = chunk_y - YVals.MIN_CHUNK_Y;
			ebs_arr[chunk_h] = this.createEBS(chunk_y, chunk_h);
		}
		chunk.setStorageArrays(ebs_arr);

		short[] biome_id_arr = new short[256];
		for (int i = 0; i < 256; i++) {
			biome_id_arr[i] = (short) this.biome_arr[i].biomeID;
		}
		((ChunkBiomeHook) chunk).setBiomeShortArray(biome_id_arr);

		ChunkCRWG chunk_crwg = (ChunkCRWG) chunk;
		int[] surf_data_map_a = chunk_crwg.crwg$getSurfDataMapA();
		int[] gnd_height_map = chunk_crwg.crwg$getGndHeightMap();
		for (int i = 0; i < 256; i++) {
			int v = this.land_type_arr[i].ordinal();
			v |= (this.biome_type_arr[i].ordinal() << ChnkConst.SHIFT_BIOMETYPE);
			v |= (this.soil_type_arr[i].ordinal() << ChnkConst.SHIFT_SOILTYPE);
			v |= (((this.species_arr[i] >> 24) & 0xff) << ChnkConst.SHIFT_SUBSPECIES);
			surf_data_map_a[i] = v;
			gnd_height_map[i] = this.gnd_height_arr[i];
		}

		/* wait for the chunk to be represented with cubes if using Cubic Chunks */
		if (!ModList.CUBIC_CHUNKS.isLoaded()) {
			chunk.generateSkylightMap();
		}
		return chunk;
	}

	private ExtendedBlockStorage createEBS(final int chunk_y, final int chunk_h) {
		ExtendedBlockStorage ebs = new ExtendedBlockStorage(chunk_y << 4, true);

		int cy = chunk_h << 4;
		for (int x = 0; x < 16; x++) {
			for (int y = 0; y < 16; y++) {
				for (int z = 0; z < 16; z++) {
					ebs.func_150818_a(x, y, z, this.getBlock(x, cy + y, z));
					ebs.setExtBlockMetadata(x, y, z, this.getMeta(x, cy + y, z));
				}
			}
		}

		return ebs;
	}

	private static int idx(final int x, final int z) {
		return x | (z << 4);
	}

	private static int idx(final int x, final int y, final int z) {
		return x | (z << 4) | (y << 8);
	}
}
