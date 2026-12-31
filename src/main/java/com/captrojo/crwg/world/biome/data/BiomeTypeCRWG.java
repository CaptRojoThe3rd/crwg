package com.captrojo.crwg.world.biome.data;

import java.util.Arrays;

import com.captrojo.crwg.world.biome.ModBiomes;
import com.captrojo.crwg.world.gen.data.GConst;

import net.minecraft.world.biome.BiomeGenBase;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

/**
 * Vanilla's four types are far too limiting.
 */
public enum BiomeTypeCRWG {
	NULL("Null", GConst.TEMPERATE, GConst.MODERATE, GConst.BASIC, WetlandType.SWAMP),

	/* BASIC BIOME TYPES */

	MESA("Mesa", GConst.HOT, GConst.DRY, GConst.BASIC, WetlandType.OASIS),

	HOT_DESERT("Hot Desert", GConst.HOT, GConst.DRY, GConst.BASIC, WetlandType.OASIS),
	SAVANNA("Savanna", GConst.HOT, GConst.DRY, GConst.BASIC, WetlandType.MARSH),
	SCRUBLAND("Scrubland", GConst.WARM, GConst.MODERATE, GConst.BASIC, WetlandType.MARSH),
	TROPICAL_FOREST("Tropical Forest", GConst.WARM, GConst.WET, GConst.BASIC, WetlandType.SWAMP),
	RAINFOREST("Rainforest", GConst.WARM, GConst.WET, GConst.BASIC, WetlandType.SWAMP),

	WASTELAND("Wasteland", GConst.TEMPERATE, GConst.DRY, GConst.BASIC, WetlandType.MARSH),

	DESERT("Desert", GConst.WARM, GConst.DRY, GConst.BASIC, WetlandType.MARSH),
	DRY_GRASSLAND("Dry Grassland", GConst.TEMPERATE, GConst.DRY, GConst.BASIC, WetlandType.MARSH),
	GRASSLAND("Grassland", GConst.TEMPERATE, GConst.MODERATE, GConst.BASIC, WetlandType.SWAMP),
	CHAPARRAL("Chaparral", GConst.TEMPERATE, GConst.MODERATE, GConst.BASIC, WetlandType.SWAMP),
	DECIDUOUS_FOREST("Deciduous Forest", GConst.TEMPERATE, GConst.WET, GConst.BASIC, WetlandType.SWAMP),
	DENSE_DECIDUOUS_FOREST("Dense Deciduous Forest", GConst.TEMPERATE, GConst.WET, GConst.BASIC, WetlandType.SWAMP),

	COLD_GRASSLAND("Cold Grassland", GConst.COLD, GConst.DRY, GConst.BASIC, WetlandType.BOG),
	BOREAL_FOREST("Boreal Forest", GConst.COLD, GConst.MODERATE, GConst.BASIC, WetlandType.FEN),
	DENSE_BOREAL_FOREST("Dense Boreal Forest", GConst.COLD, GConst.WET, GConst.BASIC, WetlandType.FEN),

	SNOWY_BOREAL_FOREST("Snowy Boreal Forest", GConst.FROZEN, GConst.MODERATE, GConst.BASIC, WetlandType.BOG),
	SNOWY_DENSE_BOREAL_FOREST("Snowy Dense Boreal Forest", GConst.FROZEN, GConst.WET, GConst.BASIC, WetlandType.FEN),

	FROZEN_WASTELAND("Frozen Wasteland", GConst.FROZEN, GConst.DRY, GConst.BASIC, WetlandType.BOG),
	TUNDRA("Tundra", GConst.FROZEN, GConst.MODERATE, GConst.BASIC, WetlandType.BOG),

	/* MAGICAL BIOME TYPES */

	LANAYRU("Coral Land", GConst.WARM, GConst.WET, GConst.MAGICAL, WetlandType.MARSH),
	COLORFUL_RAINFOREST("Colorful Rainforest", GConst.WARM, GConst.WET, GConst.MAGICAL, WetlandType.SWAMP),

	VIBRANT_FOREST("Vibrant Forest", GConst.TEMPERATE, GConst.WET, GConst.SEMI_MAGICAL, WetlandType.SWAMP),

	COLORFUL_BOREAL_FOREST("Colorful Boreal Forest", GConst.COLD, GConst.MODERATE, GConst.MAGICAL, WetlandType.FEN),
	COLORFUL_DENSE_BOREAL_FOREST("Colorful Dense Boreal Forest", GConst.COLD, GConst.WET, GConst.MAGICAL, WetlandType.FEN),

	COLORFUL_SNOWY_BOREAL_FOREST("Colorful Snowy Boreal Forest", GConst.FROZEN, GConst.MODERATE, GConst.MAGICAL, WetlandType.BOG),
	COLORFUL_SNOWY_DENSE_BOREAL_FOREST("Colorful Snowy Dense Boreal Forest", GConst.FROZEN, GConst.WET, GConst.MAGICAL, WetlandType.FEN),

	SPECIAL_TUNDRA("Special Tundra", GConst.FROZEN, GConst.WET, GConst.SEMI_MAGICAL, WetlandType.BOG),

	/* MUSHROOM BIOME TYPES */

	MUSHROOM_DESERT("Mushroom Desert", GConst.HOT, GConst.DRY, GConst.MUSHROOM, WetlandType.MUSHSHROOM),
	MUSHROOM_FIELD("Mushroom Field", GConst.TEMPERATE, GConst.DRY, GConst.MUSHROOM, WetlandType.MUSHSHROOM),
	MUSHROOM_FOREST("Mushroom Forest", GConst.TEMPERATE, GConst.WET, GConst.MUSHROOM, WetlandType.MUSHSHROOM),
	MUSHROOM_TUNDRA("Mushroom Tundra", GConst.FROZEN, GConst.MODERATE, GConst.MUSHROOM, WetlandType.MUSHSHROOM);

	public final String name;
	public final int s_temp;
	public final int s_rain;
	public final int s_awesome;
	public final WetlandType wetland_type;

	private BiomeGroup[] biomes_groups;

	BiomeTypeCRWG(
		final String name,
		final int simple_temp,
		final int simple_rain,
		final int simple_awesome,
		final WetlandType wetland_type
	) {
		this.name = name;
		this.s_temp = simple_temp;
		this.s_rain = simple_rain;
		this.s_awesome = simple_awesome;
		this.wetland_type = wetland_type;
	}

	public BiomeGenBase getBiome(final LandType land_type, final int species) {
		if (this.biomes_groups == null) {
			return ModBiomes.ocean;
		}
		BiomeGroup group = this.biomes_groups[species % this.biomes_groups.length];
		return group.getFromLandType(land_type);
	}

	public void add(final BiomeGroup group) {
		if (this.biomes_groups == null) {
			this.biomes_groups = new BiomeGroup[1];
		} else {
			this.biomes_groups = Arrays.copyOf(this.biomes_groups, this.biomes_groups.length + 1);
		}
		this.biomes_groups[this.biomes_groups.length - 1] = group;
	}

	public void addGroupOf(
		final BiomeGenBase plains, final BiomeGenBase mountains, final BiomeGenBase plateau
	) {
		this.add(new BiomeGroup(plains, mountains, plateau));
	}

	@SideOnly(Side.CLIENT)
	public String getLocalizedName() {
		/* TODO: implement */
		return this.name;
	}

	public static BiomeTypeCRWG next(final BiomeTypeCRWG type) {
		int o = type.ordinal() + 1;
		return values()[(o >= values().length) ? 1 : o];
	}
}
