/**
 * CaptRojo's World Gen Mod
 * Copyright (C) 2026 CaptRojoThe3rd
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package com.captrojo.crwg.main;

import java.io.File;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.falsepattern.chunk.api.DataRegistry;

import com.captrojo.crwg.GeneratedTags;
import com.captrojo.crwg.block.ModBlocks;
import com.captrojo.crwg.compat.CubicFuncs;
import com.captrojo.crwg.compat.EHLFuncs;
import com.captrojo.crwg.compat.ICRWGFuncs;
import com.captrojo.crwg.compat.ModList;
import com.captrojo.crwg.config.BiomeConfig;
import com.captrojo.crwg.config.GeneralConfig;
import com.captrojo.crwg.config.ModConfig;
import com.captrojo.crwg.creativetab.TabBlocks;
import com.captrojo.crwg.creativetab.TabItems;
import com.captrojo.crwg.item.ModItems;
import com.captrojo.crwg.main.proxy.CommonProxy;
import com.captrojo.crwg.recipe.ModCraftingRecipes;
import com.captrojo.crwg.recipe.ModSmeltingRecipes;
import com.captrojo.crwg.tileentity.ModTileEntities;
import com.captrojo.crwg.util.block.BlockMetas;
import com.captrojo.crwg.util.block.BlockStates;
import com.captrojo.crwg.world.WorldTypeCRWG;
import com.captrojo.crwg.world.biome.ModBiomes;
import com.captrojo.crwg.world.biome.data.SoilMaps;
import com.captrojo.crwg.world.biome.data.SoilType;
import com.captrojo.crwg.world.chunk.ChunkDataMgr;
import com.captrojo.crwg.world.gen.WorldGenEventHandler;
import com.captrojo.crwg.world.gen.feature.FeatureGens;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.launchwrapper.Launch;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.WorldType;

import net.minecraftforge.common.MinecraftForge;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLConstructionEvent;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;

@Mod(
	modid = CRWG.MOD_ID,
	name = CRWG.NAME,
	version = CRWG.VERSION,
	acceptableRemoteVersions = CRWG.VERSIONS_ACCEPTED,
	acceptedMinecraftVersions = "[1.7.10]"
)
public class CRWG {
	public static final String MOD_ID = "crwg";
	public static final String NAME = "CaptRojo's World Gen";

//	public static final String VERSION = "v1.0.0";
//	public static final String VERSIONS_ACCEPTED = "v1.0.0*";
//	public static final String VERSION_NAME = "v1.0.0 (Build #0004)";
//	public static final String VERSION = "X0004";
//	public static final String VERSIONS_ACCEPTED = "X0004";
//	public static final String VERSION_NAME = "Build #0004";
	public static final String VERSION = GeneratedTags.VERSION;
	public static final String VERSIONS_ACCEPTED = GeneratedTags.VERSION;
	public static final String VERSION_NAME = GeneratedTags.VERSION;

	/* Given to ChunkAPI */
	public static final String DATA_VERSION = "0.0";

	public static final Logger LOG = LogManager.getLogger(MOD_ID);

	public static boolean is_dev_environment;
	public static ICRWGFuncs funcs;

	@SidedProxy(
		clientSide = "com.captrojo.crwg.main.proxy.ClientProxy",
		serverSide = "com.captrojo.crwg.main.proxy.ServerProxy"
	)
	public static CommonProxy proxy;

	public static String dir_config;

	public static final CreativeTabs TAB_BLOCKS = new TabBlocks();
	public static final CreativeTabs TAB_ITEMS = new TabItems();

	public static final DamageSource DMG_SRC_BUSH = new DamageSource("crwg.thornyBush");

	public static final WorldType WORLD_TYPE_CRWG = new WorldTypeCRWG("CRWG");

	public static String ident(String s) {
		if (s.contains(":")) {
			return s;
		}
		return MOD_ID + ":" + s;
	}

	public static ResourceLocation resource(String s) {
		return new ResourceLocation(ident(s));
	}

	@Mod.EventHandler
	public void construct(FMLConstructionEvent event) {
		is_dev_environment = (Boolean) Launch.blackboard.get("fml.deobfuscatedEnvironment");
	}

	@Mod.EventHandler
	public void preInit(FMLPreInitializationEvent event) {
		CRWG.LOG.info("CaptRojo's World Gen " + CRWG.VERSION_NAME);

		if (ModList.CUBIC_CHUNKS.isLoaded()) {
			CRWG.funcs = new CubicFuncs();
		} else {
			CRWG.funcs = new EHLFuncs();
		}
		CRWG.funcs.initYVals();

		CRWG.dir_config = event.getModConfigurationDirectory().getPath() + File.separator + "crwg";
		File f = new File(CRWG.dir_config);
		if (!f.exists()) {
			f.mkdirs();
		}
		ModConfig.load(new File(CRWG.dir_config + File.separator + "common.cfg"));
		GeneralConfig.init();
		BiomeConfig.init();
		ModConfig.save();

		ModBlocks.initBlocks();
		ModBlocks.registerBlocks();
		ModItems.initItems();
		ModItems.registerItems();

		ModTileEntities.registerTileEntities();

		MinecraftForge.TERRAIN_GEN_BUS.register(WorldGenEventHandler.INSTANCE);

		MinecraftForge.EVENT_BUS.register(CommonGeneralEventHandler.INSTANCE);
		FMLCommonHandler.instance().bus().register(CommonGeneralEventHandler.INSTANCE);

		proxy.preInit(event);
	}

	@Mod.EventHandler
	public void init(FMLInitializationEvent event) {
		BlockStates.fixGTNHLib();
		BlockStates.init();
		BlockMetas.init();

		ModCraftingRecipes.registerRecipes();
		ModSmeltingRecipes.registerRecipes();

		FeatureGens.init();

		SoilType.initAll();
		SoilMaps.init();

		ModBiomes.registerBiomes();
		ModBiomes.initBiomeTypes();

		DataRegistry.registerDataManager(new ChunkDataMgr(), 0);

		proxy.init(event);
	}

	@Mod.EventHandler
	public void postInit(FMLPostInitializationEvent event) {
		proxy.postInit(event);
	}
}
