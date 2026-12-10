package com.captrojo.crwg.world.biome.info;

import java.util.ArrayList;

import com.captrojo.crwg.util.I18nUtil;

public class BiomeInfo {
	private static final ArrayList<BiomeInfo> INFO_LIST = new ArrayList<>();

	/* BASIC BIOMES */

	public static final BiomeInfo OCEAN = (new BiomeInfo(0x000, "ocean", 0x000070));
	public static final BiomeInfo OCEAN_LUKEWARM = (new BiomeInfo(0x001, "lukewarm_ocean", 0x102070));
	public static final BiomeInfo OCEAN_WARM = (new BiomeInfo(0x002, "warm_ocean", 0x204070));
	public static final BiomeInfo OCEAN_COLD = (new BiomeInfo(0x003, "cold_ocean", 0x808060));
	public static final BiomeInfo OCEAN_FROZEN = (new BiomeInfo(0x004, "frozen_ocean", 0x181850));

	public static final BiomeInfo BEACH_FROZEN = (new BiomeInfo(0x005, "frozen_beach", 0xa2a284));
	public static final BiomeInfo BEACH_GRAVEL = (new BiomeInfo(0x006, "gravel_beach", 0xa3a392));
	public static final BiomeInfo BEACH = (new BiomeInfo(0x007, "beach", 0xc6c66f));
	public static final BiomeInfo BEACH_TROPICAL = (new BiomeInfo(0x008, "tropical_beach", 0xe9f46b));

	public static final BiomeInfo RIVER = (new BiomeInfo(0x009, "river", 0x0000ff));
	public static final BiomeInfo RIVER_FROZEN = (new BiomeInfo(0x00a, "frozen_river", 0x5050ff));
	public static final BiomeInfo RIVER_SWAMPY = (new BiomeInfo(0x00b, "swampy_river", 0x0040ff));

	public static final BiomeInfo LAKE = (new BiomeInfo(0x00c, "lake", 0x2020f0));
	public static final BiomeInfo LAKE_FROZEN = (new BiomeInfo(0x00d, "frozen_lake", 0x4040f0));

	public static final BiomeInfo OASIS = (new BiomeInfo(0x00e, "oasis", 0xc9f918));

	public static final BiomeInfo DARK_SWAMP = (new BiomeInfo(0x00f, "dark_swamp", 0x07f9b2));
	/* reserved: mangrove swamp (010) */
	public static final BiomeInfo CYPRESS_SWAMP = (new BiomeInfo(0x011, "cypress_swamp", 0x07f9b2));

	public static final BiomeInfo MARSH_G = (new BiomeInfo(0x012, "marsh_g", 0x7b8440));
	public static final BiomeInfo MARSH_Y = (new BiomeInfo(0x013, "marsh_y", 0x628440));

	public static final BiomeInfo BOG_G = (new BiomeInfo(0x014, "bog_g", 0xc4d14f));
	public static final BiomeInfo BOG_Y = (new BiomeInfo(0x015, "bog_y", 0x93852a));
	/* reserved: peat bog (016) */

	public static final BiomeInfo FEN_G = (new BiomeInfo(0x017, "fen_g", 0x88b759));
	public static final BiomeInfo FEN_Y = (new BiomeInfo(0x018, "fen_y", 0xabb759));

	public static final BiomeInfo GRASSLAND = (new BiomeInfo(0x019, "grassland", 0x80ff50));
	public static final BiomeInfo SUNFLOWER_PLAINS = (new BiomeInfo(0x01a, "sunflower_plains", 0x9aff68));
	public static final BiomeInfo DRY_GRASSLAND = (new BiomeInfo(0x01b, "dry_grassland", 0xbde547));
	public static final BiomeInfo COLD_GRASSLAND = (new BiomeInfo(0x01c, "cold_grassland", 0x5be572));

	public static final BiomeInfo SPARSE_MOUNTAINS = (new BiomeInfo(0x01d, "sparse_temperate_mountains", 0x607060));
	public static final BiomeInfo SPARSE_PLATEAU = (new BiomeInfo(0x01e, "sparse_plateau", 0x607060));

