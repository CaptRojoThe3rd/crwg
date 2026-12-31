package com.captrojo.crwg.world.gen;

import java.util.Random;

import com.github.bsideup.jabel.Desugar;

import com.captrojo.crwg.util.MathUtil;
import com.captrojo.crwg.util.cache.ArrayCaches;
import com.captrojo.crwg.world.biome.data.LandType;
import com.captrojo.crwg.world.customization.BiomeTypeMode;
import com.captrojo.crwg.world.customization.LandTypeMode;
import com.captrojo.crwg.world.customization.ModWorldCustomizationOptns;
import com.captrojo.crwg.world.gen.data.GConst;
import com.captrojo.crwg.world.gen.data.PreChunkData;
import com.captrojo.crwg.world.gen.layer.Layer;
import com.captrojo.crwg.world.gen.layer.LayerAddIsland;
import com.captrojo.crwg.world.gen.layer.LayerBiomeTypes;
import com.captrojo.crwg.world.gen.layer.LayerBiomes;
import com.captrojo.crwg.world.gen.layer.LayerConst;
import com.captrojo.crwg.world.gen.layer.LayerForcedIsland;
import com.captrojo.crwg.world.gen.layer.LayerFuzzyZoom;
import com.captrojo.crwg.world.gen.layer.LayerIgnoreInfect;
import com.captrojo.crwg.world.gen.layer.LayerInfect;
import com.captrojo.crwg.world.gen.layer.LayerIsland;
import com.captrojo.crwg.world.gen.layer.LayerIslandOceans;
import com.captrojo.crwg.world.gen.layer.LayerLakes;
import com.captrojo.crwg.world.gen.layer.LayerLandType;
import com.captrojo.crwg.world.gen.layer.LayerNarrowRivers;
import com.captrojo.crwg.world.gen.layer.LayerRaiseAlways;
import com.captrojo.crwg.world.gen.layer.LayerRaiseAlwaysKindaStrict;
import com.captrojo.crwg.world.gen.layer.LayerRaiseGenerously;
import com.captrojo.crwg.world.gen.layer.LayerRaiseMulti;
import com.captrojo.crwg.world.gen.layer.LayerRaiseMultiButFirstAllowsOceans;
import com.captrojo.crwg.world.gen.layer.LayerRaiseStrict;
import com.captrojo.crwg.world.gen.layer.LayerRandUnbounded;
import com.captrojo.crwg.world.gen.layer.LayerRareIsland;
import com.captrojo.crwg.world.gen.layer.LayerRemoveTooMuchOcean;
import com.captrojo.crwg.world.gen.layer.LayerRiver;
import com.captrojo.crwg.world.gen.layer.LayerRiverMix;
import com.captrojo.crwg.world.gen.layer.LayerShores;
import com.captrojo.crwg.world.gen.layer.LayerSmoothI;
import com.captrojo.crwg.world.gen.layer.LayerSmoothL;
import com.captrojo.crwg.world.gen.layer.LayerTuneUp;
import com.captrojo.crwg.world.gen.layer.LayerWetlands;
import com.captrojo.crwg.world.gen.layer.LayerZoomI;
import com.captrojo.crwg.world.gen.layer.LayerZoomL;
import com.captrojo.crwg.world.gen.noise.LegacyOctaveNoise;
import com.captrojo.crwg.world.gen.noise.Noise;
import com.captrojo.crwg.world.gen.noise.OctaveNoise;

import net.minecraft.world.gen.NoiseGeneratorPerlin;

