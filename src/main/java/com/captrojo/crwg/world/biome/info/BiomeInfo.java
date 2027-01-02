package com.captrojo.crwg.world.biome.info;

import java.util.ArrayList;

import com.captrojo.crwg.config.ClientConfig;
import com.captrojo.crwg.util.i18n.I18nHlpr;

public class BiomeInfo {
	private static final ArrayList<BiomeInfo> INFO_LIST = new ArrayList<>();

	/* BASIC BIOMES */

	public static final BiomeInfo OCEAN = (new BiomeInfo(0x000, "ocean", 0x000070))
		.withClimate(0.5F, 0.5F);
	public static final BiomeInfo OCEAN_LUKEWARM = (new BiomeInfo(0x001, "lukewarm_ocean", 0x102070))
		.withClimate(0.6F, 0.5F)
		.withWaterColor(0xffffff, 0x45adf2);
	public static final BiomeInfo OCEAN_WARM = (new BiomeInfo(0x002, "warm_ocean", 0x204070))
		.withClimate(0.8F, 0.5F)
		.withWaterColor(0xffffff, 0x4ed5ee);
	public static final BiomeInfo OCEAN_COLD = (new BiomeInfo(0x003, "cold_ocean", 0x808060))
		.withClimate(0.3F, 0.5F)
		.withWaterColor(0xffffff, 0x3d57d6);
	public static final BiomeInfo OCEAN_FROZEN = (new BiomeInfo(0x004, "frozen_ocean", 0x181850))
		.withClimate(0.1F, 0.5F, DownfallType.SNOW)
		.withWaterColor(0xffffff, 0x174985);

	public static final BiomeInfo BEACH_FROZEN = (new BiomeInfo(0x005, "frozen_beach", 0xa2a284))
		.withClimate(0.0F, 0.4F, DownfallType.SNOW);
	public static final BiomeInfo BEACH_GRAVEL = (new BiomeInfo(0x006, "gravel_beach", 0xa3a392))
		.withClimate(0.2F, 0.4F);
	public static final BiomeInfo BEACH = (new BiomeInfo(0x007, "beach", 0xc6c66f))
		.withClimate(0.8F, 0.4F);
	public static final BiomeInfo BEACH_WARM = (new BiomeInfo(0x0f7, "warm_beach", 0xc9c94a))
		.withClimate(1.0F, 0.4F);
	public static final BiomeInfo BEACH_TROPICAL = (new BiomeInfo(0x008, "tropical_beach", 0xe9f46b))
		.withClimate(1.2F, 0.3F);
	public static final BiomeInfo BEACH_STONE = (new BiomeInfo(0x009, "stone_beach", 0x939382))
		.withClimate(0.8F, 0.4F);

	public static final BiomeInfo RIVER = (new BiomeInfo(0x00a, "river", 0x0000ff))
		.withClimate(0.5F, 0.5F);
	public static final BiomeInfo RIVER_FROZEN = (new BiomeInfo(0x00b, "frozen_river", 0x5050ff))
		.withClimate(0.0F, 0.5F, DownfallType.SNOW)
		.withWaterColor(0xffffff, 0x174985);
	public static final BiomeInfo RIVER_SWAMPY = (new BiomeInfo(0x00c, "swampy_river", 0x0040ff))
		.withClimate(0.6F, 0.7F)
		.withWaterColor(0x9ffc4e, 0x2f7f40);
	public static final BiomeInfo RIVER_DESERT = (new BiomeInfo(0x0fc, "desert_river", 0x00c3ff))
		.withClimate(1.5F, 0.0F, DownfallType.NONE)
		.withWaterColor(0xffffff, 0x3f76e4);

	public static final BiomeInfo LAKE = (new BiomeInfo(0x00d, "lake", 0x2020f0))
		.withClimate(0.5F, 0.5F);
	public static final BiomeInfo LAKE_FROZEN = (new BiomeInfo(0x00e, "frozen_lake", 0x4040f0))
		.withClimate(0.0F, 0.5F, DownfallType.SNOW);
	public static final BiomeInfo LAKE_DESERT = (new BiomeInfo(0x0fe, "desert_lake", 0x1f83ef))
		.withClimate(1.5F, 0.0F, DownfallType.NONE);

