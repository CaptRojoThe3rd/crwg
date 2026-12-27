package com.captrojo.crwg.main;

import com.captrojo.crwg.compat.EHLFuncs;
import com.captrojo.crwg.world.WorldChunkManagerCRWG;
import com.captrojo.crwg.world.biome.data.SoilMaps;
import com.captrojo.crwg.world.biome.data.SoilType;

import net.minecraft.block.Block;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.world.World;
import net.minecraft.world.biome.WorldChunkManager;

import net.minecraftforge.event.entity.player.UseHoeEvent;

import cpw.mods.fml.common.eventhandler.Event.Result;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.PlayerEvent;
import cpw.mods.fml.common.gameevent.TickEvent;

public class CommonEvents {
	public static CommonEvents instance;

	private static void makeFarmland(
		final World world,
		final int x, final int y, final int z,
		final Block farmland,
		final int meta
	) {
		world.playSoundEffect(
			(double) x + 0.5,
			(double) y + 0.5,
			(double) z + 0.5,
			farmland.stepSound.getStepResourcePath(),
			(farmland.stepSound.getVolume() + 1.0f) / 2.0f,
			farmland.stepSound.getPitch() * 0.8f
		);
		if (!world.isRemote) {
			world.setBlock(x, y, z, farmland, meta, 3);
		}
	}

	@SubscribeEvent
	public void onHoeUse(final UseHoeEvent event) {
		final World world = event.world;
		final int x = event.x, y = event.y, z = event.z;

		final Block block = world.getBlock(event.x, event.y, event.z);
		
		SoilType st = SoilMaps.BLOCK_TO_SOIL_MAP.get(block);
		if (st == null || st == SoilType.CLAY_LOAM) {
			return;
		}

		if (block == st.farmland().block()) {
			return;
		}
		if (block == st.coarse_dirt().block()) {
			makeFarmland(world, x, y, z, st.dirt().block(), 0);
			event.setResult(Result.ALLOW);
			return;
		}
		makeFarmland(world, x, y, z, st.farmland().block(), 0);
		event.setResult(Result.ALLOW);
	}

	@SubscribeEvent
	public void onPlayerLoggedInEvent(final PlayerEvent.PlayerLoggedInEvent event) {
		if (event.player.worldObj.isRemote) {
			return;
		}
		WorldChunkManager wcm = event.player.worldObj.getWorldChunkManager();
		if (wcm instanceof WorldChunkManagerCRWG) {
			event.player.addChatMessage(
				new ChatComponentText("§7Loaded world with CaptRojo's World Gen " + CRWG.VERSION_NAME)
			);
			if (CRWG.funcs instanceof EHLFuncs) {
				event.player.addChatMessage(
					new ChatComponentText("§7Please caution the poor extended height limit code.")
				);
			}
		}
	}

	@SubscribeEvent
	public void onServerTickEvent(final TickEvent.ServerTickEvent event) {
		long time_ms = MinecraftServer.getSystemTimeMillis();
		if (event.phase == TickEvent.Phase.START) {
			PerformanceInfo.onTickStart(time_ms);
		} else if (event.phase == TickEvent.Phase.END) {
			PerformanceInfo.onTickEnd(time_ms);
		}
	}
}
