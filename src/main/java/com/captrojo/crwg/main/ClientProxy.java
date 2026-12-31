package com.captrojo.crwg.main;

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
import com.captrojo.crwg.tileentity.TESignCRWG;

import net.minecraftforge.client.ClientCommandHandler;

import cpw.mods.fml.client.registry.ClientRegistry;
import cpw.mods.fml.client.registry.RenderingRegistry;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ClientProxy extends CommonProxy {
	@Override
	public void preInit(final FMLPreInitializationEvent event) {
		super.preInit(event);

		ModConfig.load(new File(CRWG.dir_config + File.separator + "client.cfg"));
		ClientConfig.init();
		ModConfig.save();
	}

	@Override
	public void init(final FMLInitializationEvent event) {
		super.init(event);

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
	public CommonGeneralEventHandler getGeneralEventHandler() {
		return new ClientGeneralEventHandler();
	}
}
