package com.captrojo.crwg.world.biome;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import com.gtnewhorizon.gtnhlib.blockpos.BlockPos;

import com.captrojo.crwg.block.ModBlocks;
import com.captrojo.crwg.util.YVals;
import com.captrojo.crwg.util.block.BlockMeta;
import com.captrojo.crwg.util.block.BlockMetas;
import com.captrojo.crwg.world.biome.data.SoilMaps;
import com.captrojo.crwg.world.biome.data.SoilType;
import com.captrojo.crwg.world.biome.decoration.Decorator;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.data.GenArrays;
import com.captrojo.crwg.world.gen.data.GenVals;
import com.captrojo.crwg.world.gen.feature.FeatureGens;
import com.captrojo.crwg.world.gen.feature.tree.TreeGens;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.init.Blocks;
import net.minecraft.util.ReportedException;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeDecorator;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.feature.WorldGenerator;

public abstract class BiomeCRWGBase extends BiomeGenBase {
	public static final ArrayList<BiomeCRWGBase> BIOMES = new ArrayList<>();

	private static Map<Integer, BiomeIDConflict> biome_id_conflicts = new HashMap<>();

	public static void initAllBiomesWithWorldSeed(final long world_seed) {
		for (BiomeCRWGBase biome : BIOMES) {
			biome.initWithWorldSeed(world_seed);
		}
	}

	static void reportBiomeIDConflicts() {
		if (biome_id_conflicts.size() == 0) {
			return;
		}
		String s = "Biome ID conflicts!";
		CrashReport crash = new CrashReport(s, new RuntimeException(s));
		CrashReportCategory cat = crash.makeCategory("Conflicts");
		for (BiomeIDConflict c : biome_id_conflicts.values()) {
			s = "";
			for (String biome : c.biomes) {
				s += biome + " ";
			}
			cat.addCrashSection(Integer.toString(c.id), s);
		}
		throw new ReportedException(crash);
	}

	private static int checkBiomeID(BiomeInfo info) {
		BiomeGenBase[] biomes = BiomeGenBase.getBiomeGenArray();
		if (biomes[info.id] != null) {
			BiomeIDConflict c = biome_id_conflicts.get(info.id);
			if (c == null) {
				c = new BiomeIDConflict(
					info.id, biomes[info.id].biomeName, info.unlocalized_name
				);
				biome_id_conflicts.put(info.id, c);
			} else {
				c.add(info.unlocalized_name);
			}
		}
		return info.id;
	}

	public final BiomeInfo info;

	public Decorator decorator;

	public BiomeCRWGBase(final BiomeInfo info, final float temperature, final float rainfall) {
		super(checkBiomeID(info));
		this.info = info;
		BiomeCRWGBase.BIOMES.add(this);

		this.setBiomeName(info.unlocalized_name);
		this.setColor(info.color);
		this.setTemperatureRainfall(temperature, rainfall);

		/* I clear out everything I don't use to save (a tiny amount of) memory. */
		this.worldGeneratorTrees = null;
		this.worldGeneratorBigTree = null;
		this.worldGeneratorSwamp = null;
	}

	protected abstract void initDecorators(final long world_seed);

	protected void addAdditionalDecorators(final long world_seed) {
	}

	protected void initWithWorldSeed(final long world_seed) {
		this.decorator = new Decorator(this, world_seed);
		this.initDecorators(world_seed);
		this.decorator.compileDecorations();
		this.addAdditionalDecorators(world_seed);
	}

