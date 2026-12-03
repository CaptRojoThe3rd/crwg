package com.captrojo.crwg.world.biome.data;

import javax.annotation.Nullable;

import com.captrojo.crwg.block.ModBlocks;
import com.captrojo.crwg.util.block.BlockStates;
import com.gtnewhorizon.gtnhlib.blockstate.core.BlockState;

import net.minecraft.block.Block;

public enum SoilType {
	NORMAL(
		"Normal",
		BlockStates.DIRT,
		BlockStates.COARSE_DIRT,
		BlockStates.GRASS,
		BlockStates.MYCELIUM,
		BlockStates.PODZOL,
		BlockStates.FARMLAND
	),
	SILTY(
		"Silty",
		BlockStates.SILTY_DIRT,
		BlockStates.COARSE_SILTY_DIRT,
		BlockStates.SILTY_GRASS,
		BlockStates.SILTY_MYCELIUM,
		BlockStates.SILTY_PODZOL,
		BlockStates.SILTY_FARMLAND
	),
	LOAMY(
		"Loamy",
		BlockStates.LOAMY_DIRT,
		BlockStates.COARSE_LOAMY_DIRT,
		BlockStates.LOAMY_GRASS,
		BlockStates.LOAMY_MYCELIUM,
		BlockStates.LOAMY_PODZOL,
		BlockStates.LOAMY_FARMLAND
	),
	CLAY(
		"Clay",
		BlockStates.CLAY_DIRT,
		BlockStates.COARSE_CLAY_DIRT,
		BlockStates.CLAY_GRASS,
		BlockStates.CLAY_MYCELIUM,
		BlockStates.CLAY_PODZOL,
		BlockStates.CLAY_FARMLAND
	);

	/**
	 * [s_temp][s_rain][species]
	 */
	public static final SoilType[][][] Soil_Map = {
		/* frozen */ {
			/* dry */ {NORMAL, NORMAL, NORMAL, NORMAL},
			/* moderate */ {NORMAL, NORMAL, NORMAL, CLAY},
			/* wet */ {NORMAL, NORMAL, CLAY, CLAY}
		},
		/* cold */ {
			/* dry */ {NORMAL, NORMAL, NORMAL, CLAY},
			/* moderate */ {NORMAL, NORMAL, NORMAL, CLAY},
			/* wet */ {NORMAL, NORMAL, CLAY, CLAY}
		},
		/* temperate */ {
			/* dry */ {NORMAL, NORMAL, NORMAL, CLAY},
			/* moderate */ {NORMAL, NORMAL, NORMAL, CLAY},
			/* wet */ {LOAMY, NORMAL, NORMAL, CLAY}
		},
		/* warm */ {
			/* dry */ {NORMAL, NORMAL, CLAY, SILTY},
			/* moderate */ {LOAMY, NORMAL, CLAY, SILTY},
			/* wet */ {LOAMY, LOAMY, NORMAL, NORMAL}
		},
		/* hot */ {
			/* dry */ {SILTY, SILTY, SILTY, SILTY},
			/* moderate */ {NORMAL, SILTY, SILTY, CLAY},
			/* wet */ {LOAMY, LOAMY, NORMAL, CLAY}
		}
	};

	public static BlockState getPodzolFor(final Block block) {
		if (
			block == ModBlocks.silty_dirt
			|| block == ModBlocks.coarse_silty_dirt
			|| block == ModBlocks.silty_grass
			|| block == ModBlocks.silty_farmland
		) {
			return BlockStates.SILTY_PODZOL;
		}
		if (
			block == ModBlocks.loamy_dirt
			|| block == ModBlocks.coarse_loamy_dirt
			|| block == ModBlocks.loamy_grass
			|| block == ModBlocks.loamy_farmland
		) {
			return BlockStates.LOAMY_PODZOL;
		}
		if (
			block == ModBlocks.clay_dirt
			|| block == ModBlocks.coarse_clay_dirt
			|| block == ModBlocks.clay_grass
			|| block == ModBlocks.clay_farmland
		) {
			return BlockStates.CLAY_PODZOL;
		}
		return BlockStates.PODZOL;
	}

	public final String name;

	public final BlockState dirt;
	public final BlockState coarse_dirt;
	public final BlockState grass;
	public final BlockState mycelium;
	public final BlockState podzol;
	public final BlockState farmland;

	private SoilType(
		final String name,
		final BlockState dirt,
		final BlockState coarse_dirt,
		final BlockState grass,
		final BlockState mycelium,
		final BlockState podzol,
		final BlockState farmland
	) {
		this.name = name;

		this.dirt = dirt;
		this.coarse_dirt = coarse_dirt;
		this.grass = grass;
		this.mycelium = mycelium;
		this.podzol = podzol;
		this.farmland = farmland;
	}

	public @Nullable BlockState get(final @Nullable SoilIdx idx) {
		if (idx == null) {
			return null;
		}
		switch (idx) {
		case DIRT:
			return this.dirt;
		case COARSE_DIRT:
			return this.coarse_dirt;
		case GRASS:
			return this.grass;
		case MYCELIUM:
			return this.mycelium;
		case PODZOL:
			return this.podzol;
		case FARMLAND:
			return this.farmland;
		default:
			return null;
		}
	}
}
