package com.captrojo.crwg.world.chunk;

import java.nio.ByteBuffer;
import java.util.Arrays;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

import com.captrojo.crwg.main.CRWG;
import com.captrojo.crwg.mixins.interfaces.ChunkCRWG;
import com.falsepattern.chunk.api.DataManager;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.chunk.Chunk;

public class ChunkDataMgr implements DataManager.ChunkDataManager, DataManager.PacketDataManager {
	@Override
	public String domain() {
		return CRWG.MOD_ID;
	}

	@Override
	public String id() {
		return "CRWG";
	}

	@Override
	public @Nonnull String version() {
		return CRWG.DATA_VERSION;
	}

	@Override
	public @Nullable String newInstallDescription() {
		return "CRWG chunk data. Stores things like biome type, soil type, and land type.";
	}

	@Override
	public @Nonnull String uninstallMessage() {
		return "CRWG uninstalled, this world probably shouldn't be loaded";
	}

	@Override
	public @Nullable String versionChangeMessage(final String prior_version) {
		return null;
	}

	@Override
	public void writeChunkToNBT(final Chunk chunk, final NBTTagCompound nbt) {
		ChunkCRWG chunk_crwg = (ChunkCRWG) chunk;

		nbt.setIntArray("SurfDataA", chunk_crwg.crwg$getSurfDataMapA());
		nbt.setIntArray("GndHeightMap", chunk_crwg.crwg$getGndHeightMap());
	}

	@Override
	public void readChunkFromNBT(final Chunk chunk, final NBTTagCompound nbt) {
		ChunkCRWG chunk_crwg = (ChunkCRWG) chunk;

		int[] map_a = nbt.getIntArray("SurfDataA");
		if (map_a == null || map_a.length == 0) {
			map_a = new int[256];
		}
		chunk_crwg.crwg$setSurfDataMapA(map_a);

		int[] gnd_height_map = nbt.getIntArray("GndHeightMap");
		if (gnd_height_map == null || gnd_height_map.length == 0) {
			gnd_height_map = new int[256];
		}
		chunk_crwg.crwg$setGndHeightMap(gnd_height_map);
	}

	@Override
	public void cloneChunk(final Chunk from, final Chunk to) {
		ChunkCRWG from_crwg = (ChunkCRWG) from;
		ChunkCRWG to_crwg = (ChunkCRWG) to;

		to_crwg.crwg$setSurfDataMapA(Arrays.copyOf(from_crwg.crwg$getSurfDataMapA(), 256));
		to_crwg.crwg$setGndHeightMap(Arrays.copyOf(from_crwg.crwg$getGndHeightMap(), 256));
	}

	@Override
	public int maxPacketSize() {
		if (CRWG.TEST_MODE) {
			return 16 * 16 * 4 * 2;
		}
		return 16 * 16 * 4;
	}

	@Override
	public void writeToBuffer(
		final Chunk chunk, final int subchunk_mask, final boolean force_update, final ByteBuffer buf
	) {
		ChunkCRWG chunk_crwg = (ChunkCRWG) chunk;

		int[] surf_data_map_a = chunk_crwg.crwg$getSurfDataMapA();
		for (int i = 0; i < 256; i++) {
			buf.putInt(surf_data_map_a[i]);
		}

		if (CRWG.TEST_MODE) {
			int[] gnd_height_map = chunk_crwg.crwg$getGndHeightMap();
			for (int i = 0; i < 256; i++) {
				buf.putInt(gnd_height_map[i]);
			}
		}
	}

	@Override
	public void readFromBuffer(
		final Chunk chunk, final int subchunk_mask, final boolean force_update, final ByteBuffer buf
	) {
		ChunkCRWG chunk_crwg = (ChunkCRWG) chunk;

		int[] surf_data_map_a = chunk_crwg.crwg$getSurfDataMapA();
		for (int i = 0; i < 256; i++) {
			surf_data_map_a[i] = buf.getInt();
		}

		if (CRWG.TEST_MODE) {
			int[] gnd_height_map = chunk_crwg.crwg$getGndHeightMap();
			for (int i = 0; i < 256; i++) {
				gnd_height_map[i] = buf.getInt();
			}
		}
	}
}