	public static final BiomeInfo OASIS = (new BiomeInfo(0x00f, "oasis", 0xc9f918))
		.withClimate(1.5F, 0.5F, DownfallType.NONE)
		.withWaterColor(0xffffff, 0x3f76e4);

	public static final BiomeInfo DARK_SWAMP = (new BiomeInfo(0x010, "dark_swamp", 0x07f9b2))
		.withClimate(0.8F, 0.9F)
		.withWaterColor(0xe0ffae, 0x617b64);
	/* reserved: mangrove swamp (011) */
	public static final BiomeInfo CYPRESS_SWAMP = (new BiomeInfo(0x012, "cypress_swamp", 0x07f9b2))
		.withClimate(0.8F, 0.9F)
		.withWaterColor(0x9ffc4e, 0x2f7f40);

	public static final BiomeInfo MARSH_Y = (new BiomeInfo(0x013, "marsh_y", 0x628440))
		.withClimate(0.45F, 0.65F)
		.withWaterColor(0xe0ffae, 0x617b64);
	public static final BiomeInfo MARSH_G = (new BiomeInfo(0x014, "marsh_g", 0x7b8440))
		.withClimate(0.45F, 0.7F)
		.withWaterColor(0xe0ffae, 0x617b64);
	/* reserved: marsh b () */
	/* reserved: salt marsh (015) */

	public static final BiomeInfo BOG_Y = (new BiomeInfo(0x016, "bog_y", 0x93852a))
		.withClimate(0.35F, 0.45F)
		.withWaterColor(0xe0ffae, 0x617b64);
	public static final BiomeInfo BOG_G = (new BiomeInfo(0x017, "bog_g", 0xc4d14f))
		.withClimate(0.35F, 0.5F)
		.withWaterColor(0xe0ffae, 0x617b64);
	/* reserved: bog b () */
	/* reserved: peat bog (018) */

	public static final BiomeInfo FEN_Y = (new BiomeInfo(0x019, "fen_y", 0xabb759))
		.withClimate(0.55F, 0.75F)
		.withWaterColor(0xe0ffae, 0x617b64);
	public static final BiomeInfo FEN_G = (new BiomeInfo(0x01a, "fen_g", 0x88b759))
		.withClimate(0.55F, 0.8F)
		.withWaterColor(0xe0ffae, 0x617b64);
	/* reserved: fen b () */

	public static final BiomeInfo GRASSLAND = (new BiomeInfo(0x01b, "grassland", 0x80ff50))
		.withClimate(0.8F, 0.4F);
	public static final BiomeInfo SUNFLOWER_PLAINS = (new BiomeInfo(0x01c, "sunflower_plains", 0x9aff68))
		.withClimate(0.8F, 0.4F);
	public static final BiomeInfo DRY_GRASSLAND = (new BiomeInfo(0x01d, "dry_grassland", 0xbde547))
		.withClimate(0.8F, 0.25F);
	public static final BiomeInfo COLD_GRASSLAND = (new BiomeInfo(0x01e, "cold_grassland", 0x5be572))
		.withClimate(0.4F, 0.4F);

	public static final BiomeInfo SPARSE_MOUNTAINS = (new BiomeInfo(0x01f, "sparse_temperate_mountains", 0x607060))
		.withClimate(0.6F, 0.5F);
	public static final BiomeInfo SPARSE_PLATEAU = (new BiomeInfo(0x020, "sparse_plateau", 0x607060))
		.withClimate(0.6F, 0.5F);

	public static final BiomeInfo OAK_CHAPARRAL = (new BiomeInfo(0x021, "oak_chaparral", 0x056621))
		.withClimate(0.7F, 0.6F);
	public static final BiomeInfo OAK_FOREST = (new BiomeInfo(0x022, "oak_forest", 0x056621))
		.withClimate(0.7F, 0.8F);
	public static final BiomeInfo FLOWER_CHAPARRAL = (new BiomeInfo(0x023, "flower_chaparral", 0x056621))
		.withClimate(0.7F, 0.633F);
	public static final BiomeInfo FLOWER_FOREST = (new BiomeInfo(0x024, "flower_forest", 0x056621))
		.withClimate(0.7F, 0.833F);

