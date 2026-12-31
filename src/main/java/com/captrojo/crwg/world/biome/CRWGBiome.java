package com.captrojo.crwg.world.biome;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import javax.annotation.Nullable;

import com.github.bsideup.jabel.Desugar;

import com.captrojo.crwg.block.ModBlocks;
import com.captrojo.crwg.event.VillageBlockPaletteEvent;
import com.captrojo.crwg.mixins.interfaces.WorldCRWG;
import com.captrojo.crwg.util.YVals;
import com.captrojo.crwg.util.block.BlockMetas;
import com.captrojo.crwg.util.block.IBlockMeta;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.data.BiomeTypeCRWG;
import com.captrojo.crwg.world.biome.data.ScatteredFeatures;
import com.captrojo.crwg.world.biome.data.SoilIdx;
import com.captrojo.crwg.world.biome.data.SoilMaps;
import com.captrojo.crwg.world.biome.data.SoilType;
import com.captrojo.crwg.world.biome.decoration.Decorator;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.data.GenPillarData;
import com.captrojo.crwg.world.gen.data.PreChunkData;
import com.captrojo.crwg.world.gen.feature.Feature;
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

public abstract class CRWGBiome extends BiomeGenBase {
	public static final ArrayList<CRWGBiome> BIOMES = new ArrayList<>();
	private static final Map<Integer, BiomeIDConflict> BIOME_ID_CONFLICTS = new HashMap<>();

	public static void initAllBiomesWithWorldSeed(final long world_seed) {
		for (CRWGBiome biome : BIOMES) {
			biome.initWithWorldSeed(world_seed);
		}
	}

	static void reportBiomeIDConflicts() {
		if (BIOME_ID_CONFLICTS.size() == 0) {
			return;
		}
		String s = "Biome ID conflicts!";
		CrashReport crash = new CrashReport(s, new RuntimeException(s));
		CrashReportCategory cat = crash.makeCategory("Conflicts");
		for (BiomeIDConflict c : BIOME_ID_CONFLICTS.values()) {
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
			BiomeIDConflict c = BIOME_ID_CONFLICTS.get(info.id);
			if (c == null) {
				c = new BiomeIDConflict(
					info.id, biomes[info.id].biomeName, info.unlocalized_name
				);
				BIOME_ID_CONFLICTS.put(info.id, c);
			} else {
				c.add(info.unlocalized_name);
			}
		}
		return info.id;
	}

	public final BiomeInfo info;

	public Decorator decorator;

	public CRWGBiome(final BiomeInfo info, final float temperature, final float rainfall) {
		super(checkBiomeID(info));
		this.info = info;
		CRWGBiome.BIOMES.add(this);

		this.setBiomeName(info.unlocalized_name);
		this.setColor(info.color);
		this.setTemperatureRainfall(temperature, rainfall);

		/* I clear out everything I don't use to save (a tiny amount of) memory. */
		this.worldGeneratorTrees = null;
		this.worldGeneratorBigTree = null;
		this.worldGeneratorSwamp = null;
	}

	protected abstract void initDecorators(final long world_seed);

	protected void addAdditionalDecorations(final long world_seed) {
	}

	protected void initWithWorldSeed(final long world_seed) {
		this.decorator = new Decorator(this, world_seed);
		this.initDecorators(world_seed);
		this.decorator.compileDecorations();
		this.addAdditionalDecorations(world_seed);
	}

	public void genTerrainExt(
		final World world,
		final Random rand,
		final PreChunkData data,
		final GenPillarData pdata
	) {
		IBlockMeta tmp;

		int forced_blocks_to_place = 0;

		int fill_amount = (int) ((pdata.soil_lvl() / 3.0) + 3.0 + (rand.nextDouble() * 0.25));
		int fill_remain = -1;

		final float temperature = this.getFloatTemperature(pdata.x(), YVals.SEA_LVL_Y, pdata.z());
		int ice_remain = (temperature < 0.15F) ? 1 : -1;
//		for (float t = temperature; t < 0.0F; t += 0.15F) {
//			ice_remain++;
//		}

		IBlockMeta ext_fill = null;
		int ext_fill_remain = 0;

		boolean sea_gnd_lockout = false;

		final int cx = pdata.cx();
		final int cz = pdata.cz();

		for (int ch = 511; ch >= 20; ch--) {
			Block existing = data.getBlock(cx, ch, cz);
			if (existing == null || existing.getMaterial() == Material.air) {
				if (forced_blocks_to_place == 0) {
					continue;
				}
			}

			final boolean below_sea_level = (ch < (YVals.SEA_LVL_H - 1));

			if (existing != Blocks.stone && forced_blocks_to_place == 0) {
				if (ice_remain > 0) {
					ice_remain--;
					data.setBlock(cx, ch, cz, Blocks.ice);
				}
				continue;
			}

			if (forced_blocks_to_place > 0) {
				forced_blocks_to_place--;
			}

			if (fill_remain == -1) {
				fill_remain = fill_amount;
				if (below_sea_level && ch < 120 && !sea_gnd_lockout) {
					data.setBlock(cx, ch, cz, Blocks.gravel);
				} else if (below_sea_level) {
					sea_gnd_lockout = true;
					tmp = this.getFillerBlock(pdata, false);
					if (tmp != null) {
						data.setBlock(cx, ch, cz, tmp);
					}
				} else {
					tmp = this.getTopBlock(pdata);
					if (tmp != null) {
						data.setBlock(cx, ch, cz, tmp);
					}
				}
				forced_blocks_to_place = 1;
				continue;
			} else if (fill_remain > 0) {
				fill_remain--;
				boolean low = (fill_remain == 0);
				if (below_sea_level && ch < 120 && !sea_gnd_lockout) {
					data.setBlock(cx, ch, cz, Blocks.gravel);
				} else {
					tmp = this.getFillerBlock(pdata, low);
					if (tmp != null) {
						data.setBlock(cx, ch, cz, tmp);
					}

					if (fill_remain == 0) {
						tmp = this.getExtFillerBlock(pdata, tmp);
						if (tmp != null) {
							ext_fill = tmp;
							ext_fill_remain = rand.nextInt(4) + 1;
						}
					}
				}
				continue;
			}

			if (ext_fill_remain > 0) {
				ext_fill_remain--;
				data.setBlock(cx, ch, cz, ext_fill);
			}
		}
	}

