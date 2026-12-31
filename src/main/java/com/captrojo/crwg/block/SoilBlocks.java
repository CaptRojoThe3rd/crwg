package com.captrojo.crwg.block;

import javax.annotation.Nullable;

import com.captrojo.crwg.block.data.SoilBlock;
import com.captrojo.crwg.item.ItemSoilBlock;
import com.captrojo.crwg.main.CRWG;
import com.captrojo.crwg.world.biome.data.SoilType;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;

public enum SoilBlocks {
	/* Vanilla dirt is clay loam */
	SANDY_LOAM("sandy_loam", 0.5F, SoilType.SANDY_LOAM),
	SANDY_CLAY("sandy_clay", 0.55F, SoilType.SANDY_CLAY),
	SANDY_CLAY_LOAM("sandy_clay_loam", 0.5F, SoilType.SANDY_CLAY_LOAM),
	LOAM("loam", 0.5F, SoilType.LOAM),
	SILTY_LOAM("silty_loam", 0.5F, SoilType.SILTY_LOAM),
	SILTY_CLAY_LOAM("silty_clay_loam", 0.55F, SoilType.SILTY_CLAY_LOAM),
	SILTY_CLAY("silty_clay", 0.55F, SoilType.SILTY_CLAY);

	public static @Nullable SoilType getSoilTypeFromBlock(final Block block) {
		if (block instanceof SoilBlock) {
			return ((SoilBlock) block).getSoilType();
		}
		if (block == Blocks.dirt || block == Blocks.grass || block == Blocks.mycelium || block == Blocks.farmland) {
			return SoilType.CLAY_LOAM;
		}
		return null;
	}

	public final Block dirt;
	public final Block coarse_dirt;
	public final Block grass;
	public final Block mycelium;
	public final Block podzol;
	public final Block farmland;

	public SoilType soil_type;

	SoilBlocks(final String name, final float hardness, final SoilType soil_type) {
		this.dirt = (new BlockDirtCRWG(name + "_dirt", Material.ground, soil_type, false))
			.setHardness(hardness)
			.setBlockTextureName(CRWG.ident("soil/" + name + "_dirt"));
		this.coarse_dirt = (new BlockDirtCRWG(name + "_coarse_dirt", Material.ground, soil_type, true))
			.setHardness(hardness)
			.setBlockTextureName(CRWG.ident("soil/" + name + "_coarse_dirt"));
		this.grass = (new BlockGrassCRWG(name + "_grass", this.dirt, soil_type))
			.setHardness(hardness)
			.setBlockTextureName(CRWG.ident("soil/" + name + "_grass"));
		this.mycelium = (new BlockMyceliumCRWG(name + "_mycelium", this.dirt, soil_type))
			.setHardness(hardness)
			.setBlockTextureName(CRWG.ident("soil/" + name + "_mycelium"));
		this.podzol = (new BlockPodzol(name + "_podzol", this.grass, soil_type))
			.setHardness(hardness)
			.setBlockTextureName(CRWG.ident("soil/" + name + "_podzol"));
		this.farmland = (new BlockFarmlandCRWG(name + "_farmland", this.dirt, soil_type))
			.setHardness(hardness)
			.setBlockTextureName(CRWG.ident("soil/" + name + "_farmland"));
	}

	void registerBlocks() {
		SoilType.initAll();
		ModBlocks.registerBlock(this.dirt, new ItemSoilBlock(this.dirt, this.soil_type));
		ModBlocks.registerBlock(this.coarse_dirt, new ItemSoilBlock(this.coarse_dirt, this.soil_type));
		ModBlocks.registerBlock(this.grass, new ItemSoilBlock(this.grass, this.soil_type));
		ModBlocks.registerBlock(this.mycelium, new ItemSoilBlock(this.mycelium, this.soil_type));
		ModBlocks.registerBlock(this.podzol, new ItemSoilBlock(this.podzol, this.soil_type));
		ModBlocks.registerBlock(this.farmland, new ItemSoilBlock(this.farmland, this.soil_type));
	}
}
