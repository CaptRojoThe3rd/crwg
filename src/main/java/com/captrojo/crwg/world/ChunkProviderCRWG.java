package com.captrojo.crwg.world;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import com.captrojo.crwg.block.BlockSnowedPlant;
import com.captrojo.crwg.util.MathUtil;
import com.captrojo.crwg.util.WorldUtil;
import com.captrojo.crwg.util.YVals;
import com.captrojo.crwg.world.biome.CRWGBiome;
import com.captrojo.crwg.world.biome.ModBiomes;
import com.captrojo.crwg.world.biome.data.BiomeTypeCRWG;
import com.captrojo.crwg.world.biome.data.LandType;
import com.captrojo.crwg.world.customization.ModWorldCustomizationOptns;
import com.captrojo.crwg.world.gen.cave.CaveGenCrevice;
import com.captrojo.crwg.world.gen.cave.CaveGenDensity;
import com.captrojo.crwg.world.gen.cave.CaveGenFloor;
import com.captrojo.crwg.world.gen.cave.CaveGenWorm;
import com.captrojo.crwg.world.gen.data.GenPillarData;
import com.captrojo.crwg.world.gen.data.PreChunkData;

import net.minecraft.block.Block;
import net.minecraft.block.BlockFalling;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.init.Blocks;
import net.minecraft.util.IProgressUpdate;
import net.minecraft.util.MathHelper;
import net.minecraft.world.ChunkPosition;
import net.minecraft.world.SpawnerAnimals;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.feature.WorldGenDungeons;
import net.minecraft.world.gen.structure.MapGenMineshaft;
import net.minecraft.world.gen.structure.MapGenScatteredFeature;
import net.minecraft.world.gen.structure.MapGenStronghold;
import net.minecraft.world.gen.structure.MapGenVillage;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.terraingen.InitMapGenEvent;
import net.minecraftforge.event.terraingen.PopulateChunkEvent;
import net.minecraftforge.event.terraingen.PopulateChunkEvent.Populate;
import net.minecraftforge.event.terraingen.TerrainGen;

public class ChunkProviderCRWG implements IChunkProvider {
	private static final float[] GRADIENT_FIELD;

	static {
		GRADIENT_FIELD = new float[7 * 7];
		float total = 0.0F;
		for (int x = -3; x <= 3; x++) {
			for (int y = -3; y <= 3; y++) {
				int idx = (x + 3) + (y + 3) * 7;
				int dx = 3 - x;
				int dy = 3 - y;
				float dist = MathHelper.sqrt_float(dx * dx + dy * dy);
				float val = 1.0F / (dist + 1.0F);
				GRADIENT_FIELD[idx] = val;
				total += val;
			}
		}
		for (int i = 0; i < 49; i++) {
			GRADIENT_FIELD[i] /= total;
		}
	}

	private World world;
	private WorldChunkManagerCRWG wcm;
	private Random rand;
	private final boolean map_features_enabled;

	private PreChunkData prechunkdata = new PreChunkData();

	private boolean enable_caves;
	private CaveGenWorm cavegen_worm;
	private CaveGenDensity cavegen_density;
	private CaveGenCrevice cavegen_crevice;
	private CaveGenFloor cavegen_floor;

	private MapGenStronghold mapgen_stronghold;
	private MapGenVillage mapgen_village;
	private MapGenMineshaft mapgen_mineshaft;
	/* Desert/jungle temples and witch huts */
	private MapGenScatteredFeature mapgen_scattered_feature;

	private WorldGenDungeons worldgen_dungeons = new WorldGenDungeons();

