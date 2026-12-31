package com.captrojo.crwg.world.customization;

import com.captrojo.crwg.main.CRWG;
import com.captrojo.crwg.world.biome.data.BiomeTypeCRWG;
import com.captrojo.crwg.world.biome.data.LandType;

import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.ReportedException;

public final class ModWorldCustomizationOptns {
	public LandTypeMode land_mode;
	public LandType land_type;
	public BiomeTypeMode biome_mode;
	public BiomeTypeCRWG biome_type;
	public boolean enable_caves;

	public ModWorldCustomizationOptns() {
		this.land_mode = LandTypeMode.NORMAL;
		this.land_type = LandType.LOWLANDS;
		this.biome_mode = BiomeTypeMode.NORMAL;
		this.biome_type = BiomeTypeCRWG.GRASSLAND;
		this.enable_caves = true;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append(this.land_mode.ordinal());
		if (this.land_mode == LandTypeMode.SINGLE) {
			sb.append(',');
			sb.append(this.land_type.ordinal());
		}
		sb.append(',');
		sb.append(this.biome_mode.ordinal());
		if (this.biome_mode == BiomeTypeMode.SINGLE) {
			sb.append(',');
			sb.append(this.biome_type.ordinal());
		}
		sb.append(',');
		sb.append(this.enable_caves ? 'y' : 'n');
		return sb.toString();
	}

	public static ModWorldCustomizationOptns fromString(final String str) {
		ModWorldCustomizationOptns optns = new ModWorldCustomizationOptns();

		if (str == null || str.equals("")) {
			CRWG.LOG.warn("No CRWG world customization settings found, using defaults");
			return optns;
		}

		int idx = 0;
		int expected_len = 3;

		String[] strs = str.split(",");
		if (strs.length < expected_len) {
			throw crash(str, "Missing settings", null);
		}

		try {
			int lt_mode = Integer.parseInt(strs[idx]);
			optns.land_mode = LandTypeMode.values()[lt_mode];
		} catch (Throwable t) {
			throw crash(str, "Invalid land type mode", t);
		}
		idx++;

		if (optns.land_mode == LandTypeMode.SINGLE) {
			expected_len++;
			if (strs.length < expected_len) {
				throw crash(str, "Missing settings (selection for single land type)", null);
			}
			try {
				int land_type = Integer.parseInt(strs[idx]);
				optns.land_type = LandType.values()[land_type];
			} catch (Throwable t) {
				throw crash(str, "Invalid land type", t);
			}
			idx++;
		}

		try {
			int bt_mode = Integer.parseInt(strs[idx]);
			optns.biome_mode = BiomeTypeMode.values()[bt_mode];
		} catch (Throwable t) {
			throw crash(str, "Invalid biome type mode", t);
		}
		idx++;

		if (optns.biome_mode == BiomeTypeMode.SINGLE) {
			expected_len++;
			if (strs.length < expected_len) {
				throw crash(str, "Missing settings (selection for single biome type)", null);
			}
			try {
				int biome_type = Integer.parseInt(strs[idx]);
				optns.biome_type = BiomeTypeCRWG.values()[biome_type];
			} catch (Throwable t) {
				throw crash(str, "Invalid biome type", t);
			}
			idx++;
		}

		optns.enable_caves = strs[idx].equals("y");
		idx++;

		return optns;
	}

	private static ReportedException crash(
		final String optn_str, final String message, final Throwable cause
	) {
		CrashReport report = CrashReport.makeCrashReport(
			(cause != null) ? new IllegalArgumentException(cause) : new IllegalArgumentException(),
			"Failed to parse CRWG world customization settings: " + message
		);
		CrashReportCategory cat = report.makeCategory("Customization Options");
		cat.addCrashSection("Options string", optn_str);
		return new ReportedException(report);
	}
}
