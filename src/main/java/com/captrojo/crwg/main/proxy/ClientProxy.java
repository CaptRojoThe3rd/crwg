package com.captrojo.crwg.main.proxy;

import java.io.File;

import com.captrojo.crwg.client.render.block.Render2x2FloorPlant;
import com.captrojo.crwg.client.render.block.RenderDoublePlant;
import com.captrojo.crwg.client.render.block.RenderFloorPlant;
import com.captrojo.crwg.client.render.block.RenderGrassCRWG;
import com.captrojo.crwg.client.render.block.RenderPlant;
import com.captrojo.crwg.client.render.block.RenderSnowedPlant;
import com.captrojo.crwg.client.render.block.RenderSoilCauldron;
import com.captrojo.crwg.client.render.tileentity.RenderTESignCRWG;
import com.captrojo.crwg.config.ClientConfig;
import com.captrojo.crwg.config.ModConfig;
import com.captrojo.crwg.main.CRWG;
import com.captrojo.crwg.main.ClientGeneralEventHandler;
import com.captrojo.crwg.main.CommandFlightSpeed;
import com.captrojo.crwg.main.CommandResetPerformanceInfo;
import com.captrojo.crwg.main.CommonGeneralEventHandler;
import com.captrojo.crwg.tileentity.TESignCRWG;
import com.captrojo.crwg.util.i18n.I18nHlpr;
import com.captrojo.crwg.util.i18n.I18nHlprClient;
import com.captrojo.crwg.util.i18n.I18nHlprClientDev;

import net.minecraft.world.biome.BiomeGenBase;

import net.minecraftforge.client.ClientCommandHandler;

import cpw.mods.fml.client.registry.ClientRegistry;
import cpw.mods.fml.client.registry.RenderingRegistry;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ClientProxy extends CommonProxy {
	@Override
	public void preInit(FMLPreInitializationEvent event) {
		ModConfig.load(new File(CRWG.dir_config + File.separator + "client.cfg"));
		ClientConfig.init();
		ModConfig.save();
	}

	@Override
	public void init(FMLInitializationEvent event) {
		if (ClientConfig.cmd_flight_speed) {
			ClientCommandHandler.instance.registerCommand(new CommandFlightSpeed());
		}
		if (ClientConfig.cmd_reset_perf_info) {
			ClientCommandHandler.instance.registerCommand(new CommandResetPerformanceInfo());
		}

		ClientRegistry.bindTileEntitySpecialRenderer(TESignCRWG.class, new RenderTESignCRWG());

		RenderDoublePlant renderdoubleplant = new RenderDoublePlant();
		RenderingRegistry.registerBlockHandler(renderdoubleplant);
		RenderingRegistry.registerBlockHandler(new RenderGrassCRWG());
		RenderingRegistry.registerBlockHandler(new RenderFloorPlant());
		RenderingRegistry.registerBlockHandler(new Render2x2FloorPlant());
		RenderingRegistry.registerBlockHandler(new RenderPlant());
		RenderingRegistry.registerBlockHandler(new RenderSnowedPlant(renderdoubleplant));
		RenderingRegistry.registerBlockHandler(new RenderSoilCauldron());
	}

	@Override
	public void postInit(FMLPostInitializationEvent event) {
		if (ClientConfig.modern_water_colors) {
			for (BiomeGenBase biome : BiomeGenBase.getBiomeGenArray()) {
				if (biome == null) {
					continue;
				} else if (biome.waterColorMultiplier == 0xffffff) {
					biome.waterColorMultiplier = 0x3f76e4;
				} else if (biome.waterColorMultiplier == 0xe0ffae) {
					biome.waterColorMultiplier = 0x617b64;
				}
			}
		}
	}

	@Override
	public CommonGeneralEventHandler getGeneralEventHandler() {
		return new ClientGeneralEventHandler();
	}

	@Override
	public I18nHlpr getI18nHlpr() {
		return CRWG.is_dev_environment ? (new I18nHlprClientDev()) : (new I18nHlprClient());
	}
}