	public ChunkProviderCRWG(
		final World world, final long seed, final boolean map_features_enabled, final String gen_optns
	) {
		ModWorldCustomizationOptns optns = ModWorldCustomizationOptns.fromString(gen_optns);
		((WorldChunkManagerCRWG) world.getWorldChunkManager()).init(world, optns);
		this.enable_caves = optns.enable_caves;

		this.world = world;
		this.rand = new Random(seed);
		this.map_features_enabled = map_features_enabled;

		this.mapgen_stronghold = new MapGenStronghold();
		this.mapgen_stronghold = (MapGenStronghold) TerrainGen.getModdedMapGen(
			this.mapgen_stronghold, InitMapGenEvent.EventType.STRONGHOLD
		);

		Map<String, String> village_config = new HashMap<String, String>();
		village_config.put("size", "4");
		this.mapgen_village = new MapGenVillage(village_config);
		this.mapgen_village = (MapGenVillage) TerrainGen.getModdedMapGen(
			this.mapgen_village, InitMapGenEvent.EventType.VILLAGE
		);
		this.mapgen_village.field_82666_h = 24;
		this.mapgen_village.field_82665_g = 48;

		this.mapgen_mineshaft = new MapGenMineshaft();
		this.mapgen_mineshaft = (MapGenMineshaft) TerrainGen.getModdedMapGen(
			this.mapgen_mineshaft, InitMapGenEvent.EventType.MINESHAFT
		);

		this.mapgen_scattered_feature = new MapGenScatteredFeature();
		this.mapgen_scattered_feature = (MapGenScatteredFeature) TerrainGen.getModdedMapGen(
			this.mapgen_scattered_feature, InitMapGenEvent.EventType.SCATTERED_FEATURE
		);

		this.cavegen_worm = new CaveGenWorm();
		this.cavegen_density = new CaveGenDensity(this.rand);
		this.cavegen_crevice = new CaveGenCrevice(this.rand);
		this.cavegen_floor = new CaveGenFloor(this.rand);

		CRWGBiome.initAllBiomesWithWorldSeed(seed);
	}

	private Block[] initBlockArray(final Random rand, final Block[] ablock) {
		Arrays.fill(ablock, 0, 256, Blocks.bedrock);

		for (int y = 1; y < 5; y++) {
			for (int xz = 0; xz < 256; xz++) {
				int i = xz | (y << 8);
				if (y < rand.nextInt(5)) {
					ablock[i] = Blocks.bedrock;
					continue;
				}
				ablock[i] = Blocks.stone;
			}
		}

		int ystart = 5 << 8;
		int yend = (20 + YVals.BOTTOM_H_LVL) << 8;
		Arrays.fill(ablock, ystart, yend, Blocks.stone);

		ystart = yend;
		yend = (128 + YVals.BOTTOM_H_LVL) << 8;
		Arrays.fill(ablock, ystart, yend, Blocks.water);

		ystart = yend;
		yend = ablock.length;
		Arrays.fill(ablock, ystart, yend, Blocks.air);

		return ablock;
	}

