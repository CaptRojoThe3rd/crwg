package com.captrojo.crwg.world.gen.layer;

import com.captrojo.crwg.util.cache.ArrayCaches;
import com.captrojo.crwg.world.biome.BiomeCRWGBase;
import com.captrojo.crwg.world.biome.ModBiomes;
import com.captrojo.crwg.world.biome.data.BiomeTypeCRWG;
import com.captrojo.crwg.world.biome.data.LandType;
import com.captrojo.crwg.world.gen.data.GConst;

import net.minecraft.world.biome.BiomeGenBase;

public final class LayerBiomes extends Layer<long[], int[]> {
	public static BiomeCRWGBase[][] ocean_biomes;
	public static BiomeCRWGBase[][] beach_biomes;

	private final Layer<int[], ?> biome_type;
	private final Layer<int[], ?> species;

	public LayerBiomes(
		final ArrayCaches caches,
		final Layer<int[], ?> land_type,
		final Layer<int[], ?> biome_type,
		final Layer<int[], ?> species
	) {
		super(caches, land_type);
		this.biome_type = biome_type;
		this.species = species;
	}

	public int[] getJustBiomes(final int ax, final int ay, final int aw, final int ah) {
		long[] arr = this.generate(ax, ay, aw, ah);
		int asize = aw * ah;
		int[] arr2 = this.getIntArray(asize);
		for (int i = 0; i < asize; i++) {
			arr2[i] = (int) (arr[i] & 0xffff);
		}
		return arr2;
	}

	@Override
	public long[] generate(final int ax, final int ay, final int aw, final int ah) {
		int[] lt_arr = this.parent.generate(ax, ay, aw, ah);
		int[] bt_arr = this.biome_type.generate(ax, ay, aw, ah);
		int[] sp_arr = this.species.generate(ax, ay, aw, ah);

		final int asize = aw * ah;
		long[] n_arr = this.getLongArray(asize);

		final LandType[] LT_ENUM = LandType.values();
		final BiomeTypeCRWG[] BT_ENUM = BiomeTypeCRWG.values();

		for (int i = 0; i < asize; i++) {
			int species = sp_arr[i];
			int biome_type_id = bt_arr[i];
			BiomeTypeCRWG biome_type = BT_ENUM[biome_type_id];
			int land_type = lt_arr[i];

			BiomeGenBase biome;

			switch (LT_ENUM[land_type]) {
			case RIVER:
				if (biome_type.s_temp == GConst.HOT && biome_type.s_rain == GConst.WET) {
					biome = ModBiomes.river_swampy;
				} else if (biome_type.s_temp == GConst.FROZEN) {
					biome = ModBiomes.river_frozen;
				} else {
					biome = ModBiomes.river;
				}
				break;

			case SHALLOW_OCEAN:
			case OCEAN:
			case DEEP_OCEAN:
				biome = ocean_biomes[biome_type.s_temp][biome_type.s_rain];
				break;

			case BEACH:
				if (biome_type.s_awesome == GConst.MUSHROOM) {
					biome = ModBiomes.mushroom_shore;
				} else {
					biome = beach_biomes[biome_type.s_temp][biome_type.s_rain];
				}
				break;
			
			case BEACH_CLIFFS:
				if (biome_type.s_rain == GConst.WET && biome_type.s_temp >= GConst.WARM) {
					biome = biome_type.getBiome(LT_ENUM[land_type], species & 0xffff);
				} else if (biome_type.s_temp == GConst.FROZEN) {
					biome = ModBiomes.beach_frozen;
				} else {
					biome = ModBiomes.beach_stone;
				}
				break;

			case LAKE:
				if (biome_type.s_temp == GConst.FROZEN) {
					biome = ModBiomes.lake_frozen;
				} else {
					biome = ModBiomes.lake;
				}
				break;

			case WETLANDS:
				int s;
				switch (biome_type.wetland_type) {
				case OASIS:
					biome = ModBiomes.oasis;
					break;
				default:
				case SWAMP:
					s = (species >>> 20) % 3;
					if (s == 2) {
						biome = ModBiomes.cypress_swamp;
					} else {
						biome = ModBiomes.dark_swamp;
					}
					break;
				case MARSH:
					s = (species >>> 20) & 1;
					if (s == 0) {
						biome = ModBiomes.marsh_green;
					} else {
						biome = ModBiomes.marsh_yellow;
					}
					break;
				case BOG:
					s = (species >>> 20) & 1;
					if (s == 0) {
						biome = ModBiomes.bog_green;
					} else {
						biome = ModBiomes.bog_yellow;
					}
					break;
				case FEN:
					s = (species >>> 20) & 1;
					if (s == 0) {
						biome = ModBiomes.fen_green;
					} else {
						biome = ModBiomes.fen_yellow;
					}
					break;
				}
				break;

			case MUSHROOM_ISLAND:
			case MUSHROOM_ISLAND_HILLS:
				if (biome_type.s_temp == GConst.FROZEN) {
					biome_type = BiomeTypeCRWG.MUSHROOM_TUNDRA;
				} else if (biome_type.s_temp == GConst.HOT && biome_type.s_rain == GConst.DRY) {
					biome_type = BiomeTypeCRWG.MUSHROOM_DESERT;
				} else if (biome_type.s_rain == GConst.WET) {
					biome_type = BiomeTypeCRWG.MUSHROOM_FOREST;
				} else {
					biome_type = BiomeTypeCRWG.MUSHROOM_FIELD;
				}
				biome_type_id = biome_type.ordinal();
				/* fallthrough */

			default:
				biome = biome_type.getBiome(LT_ENUM[land_type], species & 0xffff);
				break;
			}

			n_arr[i] = (long) biome.biomeID;
			n_arr[i] |= ((long) species) & 0xffff0000L;
			n_arr[i] |= ((long) land_type) << 32;
			n_arr[i] |= ((long) biome_type_id) << 38;
		}

		return n_arr;
	}

	@Override
	public void setWorldSeed(final long seed) {
		super.setWorldSeed(seed);
		this.biome_type.setWorldSeed(seed);
		this.species.setWorldSeed(seed);
	}
}