	public static final BiomeInfo DARK_OAK_FOREST = (new BiomeInfo(0x025, "dark_oak_forest", 0x40511a))
		.withClimate(0.7F, 0.8F);
	/* reserved: pale oak (026) */

	public static final BiomeInfo BIRCH_CHAPARRAL = (new BiomeInfo(0x027, "birch_chaparral", 0x307444))
		.withClimate(0.6F, 0.55F);
	public static final BiomeInfo BIRCH_FOREST = (new BiomeInfo(0x028, "birch_forest", 0x307444))
		.withClimate(0.6F, 0.65F);
	public static final BiomeInfo OLD_GROWTH_BIRCH_FOREST = (new BiomeInfo(0x029, "old_growth_birch_forest", 0x307444))
		.withClimate(0.6F, 0.65F);

	/* reserved: maple (02a, 02b, 02c) */
	/* reserved: ash (02d, 02e, 02f) */
	/* reserved: chestnut (030, 031, 032) */
	/* reserved: beech (033, 034, 035) */
	/* reserved: walnut (036, 037, 038) */

	/* reserved: cherry grove (039, 03a, 03b) */
	/* reserved: grove (03c, 03d, 03e) */

	public static final BiomeInfo STONY_PEAKS = (new BiomeInfo(0x03f, "stony_peaks", 0x606060))
		.withClimate(0.45F, 0.35F);
	public static final BiomeInfo MOUNTAINS = (new BiomeInfo(0x040, "mountains", 0x808080))
		.withClimate(0.25F, 0.55F);
	public static final BiomeInfo FROZEN_MOUNTAINS = (new BiomeInfo(0x041, "frozen_mountains", 0xa0a0c0))
		.withClimate(-0.55F, 0.55F, DownfallType.SNOW);

	public static final BiomeInfo GRAVEL_PLATEAU = (new BiomeInfo(0x042, "gravel_plateau", 0xa0a0a0))
		.withClimate(0.3F, 0.3F);
	public static final BiomeInfo SNOWY_PLATEAU = (new BiomeInfo(0x043, "snowy_plateau", 0xdfffff))
		.withClimate(-0.45F, 0.4F, DownfallType.SNOW);

	public static final BiomeInfo WASTELAND = (new BiomeInfo(0x044, "wasteland", 0x404040))
		.withClimate(0.4F, 0.0F);
	public static final BiomeInfo FROZEN_WASTELAND = (new BiomeInfo(0x045, "frozen_wasteland", 0xd7efef))
		.withClimate(-0.7F, 0.0F, DownfallType.SNOW);
	public static final BiomeInfo TUNDRA = (new BiomeInfo(0x046, "tundra", 0xc0f0f0))
		.withClimate(-0.15F, 0.4F, DownfallType.SNOW);
	public static final BiomeInfo ICE_SPIKES = (new BiomeInfo(0x047, "ice_spike_tundra", 0xb0e0f0))
		.withClimate(-0.25F, 0.6F, DownfallType.SNOW);

	public static final BiomeInfo SPRUCE_FOREST = (new BiomeInfo(0x048, "spruce_forest", 0x0b6659))
		.withClimate(0.35F, 0.7F);
	public static final BiomeInfo OLD_GROWTH_SPRUCE_FOREST = (new BiomeInfo(0x049, "old_growth_spruce_forest", 0x596651))
		.withClimate(0.35F, 0.85F);
	public static final BiomeInfo SNOWY_SPRUCE_FOREST = (new BiomeInfo(0x04a, "snowy_spruce_forest", 0x0b6659))
		.withClimate(-0.25F, 0.7F, DownfallType.SNOW);
	public static final BiomeInfo SNOWY_OLD_GROWTH_SPRUCE_FOREST = (new BiomeInfo(0x04b, "snowy_old_growth_spruce_forest", 0x596651))
		.withClimate(-0.25F, 0.85F, DownfallType.SNOW);

