package com.captrojo.crwg.world.biome.data;

import java.util.HashMap;
import java.util.Map;

import net.minecraft.block.Block;

public abstract class SoilMaps {
	/* [s_temp][s_rain][species] */
	public static final SoilType[][][] SOIL_TYPE_MAP = {
		/* frozen */ {
			/* dry */ {
				SoilType.SANDY_CLAY_LOAM,
				SoilType.SANDY_CLAY_LOAM,
				SoilType.SILTY_LOAM,
				SoilType.SILTY_LOAM,
				SoilType.SILTY_CLAY_LOAM,
				SoilType.SILTY_CLAY_LOAM,
				SoilType.SILTY_CLAY_LOAM,
				SoilType.CLAY_LOAM
			},
			/* moderate */ {
				SoilType.SILTY_LOAM,
				SoilType.SILTY_LOAM,
				SoilType.LOAM,
				SoilType.CLAY_LOAM,
				SoilType.CLAY_LOAM,
				SoilType.SILTY_CLAY_LOAM,
				SoilType.SILTY_CLAY_LOAM,
				SoilType.SILTY_CLAY
			},
			/* wet */ {
				SoilType.SILTY_LOAM,
				SoilType.LOAM,
				SoilType.CLAY_LOAM,
				SoilType.CLAY_LOAM,
				SoilType.CLAY_LOAM,
				SoilType.SILTY_CLAY_LOAM,
				SoilType.SILTY_CLAY,
				SoilType.SILTY_CLAY
			}
		},
		/* cold */ {
			/* dry */ {
				SoilType.SILTY_LOAM,
				SoilType.SILTY_LOAM,
				SoilType.SILTY_CLAY_LOAM,
				SoilType.SILTY_CLAY_LOAM,
				SoilType.SANDY_CLAY_LOAM,
				SoilType.CLAY_LOAM,
				SoilType.CLAY_LOAM,
				SoilType.SILTY_CLAY
			},
			/* moderate */ {
				SoilType.SILTY_LOAM,
				SoilType.LOAM,
				SoilType.LOAM,
				SoilType.CLAY_LOAM,
				SoilType.CLAY_LOAM,
				SoilType.SILTY_CLAY_LOAM,
				SoilType.SILTY_CLAY_LOAM,
				SoilType.SILTY_CLAY
			},
			/* wet */ {
				SoilType.CLAY_LOAM,
				SoilType.CLAY_LOAM,
				SoilType.CLAY_LOAM,
				SoilType.LOAM,
				SoilType.SILTY_CLAY_LOAM,
				SoilType.SILTY_CLAY_LOAM,
				SoilType.SILTY_CLAY,
				SoilType.SILTY_CLAY
			}
		},
		/* temperate */ {
			/* dry */ {
				SoilType.SANDY_LOAM,
				SoilType.SANDY_CLAY_LOAM,
				SoilType.SANDY_CLAY_LOAM,
				SoilType.CLAY_LOAM,
				SoilType.CLAY_LOAM,
				SoilType.SANDY_CLAY,
				SoilType.SANDY_CLAY,
				SoilType.SILTY_LOAM
			},
			/* moderate */ {
				SoilType.LOAM,
				SoilType.LOAM,
				SoilType.CLAY_LOAM,
				SoilType.CLAY_LOAM,
				SoilType.SANDY_CLAY_LOAM,
				SoilType.SILTY_CLAY_LOAM,
				SoilType.SILTY_LOAM,
				SoilType.SILTY_CLAY
			},
			/* wet */ {
				SoilType.LOAM,
				SoilType.LOAM,
				SoilType.CLAY_LOAM,
				SoilType.CLAY_LOAM,
				SoilType.SILTY_CLAY_LOAM,
				SoilType.SILTY_CLAY_LOAM,
				SoilType.SILTY_CLAY,
				SoilType.SILTY_CLAY
			}
		},
		/* warm */ {
			/* dry */ {
				SoilType.SANDY_LOAM,
				SoilType.SANDY_LOAM,
				SoilType.SILTY_LOAM,
				SoilType.SILTY_LOAM,
				SoilType.SANDY_CLAY_LOAM,
				SoilType.SANDY_CLAY_LOAM,
				SoilType.SANDY_CLAY_LOAM,
				SoilType.SANDY_CLAY
			},
			/* moderate */ {
				SoilType.SANDY_LOAM,
				SoilType.SANDY_CLAY_LOAM,
				SoilType.LOAM,
				SoilType.CLAY_LOAM,
				SoilType.CLAY_LOAM,
				SoilType.SILTY_LOAM,
				SoilType.SILTY_CLAY_LOAM,
				SoilType.SILTY_CLAY_LOAM
			},
			/* wet */ {
				SoilType.LOAM,
				SoilType.LOAM,
				SoilType.SILTY_LOAM,
				SoilType.SILTY_CLAY_LOAM,
				SoilType.CLAY_LOAM,
				SoilType.CLAY_LOAM,
				SoilType.CLAY_LOAM,
				SoilType.SILTY_CLAY
			}
		},
		/* hot */ {
			/* dry */ {
				SoilType.SANDY_LOAM,
				SoilType.SANDY_LOAM,
				SoilType.SANDY_LOAM,
				SoilType.SANDY_CLAY_LOAM,
				SoilType.SANDY_CLAY_LOAM,
				SoilType.SILTY_LOAM,
				SoilType.SANDY_CLAY,
				SoilType.SANDY_CLAY
			},
			/* moderate */ {
				SoilType.SANDY_LOAM,
				SoilType.SANDY_LOAM,
				SoilType.SANDY_CLAY_LOAM,
				SoilType.SANDY_CLAY_LOAM,
				SoilType.SANDY_CLAY,
				SoilType.SANDY_CLAY,
				SoilType.SILTY_LOAM,
				SoilType.LOAM,
			},
			/* wet */ {
				SoilType.SANDY_LOAM,
				SoilType.SANDY_CLAY_LOAM,
				SoilType.LOAM,
				SoilType.LOAM,
				SoilType.SILTY_LOAM,
				SoilType.SILTY_CLAY_LOAM,
				SoilType.CLAY_LOAM,
				SoilType.CLAY_LOAM
			}
		}
	};

	public static final Map<Block, SoilType> BLOCK_TO_SOIL_MAP = new HashMap<>();

	public static void init() {
		for (SoilType st : SoilType.values()) {
			BLOCK_TO_SOIL_MAP.put(st.dirt().block(), st);
			BLOCK_TO_SOIL_MAP.put(st.coarse_dirt().block(), st);
			BLOCK_TO_SOIL_MAP.put(st.grass().block(), st);
			BLOCK_TO_SOIL_MAP.put(st.mycelium().block(), st);
			BLOCK_TO_SOIL_MAP.put(st.podzol().block(), st);
			BLOCK_TO_SOIL_MAP.put(st.farmland().block(), st);
		}
	}
}