	public static final BiomeInfo OAK_CHAPARRAL = (new BiomeInfo(0x01f, "oak_chaparral", 0x056621));
	public static final BiomeInfo OAK_FOREST = (new BiomeInfo(0x020, "oak_forest", 0x056621));
	public static final BiomeInfo FLOWER_CHAPARRAL = (new BiomeInfo(0x021, "flower_chaparral", 0x056621));
	public static final BiomeInfo FLOWER_FOREST = (new BiomeInfo(0x022, "flower_forest", 0x056621));

	public static final BiomeInfo DARK_OAK_FOREST = (new BiomeInfo(0x023, "dark_oak_forest", 0x40511a));
	/* reserved: pale oak (024) */

	public static final BiomeInfo BIRCH_CHAPARRAL = (new BiomeInfo(0x025, "birch_chaparral", 0x307444));
	public static final BiomeInfo BIRCH_FOREST = (new BiomeInfo(0x026, "birch_forest", 0x307444));
	public static final BiomeInfo OLD_GROWTH_BIRCH_FOREST = (new BiomeInfo(0x027, "old_growth_birch_forest", 0x307444));

	/* reserved: maple (028, 029, 02a) */
	/* reserved: ash (02b, 02c, 02d) */
	/* reserved: chestnut (02e, 02f, 030) */
	/* reserved: beech (031, 032, 033) */
	/* reserved: walnut (034, 035, 036) */

	/* reserved: cherry grove (037, 038, 039) */
	/* reserved: grove (03a, 03b, 03c) */

	public static final BiomeInfo STONY_PEAKS = (new BiomeInfo(0x03d, "stony_peaks", 0x606060));
	public static final BiomeInfo MOUNTAINS = (new BiomeInfo(0x03e, "mountains", 0x808080));
	public static final BiomeInfo FROZEN_MOUNTAINS = (new BiomeInfo(0x03f, "frozen_mountains", 0xa0a0c0));

	public static final BiomeInfo GRAVEL_PLATEAU = (new BiomeInfo(0x040, "gravel_plateau", 0xa0a0a0));
	public static final BiomeInfo SNOWY_PLATEAU = (new BiomeInfo(0x041, "snowy_plateau", 0xdfffff));

	public static final BiomeInfo WASTELAND = (new BiomeInfo(0x042, "wasteland", 0x404040));
	public static final BiomeInfo FROZEN_WASTELAND = (new BiomeInfo(0x043, "frozen_wasteland", 0xd7efef));
	public static final BiomeInfo TUNDRA = (new BiomeInfo(0x044, "tundra", 0xc0f0f0));
	public static final BiomeInfo ICE_SPIKES = (new BiomeInfo(0x045, "ice_spike_tundra", 0xb0e0f0));

	public static final BiomeInfo SPRUCE_FOREST = (new BiomeInfo(0x046, "spruce_forest", 0x0b6659));
	public static final BiomeInfo OLD_GROWTH_SPRUCE_FOREST = (new BiomeInfo(0x047, "old_growth_spruce_forest", 0x596651));
	public static final BiomeInfo SNOWY_SPRUCE_FOREST = (new BiomeInfo(0x048, "snowy_spruce_forest", 0x0b6659));
	public static final BiomeInfo SNOWY_OLD_GROWTH_SPRUCE_FOREST = (new BiomeInfo(0x049, "snowy_old_growth_spruce_forest", 0x596651));

	public static final BiomeInfo PINE_FOREST = (new BiomeInfo(0x04a, "pine_forest", 0x0b663e));
	public static final BiomeInfo OLD_GROWTH_PINE_FOREST = (new BiomeInfo(0x04b, "old_growth_pine_forest", 0x5e6650));
	public static final BiomeInfo SNOWY_PINE_FOREST = (new BiomeInfo(0x04c, "snowy_pine_forest", 0x0b663e));
	public static final BiomeInfo SNOWY_OLD_GROWTH_PINE_FOREST = (new BiomeInfo(0x04d, "snowy_old_growth_pine_forest", 0x5e6650));

	public static final BiomeInfo CEDAR_FOREST = (new BiomeInfo(0x04e, "cedar_forest", 0x226035));
	public static final BiomeInfo OLD_GROWTH_CEDAR_FOREST = (new BiomeInfo(0x04f, "old_growth_cedar_forest", 0x52664f));
	public static final BiomeInfo SNOWY_CEDAR_FOREST = (new BiomeInfo(0x050, "snowy_cedar_forest", 0x226035));
	public static final BiomeInfo SNOWY_OLD_GROWTH_CEDAR_FOREST = (new BiomeInfo(0x051, "snowy_old_growth_cedar_forest", 0x52664f));

