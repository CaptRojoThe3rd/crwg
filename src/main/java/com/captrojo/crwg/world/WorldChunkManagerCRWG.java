package com.captrojo.crwg.world;

import java.util.List;
import java.util.Random;

import com.captrojo.crwg.world.customization.ModWorldCustomizationOptns;
import com.captrojo.crwg.world.gen.GenObjects;

import net.minecraft.world.ChunkPosition;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.WorldChunkManager;

public class WorldChunkManagerCRWG extends WorldChunkManager {
	public static double temp_scale;
	public static double temp_scale_64;

	public static double rain_scale;
	public static double rain_scale_64;

	public static double awesome_scale;
	public static double awesome_scale_64;

	static {
		temp_scale = 1.0 / 640.0;
		temp_scale_64 = temp_scale * 64.0;

		rain_scale = 1.0 / 640.0;
		rain_scale_64 = rain_scale * 64.0;

		awesome_scale = 1.0 / 1280.0;
		awesome_scale_64 = awesome_scale * 64.0;
	}

	private ModWorldCustomizationOptns optns;
	private GenObjects gen_objs;

	public ModWorldCustomizationOptns optns() {
		return this.optns;
	}

	public GenObjects gen_objs() {
		return this.gen_objs;
	}

	public void init(final World world, final ModWorldCustomizationOptns optns) {
		this.optns = optns;
		this.gen_objs = GenObjects.create(world.getSeed(), optns);
	}

	@Override
	public float[] getRainfall(float[] array, final int ax, final int az, final int aw, final int ah) {
		int size = aw * ah;
		if (array == null || array.length < size) {
			array = new float[size];
		}

		double[] r_arr = new double[size];
		r_arr = this.gen_objs.rainfall_noise().calcArray(r_arr, ax, az, aw, ah, rain_scale, rain_scale);

		for (int i = 0; i < size; i++) {
			double t = r_arr[i];
			t = ((6 * t - 15) * t + 10) * t * t * t;
			array[i] = (float) t;
		}

		return array;
	}

	@Override
	public BiomeGenBase[] getBiomeGenAt(
		BiomeGenBase[] array, final int ax, final int az, final int aw, final int ah, final boolean use_cache
	) {
		if (array == null || array.length < aw * ah) {
			array = new BiomeGenBase[aw * ah];
		}

		if (use_cache && aw == 16 && ah == 16 && (ax & 15) == 0 && (az & 15) == 0) {
			BiomeGenBase[] array2 = this.biomeCache.getCachedBiomes(ax, az);
			System.arraycopy(array2, 0, array, 0, aw * ah);
			return array;
		} else {
			this.gen_objs.caches().resetCaches();
			long[] abiome_long = this.gen_objs.layer_biomes().generate(ax, az, aw, ah);

			for (int xz = 0; xz < aw * ah; xz++) {
				array[xz] = BiomeGenBase.getBiome((int) abiome_long[xz] & 0xffff);
			}

			return array;
		}
	}

	@Override
	public boolean areBiomesViable(
		final int x, final int z, final int size, final List<BiomeGenBase> biome_list
	) {
		int ax = x - size;
		int az = z - size;
		int ax2 = x + size;
		int az2 = z + size;
		int aw = ax2 - ax + 1;
		int ah = az2 - az + 1;
		this.gen_objs.caches().resetCaches();
		long[] abiome_long = this.gen_objs.layer_biomes().generate(ax, az, aw, ah);

		for (int xz = 0; xz < aw * ah; xz++) {
			BiomeGenBase biome = BiomeGenBase.getBiome((int) abiome_long[xz] & 0xffff);

			if (!biome_list.contains(biome)) {
				return false;
			}
		}
		return true;
	}

	@Override
	public ChunkPosition findBiomePosition(
		final int x, final int z, final int size, final List<BiomeGenBase> biome_list, final Random rand
	) {
		int ax = x - size;
		int az = z - size;
		int ax2 = x + size;
		int az2 = z + size;
		int aw = ax2 - ax + 1;
		int ah = az2 - az + 1;
		this.gen_objs.caches().resetCaches();
		long[] abiome_long = this.gen_objs.layer_biomes().generate(ax, az, aw, ah);

		ChunkPosition chunk_pos = null;
		int i = 0;

		for (int xz = 0; xz < aw * ah; xz++) {
			int x1 = ax + xz % aw;
			int z1 = az + xz / aw;
			BiomeGenBase biome = BiomeGenBase.getBiome((int) abiome_long[xz] & 0xffff);
			if (biome_list.contains(biome) && (chunk_pos == null || rand.nextInt(i + 1) == 0)) {
				chunk_pos = new ChunkPosition(x1, 0, z1);
				i++;
			}
		}

		return chunk_pos;
	}
}