	private void genTerrain(
		final int chunk_x, final int chunk_z, final PreChunkData data
	) {
		float[] lt_bh_tmp = data.lt_bh_tmp();
		float[] lt_hv_tmp = data.lt_hv_tmp();
		float[] lt_pf_tmp = data.lt_pf_tmp();
		float[] lt_sf_tmp = data.lt_sf_tmp();

		Block[] block_arr = data.block_arr();

		for (int ax = 0; ax < 5; ax++) {
			for (int az = 0; az < 5; az++) {
				float base_height = 0.0F;
				float height_var = 0.0F;
				float pv_factor = 0.0F;
				float sbwf_factor = 0.0F;
				int lidx = ax + 3 + (az + 3) * 11;
				for (int gx = -3; gx <= 3; gx++) {
					for (int gz = -3; gz <= 3; gz++) {
						float g = GRADIENT_FIELD[gx + 3 + (gz + 3) * 7];
						int lidx2 = lidx + gx + (gz * 11);
						LandType lt = data.lt_4x_arr()[lidx2];
						base_height += g * lt.base_height;
						height_var += g * lt.height_var;
						pv_factor += g * lt.pv_factor;
						sbwf_factor += g * lt.sbwf_factor;
					}
				}
				int idx = ax + az * 5;
				lt_bh_tmp[idx] = base_height;
				lt_hv_tmp[idx] = height_var;
				lt_pf_tmp[idx] = pv_factor;
				lt_sf_tmp[idx] = sbwf_factor;
			}
		}

		float[] bh_lerped = data.lt_bh_lerped();
		float[] hv_lerped = data.lt_hv_lerped();
		float[] pf_lerped = data.lt_pf_lerped();
		float[] sf_lerped = data.lt_sf_lerped();

		for (int ax = 0; ax < 4; ax++) {
			for (int az = 0; az < 4; az++) {
				int hidx = ax + (az * 5);
				float bh00 = lt_bh_tmp[hidx];
				float bh10 = lt_bh_tmp[hidx + 1];
				float bh01 = lt_bh_tmp[hidx + 5];
				float bh11 = lt_bh_tmp[hidx + 6];
				float hv00 = lt_hv_tmp[hidx];
				float hv10 = lt_hv_tmp[hidx + 1];
				float hv01 = lt_hv_tmp[hidx + 5];
				float hv11 = lt_hv_tmp[hidx + 6];
				float pf00 = lt_hv_tmp[hidx];
				float pf10 = lt_hv_tmp[hidx + 1];
				float pf01 = lt_hv_tmp[hidx + 5];
				float pf11 = lt_hv_tmp[hidx + 6];
				float sbwff00 = lt_sf_tmp[hidx];
				float sbwff10 = lt_sf_tmp[hidx + 1];
				float sbwff01 = lt_sf_tmp[hidx + 5];
				float sbwff11 = lt_sf_tmp[hidx + 6];

				for (int bx = 0; bx < 4; bx++) {
					int cx = (ax << 2) | bx;

					float bhz0 = MathUtil.lerp_i4(bx, bh00, bh10);
					float bhz1 = MathUtil.lerp_i4(bx, bh01, bh11);
					float hvz0 = MathUtil.lerp_i4(bx, hv00, hv10);
					float hvz1 = MathUtil.lerp_i4(bx, hv01, hv11);
					float pfz0 = MathUtil.lerp_i4(bx, pf00, pf10);
					float pfz1 = MathUtil.lerp_i4(bx, pf01, pf11);
					float sbwffz0 = MathUtil.lerp_i4(bx, sbwff00, sbwff10);
					float sbwffz1 = MathUtil.lerp_i4(bx, sbwff01, sbwff11);

					for (int bz = 0; bz < 4; bz++) {
						int cz = (az << 2) | bz;
						int idx = cx | (cz << 4);

						bh_lerped[idx] = MathUtil.lerp_i4(bz, bhz0, bhz1);
						hv_lerped[idx] = MathUtil.lerp_i4(bz, hvz0, hvz1);
						pf_lerped[idx] = MathUtil.lerp_i4(bz, pfz0, pfz1);
						sf_lerped[idx] = MathUtil.lerp_i4(bz, sbwffz0, sbwffz1);
					}
				}
			}
		}

		float[] tbuf = data.terrain_noise_buf().array();
		float[] pbuf = data.pv_noise_lerped();
		float[] sbuf = data.subwoofer_noise_lerped();

		for (int ax = 0; ax < 4; ax++) {
			for (int az = 0; az < 4; az++) {
				int hidx = ax + (az * 5);

				for (int ay = 0; ay < 64; ay++) {
					int tidx = hidx + (ay * 25);
					float t000 = tbuf[tidx];
					float t100 = tbuf[tidx + 1];
					float t010 = tbuf[tidx + 25];
					float t110 = tbuf[tidx + 26];
					float t001 = tbuf[tidx + 5];
					float t101 = tbuf[tidx + 6];
					float t011 = tbuf[tidx + 30];
					float t111 = tbuf[tidx + 31];

					for (int bx = 0; bx < 4; bx++) {
						int cx = (ax << 2) | bx;

						float tyz00 = MathUtil.lerp_i4(bx, t000, t100);
						float tyz10 = MathUtil.lerp_i4(bx, t010, t110);
						float tyz01 = MathUtil.lerp_i4(bx, t001, t101);
						float tyz11 = MathUtil.lerp_i4(bx, t011, t111);

						for (int bz = 0; bz < 4; bz++) {
							int cz = (az << 2) | bz;
							int xz_idx = cx | (cz << 4);

							float ty0 = MathUtil.lerp_i4(bz, tyz00, tyz01);
							float ty1 = MathUtil.lerp_i4(bz, tyz10, tyz11);

							float base_height = bh_lerped[xz_idx];
							float height_var = hv_lerped[xz_idx];
							float pv_factor = pf_lerped[xz_idx];
							float sbwf_factor = sf_lerped[xz_idx];

							float pv = pv_factor * pbuf[cx | (cz << 4)] * 8.0F;
							float sbwf = sbwf_factor * sbuf[cx | (cz << 4)];

							for (int by = 0; by < 8; by++) {
								int cy = (ay << 3) | by;
								int block_idx = xz_idx | (cy << 8);

								float t = MathUtil.lerp_i8(by, ty0, ty1) + pv - 0.7F;

								float f = (float) (cy - 128) / 100.0F;
								f -= base_height + sbwf;
								float density_req = f / height_var;

								if (t > density_req) {
									block_arr[block_idx] = Blocks.stone;
								} else {
									if (cy < 127) {
										block_arr[block_idx] = Blocks.water;
									} else {
										block_arr[block_idx] = Blocks.air;
									}
								}
							}
						}
					}
				}
			}
		}

		data.gnd_height_avg = 0;
		for (int x = 0; x < 16; x++) {
			for (int z = 0; z < 16; z++) {
				for (int y = 511; y >= 0; y--) {
					if (data.getBlock(x, y, z) == Blocks.stone) {
						int gnd_height = y + 1 + YVals.MIN_Y_LVL;
						data.setGndHeight(x, z, gnd_height);
						data.gnd_height_avg += gnd_height;
						break;
					}
				}
			}
		}
		data.gnd_height_avg /= 256;
	}