	public SoilType getSoilType(final BiomeTypeCRWG bt, final int species) {
		return SoilMaps.SOIL_TYPE_MAP[bt.s_temp][bt.s_rain][(species >> 16) & 0x7];
	}

	protected IBlockMeta getTopBlock(final GenPillarData pdata) {
		return pdata.soil_type().grass();
	}

	protected IBlockMeta getFillerBlock(final GenPillarData pdata, final boolean low) {
		return low ? pdata.soil_type().coarse_dirt() : pdata.soil_type().dirt();
	}

	protected IBlockMeta getExtFillerBlock(final GenPillarData pdata, final IBlockMeta filler) {
		if (filler.block() == Blocks.sand) {
			return BlockMetas.sandstone;
		}
		if (filler.block() == ModBlocks.orange_sand) {
			return BlockMetas.orange_sandstone;
		}
		return null;
	}

	public Feature getUnderwaterSandGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return FeatureGens.underwater_sand;
	}

	public Feature getUnderwaterClayGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return FeatureGens.underwater_clay;
	}

	public Feature getUnderwaterGravelGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return FeatureGens.underwater_gravel;
	}

	public Feature getBoulderGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return FeatureGens.boulder_mossy_cobble;
	}

	public Feature getTreeGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return (rand.nextInt(10) == 0) ? TreeGens.oak_big : TreeGens.oak;
	}

	public Feature getBigMushroomGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return FeatureGens.big_mushroom;
	}

	public Feature getFlowerGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return (rand.nextInt(3) > 0) ? FeatureGens.flower_dandelion : FeatureGens.flower_poppy;
	}

	public Feature getGrassGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return FeatureGens.grass;
	}

	public Feature getTallGrassGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return FeatureGens.tall_grass;
	}

	public Feature getCattailGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return FeatureGens.cattail;
	}

	public Feature getBushGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return FeatureGens.bush;
	}

	public Feature getWaterlilyGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return FeatureGens.waterlily;
	}

	public Feature getMushroomGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		if (rand.nextInt(3) == 0) {
			return FeatureGens.mushroom_red;
		}
		return FeatureGens.mushroom_brown;
	}

	public Feature getBrownMushroomGen(
		final World world, final GenWorld gw, final BlockPos pos, boolean always
	) {
		return FeatureGens.mushroom_brown;
	}

	public Feature getRedMushroomGen(
		final World world, final GenWorld gw, final BlockPos pos, boolean always
	) {
		return FeatureGens.mushroom_red;
	}

	public Feature getReedGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return FeatureGens.sugarcane;
	}

	public Feature getWildCropGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return FeatureGens.pumpkin;
	}

	public Feature getCactusGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return FeatureGens.cactus;
	}

	public Feature getLiquidWaterGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return FeatureGens.liquid_water;
	}

	public Feature getLiquidLavaGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return FeatureGens.liquid_lava;
	}

	public @Nullable ScatteredFeatures getScatteredFeature() {
		return null;
	}

	public void modifyVillageBlockPalette(final VillageBlockPaletteEvent event) {
		SoilIdx soil_idx = SoilIdx.getFromBlock(event.original_block, event.original_meta);
		if (soil_idx != null) {
			SoilType soil_type = ((WorldCRWG) event.world).crwg$getSoilType(event.x1, event.z1);
			IBlockMeta bm = soil_type.get(soil_idx);
			event.changeBlock(bm.block(), bm.meta());
		}
	}

	@Override
	public CRWGBiome setDisableRain() {
		super.setDisableRain();
		return this;
	}

	@Override
	public CRWGBiome setEnableSnow() {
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

	@Desugar
	private static final record BiomeIDConflict(int id, List<String> biomes) {
		private BiomeIDConflict(final int id, final String a, final String b) {
			this(id, new ArrayList<>());
			this.add(a);
			this.add(b);
		}

		private void add(final String a) {
			this.biomes.add(a);
		}
	}
}
