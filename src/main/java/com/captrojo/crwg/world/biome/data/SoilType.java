package com.captrojo.crwg.world.biome.data;

import java.util.function.Supplier;

import javax.annotation.Nullable;

import com.captrojo.crwg.block.ModSoilBlocks;
import com.captrojo.crwg.util.block.ConstBlockMeta;
import com.captrojo.crwg.util.i18n.I18nHlpr;

import net.minecraft.init.Blocks;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

public enum SoilType {
	SANDY_LOAM("sandy_loam", 0.55F, 1.2F, true, () -> {
		return ModSoilBlocks.SANDY_LOAM;
	}),
	SANDY_CLAY("sandy_clay", 0.65F, 1.0F, true, () -> {
		return ModSoilBlocks.SANDY_CLAY;
	}),
	SANDY_CLAY_LOAM("sandy_clay_loam", 0.9F, 1.1F, false, () -> {
		return ModSoilBlocks.SANDY_CLAY_LOAM;
	}),
	LOAM("loam", 1.25F, 1.0F, false, () -> {
		return ModSoilBlocks.LOAM;
	}),
	SILTY_LOAM("silty_loam", 0.95F, 0.8F, false, () -> {
		return ModSoilBlocks.SILTY_LOAM;
	}),
	SILTY_CLAY_LOAM("silty_clay_loam", 0.9F, 0.75F, false, () -> {
		return ModSoilBlocks.SILTY_CLAY_LOAM;
	}),
	SILTY_CLAY("silty_clay", 0.8F, 0.65F, false, () -> {
		return ModSoilBlocks.SILTY_CLAY;
	}),
	CLAY_LOAM();

	public static void initAll() {
		for (SoilType st : SoilType.values()) {
			st.init();
		}
	}

	public final String name;
	private final float fertility;
	private final float reed_fertility;
	private final boolean is_desert_like;
	private final Supplier<ModSoilBlocks> soil_block_sup;

	private ConstBlockMeta dirt;
	private ConstBlockMeta coarse_dirt;
	private ConstBlockMeta grass;
	private ConstBlockMeta mycelium;
	private ConstBlockMeta podzol;
	private ConstBlockMeta farmland;

	SoilType() {
		this.name = "clay_loam";
		this.fertility = 1.0F;
		this.reed_fertility = 0.7F;
		this.is_desert_like = false;
		this.soil_block_sup = null;
		this.dirt = new ConstBlockMeta(Blocks.dirt, 0);
		this.coarse_dirt = new ConstBlockMeta(Blocks.dirt, 1);
		this.grass = new ConstBlockMeta(Blocks.grass);
		this.mycelium = new ConstBlockMeta(Blocks.mycelium);
		this.podzol = new ConstBlockMeta(Blocks.dirt, 2);
		this.farmland = new ConstBlockMeta(Blocks.farmland);
	}

	SoilType(
		String name,
		float fertility,
		float reed_fertility,
		boolean is_desert_like,
		Supplier<ModSoilBlocks> soil_block_sup
	) {
		this.name = name;
		this.fertility = fertility;
		this.reed_fertility = reed_fertility;
		this.is_desert_like = is_desert_like;
		this.soil_block_sup = soil_block_sup;
	}

	public void init() {
		if (this.soil_block_sup == null) {
			return;
		}
		ModSoilBlocks sb = this.soil_block_sup.get();
		sb.soil_type = this;
		this.dirt = new ConstBlockMeta(sb.dirt);
		this.coarse_dirt = new ConstBlockMeta(sb.coarse_dirt);
		this.grass = new ConstBlockMeta(sb.grass);
		this.mycelium = new ConstBlockMeta(sb.mycelium);
		this.podzol = new ConstBlockMeta(sb.podzol);
		this.farmland = new ConstBlockMeta(sb.farmland);
	}

	public float fertility() {
		return this.fertility;
	}

	public float reed_fertility() {
		return this.reed_fertility;
	}

	public boolean is_desert_like() {
		return this.is_desert_like;
	}

	public ConstBlockMeta dirt() {
		return this.dirt;
	}

	public ConstBlockMeta coarse_dirt() {
		return this.coarse_dirt;
	}

	public ConstBlockMeta grass() {
		return this.grass;
	}

	public ConstBlockMeta mycelium() {
		return this.mycelium;
	}

	public ConstBlockMeta podzol() {
		return this.podzol;
	}

	public ConstBlockMeta farmland() {
		return this.farmland;
	}

	public @Nullable ConstBlockMeta get(@Nullable SoilIdx idx) {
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
		return I18nHlpr.get("soil." + this.name + ".name");
	}

	@SideOnly(Side.CLIENT)
	public String getItemDesc() {
		return I18nHlpr.get("soil." + this.name + ".item_desc");
	}
}