	public PreChunkData provideArrays(final int chunk_x, final int chunk_z) {
		this.rand.setSeed((long) chunk_x * 341873128712L + (long) chunk_z * 132897987541L);
		int cx0 = chunk_x << 4;
		int cz0 = chunk_z << 4;

		this.wcm = (WorldChunkManagerCRWG) this.world.getWorldChunkManager();
		PreChunkData data = this.prechunkdata;
		this.wcm.gen_objs().generate(data, chunk_x, chunk_z);

		this.initBlockArray(this.rand, data.block_arr());
		Arrays.fill(data.meta_arr(), 0);
		this.genTerrain(chunk_x, chunk_z, data);

		if (this.enable_caves) {
			this.cavegen_worm.generateAll(this.world, chunk_x, chunk_z, data);
			this.cavegen_density.generateAll(this.world, chunk_x, chunk_z, data);
			this.cavegen_crevice.generateAll(this.world, chunk_x, chunk_z, data);
			this.cavegen_floor.generateAll(this.world, chunk_x, chunk_z, data);
		}

		GenPillarData pdata = new GenPillarData();
		for (int x = 0; x < 16; x++) {
			for (int z = 0; z < 16; z++) {
				BiomeGenBase biome = data.getBiome(x, z);
				CRWGBiome biome_crwg;
				if (biome instanceof CRWGBiome) {
					biome_crwg = (CRWGBiome) biome;
				} else {
					biome_crwg = ModBiomes.grassland;
				}

				BiomeTypeCRWG biome_type = data.getBiomeType(x, z);
				int species = data.getSpecies(x, z);
				data.setSoilType(x, z, biome_crwg.getSoilType(biome_type, species));

				data.givePillarData(pdata, cx0 + x, cz0 + z);
				biome_crwg.genTerrainExt(this.world, this.rand, data, pdata);
				continue;
			}
		}

		if (this.map_features_enabled) {
			this.mapgen_mineshaft.func_151539_a(this, this.world, chunk_x, chunk_z, null);
			this.mapgen_village.func_151539_a(this, this.world, chunk_x, chunk_z, null);
			this.mapgen_stronghold.func_151539_a(this, this.world, chunk_x, chunk_z, null);
			this.mapgen_scattered_feature.func_151539_a(this, this.world, chunk_x, chunk_z, null);
		}

		return data;
	}

	@Override
	public boolean chunkExists(final int chunk_x, final int chunk_z) {
		return true;
	}

	@Override
	public Chunk provideChunk(final int chunk_x, final int chunk_z) {
		PreChunkData data = this.provideArrays(chunk_x, chunk_z);
		return data.createChunk(this.world, chunk_x, chunk_z);
	}

	@Override
	public Chunk loadChunk(final int chunk_x, final int chunk_z) {
		return this.provideChunk(chunk_x, chunk_z);
	}

	/* @formatter off */