	public static final BiomeInfo PINE_FOREST = (new BiomeInfo(0x04c, "pine_forest", 0x0b663e))
		.withClimate(0.35F, 0.7F);
	public static final BiomeInfo OLD_GROWTH_PINE_FOREST = (new BiomeInfo(0x04d, "old_growth_pine_forest", 0x5e6650))
		.withClimate(0.35F, 0.85F);
	public static final BiomeInfo SNOWY_PINE_FOREST = (new BiomeInfo(0x04e, "snowy_pine_forest", 0x0b663e))
		.withClimate(-0.25F, 0.7F, DownfallType.SNOW);
	public static final BiomeInfo SNOWY_OLD_GROWTH_PINE_FOREST = (new BiomeInfo(0x04f, "snowy_old_growth_pine_forest", 0x5e6650))
		.withClimate(-0.25F, 0.85F, DownfallType.SNOW);

	public static final BiomeInfo CEDAR_FOREST = (new BiomeInfo(0x050, "cedar_forest", 0x226035))
		.withClimate(0.35F, 0.7F);
	public static final BiomeInfo OLD_GROWTH_CEDAR_FOREST = (new BiomeInfo(0x051, "old_growth_cedar_forest", 0x52664f))
		.withClimate(0.35F, 0.85F);
	public static final BiomeInfo SNOWY_CEDAR_FOREST = (new BiomeInfo(0x052, "snowy_cedar_forest", 0x226035))
		.withClimate(-0.25F, 0.7F, DownfallType.SNOW);
	public static final BiomeInfo SNOWY_OLD_GROWTH_CEDAR_FOREST = (new BiomeInfo(0x053, "snowy_old_growth_cedar_forest", 0x52664f))
		.withClimate(-0.25F, 0.85F, DownfallType.SNOW);

	/* reserved: redwood (054, 055, 056, 057) */
	/* reserved: fir (058, 059, 05a, 05b) */

	public static final BiomeInfo DESERT = (new BiomeInfo(0x05c, "desert", 0xfa9418))
		.withClimate(2.0F, 0.0F, DownfallType.NONE)
		.withWaterColor(0xffffff, 0x3f76e4);
	public static final BiomeInfo DESERT_MOUNTAINS = (new BiomeInfo(0x05d, "desert_mountains", 0xffd458))
		.withClimate(1.6F, 0.0F, DownfallType.NONE)
		.withWaterColor(0xffffff, 0x3f76e4);
	public static final BiomeInfo DESERT_PLATEAU = (new BiomeInfo(0x05e, "desert_plateau", 0xffc448))
		.withClimate(1.8F, 0.0F, DownfallType.NONE)
		.withWaterColor(0xffffff, 0x3f76e4);

	public static final BiomeInfo JUNGLE = (new BiomeInfo(0x05f, "jungle", 0x537b09))
		.withClimate(0.95F, 0.9F);
	public static final BiomeInfo JUNGLE_PLATEAU = (new BiomeInfo(0x060, "jungle_plateau", 0x93bb49))
		.withClimate(0.7F, 0.9F);

	public static final BiomeInfo SAVANNA = (new BiomeInfo(0x061, "savanna", 0xbdb25f))
		.withClimate(1.2F, 0.0F, DownfallType.NONE);
	public static final BiomeInfo SAVANNA_PLATEAU = (new BiomeInfo(0x062, "savanna_plateau", 0xa79d64))
		.withClimate(1.0F, 0.0F, DownfallType.NONE);

	public static final BiomeInfo SCRUBLAND = (new BiomeInfo(0x063, "scrubland", 0x8e8648))
		.withClimate(1.0F, 0.1F);

	/* MUSHROOM BIOMES */

	public static final BiomeInfo MUSHROOM_SHORE = (new BiomeInfo(0x100, "mushroom_beach", 0xa000ff))
		.withClimate(0.8F, 0.7F);
	public static final BiomeInfo MUSHROOM_MOUNTAINS = (new BiomeInfo(0x101, "mushroom_mountains", 0xe020e0))
		.withClimate(0.45F, 0.7F);
	public static final BiomeInfo MUSHROOM_PLATEAU = (new BiomeInfo(0x102, "mushroom_plateau", 0xe010e0))
		.withClimate(0.6F, 0.7F);