@Desugar
public final record GenObjects(
	/* 3D noise for terrain shape */
	Noise terrain_noise,
	/* 2D noise for making better mountains */
	Noise pv_noise,
	/* 2D noise for making large, smoother hills */
	Noise subwoofer_noise,

	LegacyOctaveNoise temperature_noise,
	LegacyOctaveNoise rainfall_noise,
	LegacyOctaveNoise awesomeness_noise,

	/* we love that NoiseGeneratorPerlin is actually fractal simplex noise.
	 * good job, Forge
	 */
	NoiseGeneratorPerlin noise_soil_bumpiness,

	ArrayCaches caches,
	Layer<long[], ?> layer_biomes,
	Layer<int[], ?> layer_landtype_4x
) {
	public void generate(final PreChunkData data, final int chunk_x, final int chunk_z) {
		final int cx0 = chunk_x << 4;
		final int cz0 = chunk_z << 4;
		this.caches.resetCaches();

		data.terrain_noise_buf().setPosAndClear(cx0, cz0);
		this.terrain_noise.addToBuf(data.terrain_noise_buf(), 0.12, 0.12, 0.12, 1.0F);

		data.pv_noise_buf().setPosAndClear(cx0, cz0);
		this.pv_noise.addToBuf(data.pv_noise_buf(), 0.05, 0.05, 0.05, 0.5F);
		float[] pv_arr = data.pv_noise_buf().array();
		
		data.subwoofer_noise_buf().setPosAndClear(cx0, cz0);
		this.subwoofer_noise.addToBuf(data.subwoofer_noise_buf(), 0.0125, 0.0125, 0.0125, 1.0F);
		float[] subwoofer_arr = data.subwoofer_noise_buf().array();
		
		for (int i = 0; i < 25; i++) {
			pv_arr[i] = 1.0F - Math.abs(pv_arr[i]);
			subwoofer_arr[i] = Math.abs(subwoofer_arr[i]);
		}

		float[] pv_lerped = data.pv_noise_lerped();
		float[] subwoofer_lerped = data.subwoofer_noise_lerped();
		for (int ax = 0; ax < 4; ax++) {
			for (int az = 0; az < 4; az++) {
				int i = ax + az * 5;
				float p00 = pv_arr[i];
				float p10 = pv_arr[i + 1];
				float p01 = pv_arr[i + 5];
				float p11 = pv_arr[i + 6];
				float s00 = subwoofer_arr[i];
				float s10 = subwoofer_arr[i + 1];
				float s01 = subwoofer_arr[i + 5];
				float s11 = subwoofer_arr[i + 6];
				for (int bx = 0; bx < 4; bx++) {
					float pz0 = MathUtil.lerp_i4(bx, p00, p10);
					float pz1 = MathUtil.lerp_i4(bx, p01, p11);
					float sz0 = MathUtil.lerp_i4(bx, s00, s10);
					float sz1 = MathUtil.lerp_i4(bx, s01, s11);
					for (int bz = 0; bz < 4; bz++) {
						int j = bx | (ax << 2) | (bz << 4) | (az << 6);
						pv_lerped[j] = MathUtil.lerp_i4(bz, pz0, pz1);
						subwoofer_lerped[j] = MathUtil.lerp_i4(bz, sz0, sz1);
					}
				}
			}
		}

		long[] l_arr = this.layer_biomes.generate(cx0, cz0, 16, 16);
		data.unpackLongArray(l_arr);

		int[] lt4x = this.layer_landtype_4x.generate((chunk_x << 2) - 3, (chunk_z << 2) - 3, 11, 11);
		for (int i = 0; i < 121; i++) {
			data.lt_4x_arr()[i] = LandType.values()[lt4x[i]];
		}

		this.noise_soil_bumpiness.func_151599_a(
			data.soil_lvl_arr(),
			(double) cx0, (double) cz0,
			16, 16,
			0.0625, 0.0625,
			1.0
		);
	}

	public static GenObjects create(final long world_seed, final ModWorldCustomizationOptns optns) {
		Random rand = new Random(world_seed);

		LegacyOctaveNoise temperature = new LegacyOctaveNoise(4, true, rand);
		LegacyOctaveNoise rainfall = new LegacyOctaveNoise(4, true, rand);
		LegacyOctaveNoise awesomeness = new LegacyOctaveNoise(4, true, rand);

		ArrayCaches caches = new ArrayCaches();
		CreatedLayers layers = createGenLayers(
			world_seed, optns, caches, temperature, rainfall, awesomeness
		);

		return new GenObjects(
			new OctaveNoise(rand, 4),
			new OctaveNoise(rand, 2),
			new OctaveNoise(rand, 3),

			temperature,
			rainfall,
			awesomeness,

			new NoiseGeneratorPerlin(rand, 4),

			caches,
			layers.biomes,
			layers.land_type_4x
		);
	}

	private static CreatedLayers createGenLayers(
		final long world_seed,
		final ModWorldCustomizationOptns optns,
		final ArrayCaches caches,
		final LegacyOctaveNoise temperature_noise,
		final LegacyOctaveNoise rainfall_noise,
		final LegacyOctaveNoise awesomeness_noise
	) {
		Layer<long[], ?> layer_biomes = null;
		Layer<int[], ?> layer_landtype_4x = null;

		Layer<int[], ?> layer1, layer2, layer3;

		if (optns.land_mode == LandTypeMode.SINGLE) {
			layer1 = new LayerConst(caches, optns.land_type.ordinal());
		} else {
			if (optns.land_mode == LandTypeMode.NORMAL) {
				/* Continents */
				layer1 = new LayerIsland(caches, 100L);
				layer1 = new LayerFuzzyZoom(caches, 110L, layer1);
				layer1 = new LayerZoomI(caches, 120L, layer1);
				layer1 = new LayerAddIsland(caches, 130L, layer1);
				layer1 = new LayerSmoothI(caches, 140L, layer1);
				layer1 = new LayerZoomI(caches, 150L, layer1);
				layer1 = new LayerSmoothI(caches, 160L, layer1);

				/* Land type */
				layer1 = new LayerLandType(caches, 200L, layer1);
				layer1 = new LayerRaiseMultiButFirstAllowsOceans(
					caches, 210L, layer1,
					new int[] {GConst.LOWLANDS, GConst.SHALLOWOCEAN},
					new int[] {GConst.HILLS, GConst.OCEAN},
					new int[] {4, 1},
					new int[] {5, 1}
				);
				layer1 = new LayerZoomI(caches, 220L, layer1);
				layer1 = new LayerRaiseMultiButFirstAllowsOceans(
					caches, 230L, layer1,
					new int[] {GConst.HILLS, GConst.OCEAN},
					new int[] {GConst.HIGHLANDS, GConst.DEEPOCEAN},
					new int[] {4, 1},
					new int[] {5, 1}
				);
				layer1 = new LayerRareIsland(caches, 190L, layer1, 40);
			} else {
				layer1 = new LayerConst(caches, GConst.DEEPOCEAN);
				layer1 = new LayerForcedIsland(caches, layer1);
				layer1 = new LayerRareIsland(caches, 190L, layer1, 20);
			}

			layer1 = new LayerZoomI(caches, 240L, layer1);
			layer1 = new LayerIslandOceans(caches, layer1, GConst.DEEPOCEAN, GConst.OCEAN);
			layer1 = new LayerRaiseMulti(
				caches, 250L, layer1,
				new int[] {GConst.HIGHLANDS, GConst.ISLAND, GConst.MUSHROOM_ISLAND},
				new int[] {GConst.FOOTHILLS, GConst.ISLAND_HILLS, GConst.MUSHROOM_ISLAND_HILLS},
				new int[] {4, 4, 4},
				new int[] {5, 5, 5}
			);
			layer1 = new LayerRaiseGenerously(
				caches, 255L, layer1, GConst.HIGHLANDS, GConst.PLATEAUS, 1, 30
			);

			layer1 = new LayerLakes(caches, 370L, layer1);
			layer1 = new LayerInfect(caches, 375L, layer1, GConst.LAKES, 2, 3);

			layer1 = new LayerWetlands(caches, 1100L, layer1);
			layer1 = new LayerIgnoreInfect(caches, 1110L, layer1, GConst.WETLANDS, 2, 3, GConst.LAKES);

			layer1 = new LayerFuzzyZoom(caches, 260L, layer1);
			layer1 = new LayerIslandOceans(caches, layer1, GConst.OCEAN, GConst.SHALLOWOCEAN);
			layer1 = new LayerZoomI(caches, 270L, layer1);
			layer1 = new LayerSmoothI(caches, 280L, layer1);

			layer1 = new LayerRaiseAlways(caches, layer1, GConst.FOOTHILLS, GConst.MOUNTAINS);
			layer1 = new LayerRaiseAlwaysKindaStrict(caches, layer1, GConst.MOUNTAINS, GConst.TALL_MOUNTAINS);

			/* Beaches */
			layer1 = new LayerShores(caches, layer1);

			/* Rivers */
			layer2 = new LayerIsland(caches, 400L);
			layer2 = new LayerZoomI(caches, 410L, layer2);
			layer2 = new LayerAddIsland(caches, 420L, layer2);
			layer2 = new LayerFuzzyZoom(caches, 430L, layer2);
			layer2 = new LayerRemoveTooMuchOcean(caches, 440L, layer2);
			layer2 = new LayerZoomI(caches, 450L, layer2);
			layer2 = new LayerFuzzyZoom(caches, 451L, layer2);
			layer2 = new LayerZoomI(caches, 452L, layer2);
			layer2 = new LayerZoomI(caches, 453L, layer2);
			layer2 = new LayerSmoothI(caches, 480L, layer2);
			layer2 = new LayerRiver(caches, layer2);
			layer1 = new LayerRiverMix(caches, layer1, layer2);

			layer1 = new LayerTuneUp(caches, layer1);
			layer1 = new LayerZoomI(caches, 310L, layer1);
			layer1 = new LayerNarrowRivers(caches, layer1);

			layer1 = new LayerRaiseStrict(caches, 350L, layer1, GConst.HILLS, GConst.HILL_BUMP, 1, 75);
		}

		layer_landtype_4x = layer1;
		layer_landtype_4x = new LayerZoomI(caches, 600L, layer_landtype_4x);
		layer_landtype_4x = new LayerZoomI(caches, 610L, layer_landtype_4x);

		/* Biome types */
		if (optns.biome_mode == BiomeTypeMode.NORMAL) {
			layer2 = new LayerBiomeTypes(caches, temperature_noise, rainfall_noise, awesomeness_noise);
			layer2 = new LayerZoomI(caches, 1010L, layer2);
			layer2 = new LayerZoomI(caches, 1011L, layer2);
		} else {
			layer2 = new LayerConst(caches, optns.biome_type.ordinal());
		}

		/* Species */
		layer3 = new LayerRandUnbounded(caches, 800L);
		layer3 = new LayerZoomI(caches, 810L, layer3);
		layer3 = new LayerZoomI(caches, 811L, layer3);
		layer3 = new LayerZoomI(caches, 812L, layer3);
		layer3 = new LayerZoomI(caches, 813L, layer3);
		layer3 = new LayerSmoothI(caches, 840L, layer3);

		/* Biomes */
		layer_biomes = new LayerBiomes(caches, layer1, layer2, layer3);
		layer_biomes = new LayerZoomL(caches, 600L, layer_biomes);
		layer_biomes = new LayerZoomL(caches, 610L, layer_biomes);
		layer_biomes = new LayerSmoothL(caches, 611L, layer_biomes);
		layer_biomes = new LayerZoomL(caches, 620L, layer_biomes);
		layer_biomes = new LayerZoomL(caches, 630L, layer_biomes);
		layer_biomes = new LayerSmoothL(caches, 631L, layer_biomes);

		layer_biomes.setWorldSeed(world_seed);
		layer_landtype_4x.setWorldSeed(world_seed);

		return new CreatedLayers(layer_biomes, layer_landtype_4x);
	}

	@Desugar
	private static final record CreatedLayers(
		Layer<long[], ?> biomes,
		Layer<int[], ?> land_type_4x
	) {
	}
}
