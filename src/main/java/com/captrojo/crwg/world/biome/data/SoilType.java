package com.captrojo.crwg.world.biome.data;

import javax.annotation.Nullable;

import com.captrojo.crwg.block.SoilBlocks;
import com.captrojo.crwg.util.I18nUtil;
import com.captrojo.crwg.util.block.BlockMeta;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

import net.minecraft.init.Blocks;

public enum SoilType {
	SANDY_LOAM("sandy_loam", SoilBlocks.SANDY_LOAM),
	SANDY_CLAY("sandy_clay", SoilBlocks.SANDY_CLAY),
	SANDY_CLAY_LOAM("sandy_clay_loam", SoilBlocks.SANDY_CLAY_LOAM),
	LOAM("loam", SoilBlocks.LOAM),
	SILTY_LOAM("silty_loam", SoilBlocks.SILTY_LOAM),
	SILTY_CLAY_LOAM("silty_clay_loam", SoilBlocks.SILTY_CLAY_LOAM),
	SILTY_CLAY("silty_clay", SoilBlocks.SILTY_CLAY),
	CLAY_LOAM();

	public final String name;

	public final BlockMeta dirt;
	public final BlockMeta coarse_dirt;
	public final BlockMeta grass;
	public final BlockMeta mycelium;
	public final BlockMeta podzol;
	public final BlockMeta farmland;

	SoilType() {
		this.name = "clay_loam";
		this.dirt = new BlockMeta(Blocks.dirt, 0);
		this.coarse_dirt = new BlockMeta(Blocks.dirt, 1);
		this.grass = new BlockMeta(Blocks.grass);
		this.mycelium = new BlockMeta(Blocks.mycelium);
		this.podzol = new BlockMeta(Blocks.dirt, 2);
		this.farmland = new BlockMeta(Blocks.farmland);
	}

	SoilType(final String name, final SoilBlocks soil) {
		this.name = name;
		this.dirt = new BlockMeta(soil.dirt);
		this.coarse_dirt = new BlockMeta(soil.coarse_dirt);
		this.grass = new BlockMeta(soil.grass);
		this.mycelium = new BlockMeta(soil.mycelium);
		this.podzol = new BlockMeta(soil.podzol);
		this.farmland = new BlockMeta(soil.farmland);
		soil.soil_type = this;
	}

	public @Nullable BlockMeta get(final @Nullable SoilIdx idx) {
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

	@SideOnly(Side.CLIENT)
	public String getLocalizedName() {
		return I18nUtil.get("soil." + this.name + ".name");
	}

	@SideOnly(Side.CLIENT)
	public String getItemDesc() {
		return I18nUtil.get("soil." + this.name + ".item_desc");
	}
}
