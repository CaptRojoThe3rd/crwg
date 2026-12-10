package com.captrojo.crwg.world.biome.data;

import java.util.function.Supplier;

import javax.annotation.Nullable;

import com.captrojo.crwg.block.SoilBlocks;
import com.captrojo.crwg.util.I18nUtil;
import com.captrojo.crwg.util.block.BlockMeta;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.init.Blocks;

public enum SoilType {
	SANDY_LOAM("sandy_loam", 0.55F, 1.2F, () -> {
		return SoilBlocks.SANDY_LOAM;
	}),
	SANDY_CLAY("sandy_clay", 0.65F, 1.0F, () -> {
		return SoilBlocks.SANDY_CLAY;
	}),
	SANDY_CLAY_LOAM("sandy_clay_loam", 0.9F, 1.1F, () -> {
		return SoilBlocks.SANDY_CLAY_LOAM;
	}),
	LOAM("loam", 1.25F, 1.0F, () -> {
		return SoilBlocks.LOAM;
	}),
	SILTY_LOAM("silty_loam", 0.95F, 0.8F, () -> {
		return SoilBlocks.SILTY_LOAM;
	}),
	SILTY_CLAY_LOAM("silty_clay_loam", 0.9F, 0.75F, () -> {
		return SoilBlocks.SILTY_CLAY_LOAM;
	}),
	SILTY_CLAY("silty_clay", 0.8F, 0.65F, () -> {
		return SoilBlocks.SILTY_CLAY;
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
	private final Supplier<SoilBlocks> soil_block_sup;

	private BlockMeta dirt;
	private BlockMeta coarse_dirt;
	private BlockMeta grass;
	private BlockMeta mycelium;
	private BlockMeta podzol;
	private BlockMeta farmland;

	SoilType() {
		this.name = "clay_loam";
		this.fertility = 1.0F;
		this.reed_fertility = 0.7F;
		this.soil_block_sup = null;
		this.dirt = new BlockMeta(Blocks.dirt, 0);
		this.coarse_dirt = new BlockMeta(Blocks.dirt, 1);
		this.grass = new BlockMeta(Blocks.grass);
		this.mycelium = new BlockMeta(Blocks.mycelium);
		this.podzol = new BlockMeta(Blocks.dirt, 2);
		this.farmland = new BlockMeta(Blocks.farmland);
	}

	SoilType(
		final String name,
		final float fertility,
		final float reed_fertility,
		final Supplier<SoilBlocks> soil_block_sup
	) {
		this.name = name;
		this.fertility = fertility;
		this.reed_fertility = reed_fertility;
		this.soil_block_sup = soil_block_sup;
	}

	public void init() {
		if (this.soil_block_sup == null) {
			return;
		}
		SoilBlocks sb = this.soil_block_sup.get();
		sb.soil_type = this;
		this.dirt = new BlockMeta(sb.dirt);
		this.coarse_dirt = new BlockMeta(sb.coarse_dirt);
		this.grass = new BlockMeta(sb.grass);
		this.mycelium = new BlockMeta(sb.mycelium);
		this.podzol = new BlockMeta(sb.podzol);
		this.farmland = new BlockMeta(sb.farmland);
	}

	public float fertility() {
		return this.fertility;
	}

	public float reed_fertility() {
		return this.reed_fertility;
	}

	public BlockMeta dirt() {
		return this.dirt;
	}

	public BlockMeta coarse_dirt() {
		return this.coarse_dirt;
	}

	public BlockMeta grass() {
		return this.grass;
	}

	public BlockMeta mycelium() {
		return this.mycelium;
	}

	public BlockMeta podzol() {
		return this.podzol;
	}

	public BlockMeta farmland() {
		return this.farmland;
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