	@Override
	public void populate(final IChunkProvider chunk_prov, final int chunk_x, final int chunk_z) {
		BlockFalling.fallInstantly = true;
		int x0 = chunk_x << 4;
		int z0 = chunk_z << 4;
		BiomeGenBase biome = this.world.getBiomeGenForCoords(x0 + 15, z0 + 15);

		this.rand.setSeed(this.world.getSeed());
		long l1 = this.rand.nextLong() / 2L * 2L + 1L;
		long l2 = this.rand.nextLong() / 2L * 2L + 1L;
		this.rand.setSeed((long) chunk_x * l1 + (long) chunk_z * l2 ^ this.world.getSeed());

		boolean village_flag = false;

		MinecraftForge.EVENT_BUS.post(new PopulateChunkEvent.Pre(
			chunk_prov, this.world, this.rand, chunk_x, chunk_z, village_flag
		));

		if (this.map_features_enabled) {
			this.mapgen_mineshaft.generateStructuresInChunk(
				this.world, this.rand, chunk_x, chunk_z
			);
			village_flag = this.mapgen_village.generateStructuresInChunk(
				this.world, this.rand, chunk_x, chunk_z
			);
			this.mapgen_stronghold.generateStructuresInChunk(
				this.world, this.rand, chunk_x, chunk_z
			);
			this.mapgen_scattered_feature.generateStructuresInChunk(
				this.world, this.rand, chunk_x, chunk_z
			);
		}

		int i;
		int x, y, z;

		if (TerrainGen.populate(
			chunk_prov, this.world, this.rand, chunk_x, chunk_z, village_flag, Populate.EventType.DUNGEON
		)) {
			for (i = 0; i < 8; i++) {
				x = x0 + this.rand.nextInt(16) + 8;
				y = this.rand.nextInt(192);
				z = z0 + this.rand.nextInt(16) + 8;
				this.worldgen_dungeons.generate(this.world, this.rand, x, y, z);
			}
		}

		biome.decorate(this.world, this.rand, x0, z0);

		if (TerrainGen.populate(
			chunk_prov, this.world, this.rand, chunk_x, chunk_z, village_flag, Populate.EventType.ANIMALS
		)) {
			SpawnerAnimals.performWorldGenSpawning(this.world, biome, x0 + 8, z0 + 8, 16, 16, this.rand);
		}

		if (TerrainGen.populate(
			chunk_prov, this.world, this.rand, chunk_x, chunk_z, village_flag, Populate.EventType.ICE
		)) {
			for (int xa = 8; xa < 24; xa++) {
				for (int za = 8; za < 24; za++) {
					x = xa + x0;
					z = za + z0;
					y = this.world.getPrecipitationHeight(x, z);

					if (this.world.isBlockFreezable(x , y - 1, z)) {
						this.world.setBlock(x, y - 1, z, Blocks.ice, 0, 2);
					}

					if (WorldUtil.canSnowFallAt(this.world, x, y, z, true)) {
						if (WorldUtil.canPlaceSnowLayer(this.world, x, y, z)) {
							this.world.setBlock(x, y, z, Blocks.snow_layer, 0, 2);
						} else {
							BlockSnowedPlant.tryPlaceAt(this.world, x, y, z);
						}
					}
				}
			}
		}

		MinecraftForge.EVENT_BUS.post(new PopulateChunkEvent.Post(
			chunk_prov, this.world, this.rand, chunk_x, chunk_z, village_flag
		));

		BlockFalling.fallInstantly = false;
	}

	/* @formatter on */

	@Override
	public boolean saveChunks(final boolean save_all, final IProgressUpdate prog_update) {
		return true;
	}

	@Override
	public boolean unloadQueuedChunks() {
		return false;
	}

	@Override
	public boolean canSave() {
		return true;
	}

	@Override
	public String makeString() {
		return "RandomLevelSource";
	}

	@Override
	public List<BiomeGenBase.SpawnListEntry> getPossibleCreatures(
		final EnumCreatureType type, final int x, final int y, final int z
	) {
		BiomeGenBase biome = this.world.getBiomeGenForCoords(x, z);
		if (type == EnumCreatureType.monster && this.mapgen_scattered_feature.func_143030_a(x, y, z)) {
			return this.mapgen_scattered_feature.getScatteredFeatureSpawnList();
		}
		return biome.getSpawnableList(type);
	}

	@Override
	public ChunkPosition func_147416_a(
		final World world, final String name, final int x, final int y, final int z
	) {
		if ("Stronghold".equals(name) && this.mapgen_stronghold != null) {
			return this.mapgen_stronghold.func_151545_a(world, x, y, z);
		}
		return null;
	}

	@Override
	public int getLoadedChunkCount() {
		return 0;
	}

	@Override
	public void recreateStructures(final int chunk_x, final int chunk_z) {
		if (this.map_features_enabled) {
			this.mapgen_mineshaft.func_151539_a(this, this.world, chunk_x, chunk_z, null);
			this.mapgen_village.func_151539_a(this, this.world, chunk_x, chunk_z, null);
			this.mapgen_stronghold.func_151539_a(this, this.world, chunk_x, chunk_z, null);
			this.mapgen_scattered_feature.func_151539_a(this, this.world, chunk_x, chunk_z, null);
		}
	}

	@Override
	public void saveExtraData() {
	}
}