	public void genTerrainExt(
		final World world,
		final Random rand,
		final GenArrays arrays,
		final GenVals vals
	) {
		BlockMeta tmp;

		final Block[] ablock = arrays.ablock;
		final short[] ameta = arrays.ameta;

		int forced_blocks_to_place = 0;

		int fill_amount = (int) ((vals.soil_bumpiness_noise / 3.0) + 3.0 + (rand.nextDouble() * 0.25));
		int fill_remain = -1;

		final float temperature = this.getFloatTemperature(vals.pos.x, YVals.SEA_LVL_Y, vals.pos.z);
		int ice_remain = (temperature < 0.15F) ? 1 : -1;
		for (float t = temperature; t < 0.0F; t += 0.15F) {
			ice_remain++;
		}

		Block ext_fill_blk = null;
		short ext_fill_meta = 0;
		int ext_fill_remain = 0;

		boolean sea_gnd_lockout = false;

		final int cx = vals.pos.x & 0xf;
		final int cz = vals.pos.z & 0xf;

		for (int ch = 511; ch >= 20; ch--) {
			int idx = cx | (cz << 4) | ((ch + YVals.BOTTOM_H_LVL) << 8);

			Block existing = ablock[idx];
			if (existing == null || existing.getMaterial() == Material.air) {
				if (forced_blocks_to_place == 0) {
					continue;
				}
			}

			final boolean below_sea_level = (ch < YVals.SEA_LVL_H);

			if (existing != Blocks.stone && forced_blocks_to_place == 0) {
				if (ice_remain > 0) {
					ice_remain--;
					ablock[idx] = Blocks.ice;
				}
				continue;
			}

			if (forced_blocks_to_place > 0) {
				forced_blocks_to_place--;
			}

			if (fill_remain == -1) {
				fill_remain = fill_amount;
				if (below_sea_level && ch < 120 && !sea_gnd_lockout) {
					ablock[idx] = Blocks.gravel;
				} else if (below_sea_level) {
					sea_gnd_lockout = true;
					tmp = this.getFillerBlock(world, rand, vals, false);
					if (tmp != null) {
						ablock[idx] = tmp.block;
						ameta[idx] = (short) tmp.meta;
					}
				} else {
					tmp = this.getTopBlock(world, rand, vals);
					if (tmp != null) {
						ablock[idx] = tmp.block;
						ameta[idx] = (short) tmp.meta;
					}
				}
				forced_blocks_to_place = 1;
				continue;
			} else if (fill_remain > 0) {
				fill_remain--;
				boolean low = (fill_remain == 0);
				if (below_sea_level && ch < 120 && !sea_gnd_lockout) {
					ablock[idx] = Blocks.gravel;
				} else {
					tmp = this.getFillerBlock(world, rand, vals, low);
					if (tmp != null) {
						ablock[idx] = tmp.block;
						ameta[idx] = (short) tmp.meta;
					}

					if (fill_remain == 0) {
						tmp = this.getExtFillerBlock(world, rand, vals, tmp);
						if (tmp != null) {
							ext_fill_blk = tmp.block;
							ext_fill_meta = (short) tmp.meta;
							ext_fill_remain = rand.nextInt(4) + 1;
						}
					}
				}
				continue;
			}

			if (ext_fill_remain > 0) {
				ext_fill_remain--;
				ablock[idx] = ext_fill_blk;
				ameta[idx] = ext_fill_meta;
			}
		}
	}

	public SoilType getSoilType(final World world, final Random rand, final GenVals vals) {
		return SoilMaps.SOIL_TYPE_MAP[vals.s_temp][vals.s_rain][(vals.species >> 16) & 0x7];
	}

	protected BlockMeta getTopBlock(final World world, final Random rand, final GenVals vals) {
		return this.getSoilType(world, rand, vals).grass();
	}

	protected BlockMeta getFillerBlock(
		final World world, final Random rand, final GenVals vals, final boolean low
	) {
		SoilType soil = this.getSoilType(world, rand, vals);
		return low ? soil.coarse_dirt() : soil.dirt();
	}

	protected BlockMeta getExtFillerBlock(
		final World world, final Random rand, final GenVals vals, final BlockMeta filler
	) {
		if (filler.block == Blocks.sand) {
			return BlockMetas.sandstone;
		}
		if (filler.block == ModBlocks.orange_sand) {
			return BlockMetas.orange_sandstone;
		}
		return null;
	}

	public WorldGenerator getUnderwaterSandGen(final World world, final Random rand, final BlockPos pos) {
		return FeatureGens.underwater_sand;
	}

	public WorldGenerator getUnderwaterClayGen(final World world, final Random rand, final BlockPos pos) {
		return FeatureGens.underwater_clay;
	}

	public WorldGenerator getUnderwaterGravelGen(final World world, final Random rand, final BlockPos pos) {
		return FeatureGens.underwater_gravel;
	}