	/* reserved: redwood (052, 053, 054, 055) */
	/* reserved: fir (056, 057, 058, 059) */

	public static final BiomeInfo DESERT = (new BiomeInfo(0x05a, "desert", 0xfa9418));
	public static final BiomeInfo DESERT_MOUNTAINS = (new BiomeInfo(0x05b, "desert_mountains", 0xffd458));
	public static final BiomeInfo DESERT_PLATEAU = (new BiomeInfo(0x05c, "desert_plateau", 0xffc448));

	public static final BiomeInfo JUNGLE = (new BiomeInfo(0x05d, "jungle", 0x537b09));
	public static final BiomeInfo JUNGLE_PLATEAU = (new BiomeInfo(0x05e, "jungle_plateau", 0x93bb49));

	public static final BiomeInfo SAVANNA = (new BiomeInfo(0x05f, "savanna", 0xbdb25f));
	public static final BiomeInfo SAVANNA_PLATEAU = (new BiomeInfo(0x060, "savanna_plateau", 0xa79d64));

	public static final BiomeInfo SCRUBLAND = (new BiomeInfo(0x061, "scrubland", 0x8e8648));

	/* MUSHROOM BIOMES */

	public static final BiomeInfo MUSHROOM_SHORE = (new BiomeInfo(0x100, "mushroom_beach", 0xa000ff));
	public static final BiomeInfo MUSHROOM_MOUNTAINS = (new BiomeInfo(0x101, "mushroom_mountains", 0xe020e0));
	public static final BiomeInfo MUSHROOM_PLATEAU = (new BiomeInfo(0x102, "mushroom_plateau", 0xe010e0));

	public static final BiomeInfo MUSHROOM_DESERT = (new BiomeInfo(0x103, "mushroom_wasteland", 0xff00c0));
	public static final BiomeInfo MUSHROOM_FIELD = (new BiomeInfo(0x104, "mushroom_field", 0xff00ff));
	public static final BiomeInfo MUSHROOM_FOREST = (new BiomeInfo(0x105, "mushroom_forest", 0xd000d0));
	public static final BiomeInfo MUSHROOM_TUNDRA = (new BiomeInfo(0x106, "mushroom_tundra", 0xff70ff));

	/* MAGICAL BIOMES */

	/* reserved: poplar (200, 201, 202) */
	/* reserved: autumn maple (203, 204, 205) */

	public static final BiomeInfo VIBRANT_FOREST = (new BiomeInfo(0x206, "vibrant_forest", 0x30c965));
	public static final BiomeInfo ENCHANTED_FOREST = (new BiomeInfo(0x207, "enchanted_ash_forest", 0x80fcdd));

	public static final BiomeInfo RAINBOW_FOREST = (new BiomeInfo(0x208, "rainbow_forest", 0x6de88f));
	public static final BiomeInfo RAINBOW_JUNGLE = (new BiomeInfo(0x209, "rainbow_jungle", 0x6de8b4));

	public static final BiomeInfo VIOLET_FOREST = (new BiomeInfo(0x20a, "violet_forest", 0x3c2a89));
	public static final BiomeInfo OLD_GROWTH_VIOLET_FOREST = (new BiomeInfo(0x20b, "old_growth_violet_forest", 0x3e3663));
	public static final BiomeInfo SNOWY_VIOLET_FOREST = (new BiomeInfo(0x20c, "snowy_violet_forest", 0x604faf));
	public static final BiomeInfo SNOWY_OLD_GROWTH_VIOLET_FOREST = (new BiomeInfo(0x20d, "snowy_old_growth_violet_forest", 0x69628c));

	/* reserved: flowery grassland (20e) */
	
	public static ArrayList<BiomeInfo> getInfoList() {
		return INFO_LIST;
	}

	public int id;
	public final String unlocalized_name;
	public final int color;

	private BiomeInfo(final int default_id, final String unlocalized_name, final int color) {
		BiomeInfo.INFO_LIST.add(this);

		this.id = default_id;
		this.unlocalized_name = unlocalized_name;
		this.color = color;
	}

	public String getLocalizedName() {
		return I18nUtil.get("biome." + this.unlocalized_name + ".name");
	}
}