	public static final BiomeInfo MUSHROOM_DESERT = (new BiomeInfo(0x103, "mushroom_wasteland", 0xff00c0))
		.withClimate(1.5F, 0.5F);
	public static final BiomeInfo MUSHROOM_FIELD = (new BiomeInfo(0x104, "mushroom_field", 0xff00ff))
		.withClimate(0.8F, 0.7F);
	public static final BiomeInfo MUSHROOM_FOREST = (new BiomeInfo(0x105, "mushroom_forest", 0xd000d0))
		.withClimate(0.8F, 1.0F);
	public static final BiomeInfo MUSHROOM_TUNDRA = (new BiomeInfo(0x106, "mushroom_tundra", 0xff70ff))
		.withClimate(0.0F, 1.0F, DownfallType.SNOW);

	/* MAGICAL BIOMES */

	/* reserved: poplar (200, 201, 202) */
	/* reserved: autumn maple (203, 204, 205) */

	public static final BiomeInfo VIBRANT_FOREST = (new BiomeInfo(0x206, "vibrant_forest", 0x30c965))
		.withClimate(0.7F, 0.8F);
	public static final BiomeInfo ENCHANTED_FOREST = (new BiomeInfo(0x207, "enchanted_ash_forest", 0x80fcdd))
		.withClimate(0.5F, 0.7F);

	public static final BiomeInfo RAINBOW_FOREST = (new BiomeInfo(0x208, "rainbow_forest", 0x6de88f))
		.withClimate(0.9F, 0.9F);
	public static final BiomeInfo RAINBOW_JUNGLE = (new BiomeInfo(0x209, "rainbow_jungle", 0x6de8b4))
		.withClimate(0.9F, 1.0F);

	public static final BiomeInfo VIOLET_FOREST = (new BiomeInfo(0x20a, "violet_forest", 0x3c2a89))
		.withClimate(0.3F, 0.7F);
	public static final BiomeInfo OLD_GROWTH_VIOLET_FOREST = (new BiomeInfo(0x20b, "old_growth_violet_forest", 0x3e3663))
		.withClimate(0.3F, 0.85F);
	public static final BiomeInfo SNOWY_VIOLET_FOREST = (new BiomeInfo(0x20c, "snowy_violet_forest", 0x604faf))
		.withClimate(0.0F, 0.7F);
	public static final BiomeInfo SNOWY_OLD_GROWTH_VIOLET_FOREST = (new BiomeInfo(0x20d, "snowy_old_growth_violet_forest", 0x69628c))
		.withClimate(0.0F, 0.85F);

	/* reserved: flowery grassland (20e) */

	public static ArrayList<BiomeInfo> getInfoList() {
		return INFO_LIST;
	}

	public int id;
	public final String unlocalized_name;

	private int map_color;

	private float temperature;
	private float rainfall;
	private DownfallType downfall_type;

	private int water_color_classic = 0xffffff;
	private int water_color_modern = 0x3f76e4;

	private BiomeInfo(int default_id, String unlocalized_name, int map_color) {
		BiomeInfo.INFO_LIST.add(this);

		this.id = default_id;
		this.unlocalized_name = unlocalized_name;
		this.map_color = map_color;
	}

	private BiomeInfo withClimate(float temperature, float rainfall) {
		this.temperature = temperature;
		this.rainfall = rainfall;
		this.downfall_type = DownfallType.RAIN;
		return this;
	}

	private BiomeInfo withClimate(float temperature, float rainfall, DownfallType downfall_type) {
		this.temperature = temperature;
		this.rainfall = rainfall;
		this.downfall_type = downfall_type;
		return this;
	}

	private BiomeInfo withWaterColor(int classic, int modern) {
		this.water_color_classic = classic;
		this.water_color_modern = modern;
		return this;
	}

	public int map_color() {
		return this.map_color;
	}

	public float temperature() {
		return this.temperature;
	}

	public float rainfall() {
		return this.rainfall;
	}

	public DownfallType downfall_type() {
		return this.downfall_type;
	}

	public int getWaterColor() {
		return ClientConfig.modern_water_colors ? this.water_color_modern : this.water_color_classic;
	}

	public String getLocalizedName() {
		return I18nHlpr.get("biome." + this.unlocalized_name + ".name");
	}

	public static enum DownfallType {
		NONE,
		RAIN,
		SNOW
	}
}