	public WorldGenerator getBoulderGen(final World world, final Random rand, final BlockPos pos) {
		return FeatureGens.boulder_mossy_cobble;
	}

	public WorldGenerator getTreeGen(final World world, final Random rand, final BlockPos pos) {
		return (rand.nextInt(10) == 0) ? TreeGens.oak_big : TreeGens.oak;
	}

	public WorldGenerator getBigMushroomGen(final World world, final Random rand, final BlockPos pos) {
		return FeatureGens.big_mushroom;
	}

	public WorldGenerator getFlowerGen(final World world, final Random rand, final BlockPos pos) {
		return (rand.nextInt(3) > 0) ? FeatureGens.flower_dandelion : FeatureGens.flower_poppy;
	}

	public WorldGenerator getGrassGen(final World world, final Random rand, final BlockPos pos) {
		return FeatureGens.tall_grass;
	}

	public WorldGenerator getTallGrassGen(final World world, final Random rand, final BlockPos pos) {
		return FeatureGens.dplant_tall_grass;
	}

	public WorldGenerator getCattailGen(final World world, final Random rand, final BlockPos pos) {
		return FeatureGens.cattail;
	}

	public WorldGenerator getBushGen(final World world, final Random rand, final BlockPos pos) {
		return FeatureGens.bush;
	}

	public WorldGenerator getWaterlilyGen(final World world, final Random rand, final BlockPos pos) {
		return FeatureGens.waterlily;
	}

	public WorldGenerator getMushroomGen(final World world, final Random rand, final BlockPos pos) {
		if (rand.nextInt(3) == 0) {
			return FeatureGens.mushroom_red;
		}
		return FeatureGens.mushroom_brown;
	}

	public WorldGenerator getBrownMushroomGen(
		final World world, final Random rand, final BlockPos pos, boolean always
	) {
		return FeatureGens.mushroom_brown;
	}

	public WorldGenerator getRedMushroomGen(
		final World world, final Random rand, final BlockPos pos, boolean always
	) {
		return FeatureGens.mushroom_red;
	}

	public WorldGenerator getReedGen(final World world, final Random rand, final BlockPos pos) {
		return FeatureGens.sugarcane;
	}

	public WorldGenerator getPumpkinGen(final World world, final Random rand, final BlockPos pos) {
		return FeatureGens.pumpkin;
	}

	public WorldGenerator getCactusGen(final World world, final Random rand, final BlockPos pos) {
		return FeatureGens.cactus;
	}

	public WorldGenerator getLiquidWaterGen(final World world, final Random rand, final BlockPos pos) {
		return FeatureGens.liquid_water;
	}

	public WorldGenerator getLiquidLavaGen(final World world, final Random rand, final BlockPos pos) {
		return FeatureGens.liquid_lava;
	}

	@Override
	public BiomeCRWGBase setDisableRain() {
		super.setDisableRain();
		return this;
	}

	@Override
	public BiomeCRWGBase setEnableSnow() {
		super.setEnableSnow();
		return this;
	}

	@Override
	public BiomeDecorator createBiomeDecorator() {
		/* just remove the vanilla decorator */
		return null;
	}

	@Override
	public float getFloatTemperature(final int x, final int y, final int z) {
		if (y > YVals.SEA_LVL_Y) {
			float noise = (float) BiomeGenBase.temperatureNoise.func_151601_a(
				(double) x / 8.0, (double) z / 8.0
			);
			return this.temperature - (noise * 4.0F + (float) (y - YVals.SEA_LVL_Y)) * 0.05F / 60.0F;
		}
		return this.temperature;
	}

	@Override
	public void decorate(final World world, final Random rand, final int cx0, final int cz0) {
		this.decorator.decorate(world, rand, cx0, cz0);
	}

	private static class BiomeIDConflict {
		private final int id;
		private final List<String> biomes = new ArrayList<>();

		private BiomeIDConflict(final int id, final String a, final String b) {
			this.id = id;
			this.biomes.add(a);
			this.biomes.add(b);
		}

		private void add(final String a) {
			this.biomes.add(a);
		}
	}
}
