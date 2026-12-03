package com.captrojo.crwg.compat;

import com.captrojo.crwg.mixins.interfaces.ChunkCRWG;
import com.captrojo.crwg.util.YVals;
import com.captrojo.crwg.world.gen.data.GenArrays;
import com.falsepattern.endlessids.mixin.helpers.ChunkBiomeHook;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;

public class CubicFuncs implements ICRWGFuncs {
	@Override
	public Chunk createChunkFromArrays(
		final World world,
		final int chunk_x, final int chunk_z,
		final Block[] ablock,
		final short[] ameta,
		final BiomeGenBase[] abiome,
		final short[] abiomeid,
		final GenArrays arrays
	) {
		Chunk chunk = new Chunk(world, chunk_x, chunk_z);
		int height = ablock.length / 256;
		ExtendedBlockStorage[] aebs = new ExtendedBlockStorage[height >> 4];

		for (int x = 0; x < 16; x++) {
			for (int z = 0; z < 16; z++) {
				int xz = x | (z << 4);
				for (int y = 0; y < height; y++) {
					int idx = xz | (y << 8);

					Block block = ablock[idx];
					if (block == null || block == Blocks.air) {
						continue;
					}

					int chunk_y = y >> 4;
					if (aebs[chunk_y] == null) {
						aebs[chunk_y] = new ExtendedBlockStorage(chunk_y << 4 - YVals.NEG_CHUNK_Y_OFFS, true);
					}

					aebs[chunk_y].func_150818_a(x, y & 0xf, z, ablock[idx]);
					aebs[chunk_y].setExtBlockMetadata(x, y & 0xf, z, ameta[idx]);
				}
			}
		}

		chunk.setStorageArrays(aebs);
		((ChunkBiomeHook) (Object) chunk).setBiomeShortArray(abiomeid);

		arrays.addDataToChunk((ChunkCRWG) (Object) chunk);

		chunk.generateSkylightMap();
		return chunk;
	}

	@Override
	public boolean isWithinWorld(final int x, final int y, final int z) {
		if (!this.isWithinWorld(x, z)) {
			return false;
		}
		if (y < YVals.MIN_Y_LVL || y > YVals.MAX_Y_LVL) {
			return false;
		}
		return true;
	}

	@Override
	public boolean isWithinWorld(final int x, final int z) {
		if (-30_000_000 > x || x >= 30_000_000) {
			return false;
		}
		if (-30_000_000 > z || z >= 30_000_000) {
			return false;
		}
		return true;
	}

	@Override
	public void initYVals() {
		YVals.MIN_Y_LVL = -64;
		YVals.MAX_Y_LVL = 447;
		YVals.SEA_LVL_Y = 64;

		YVals.MIN_H_LVL = 0;
		YVals.MAX_H_LVL = 511;
		YVals.SEA_LVL_H = 127;

		YVals.BOTTOM_H_LVL = 0;
		YVals.MIN_CAVE_H_LVL = 0;
		YVals.MAX_CAVE_H_LVL = 320;
		YVals.EXT_CAVE_H = 0;

		YVals.CHUNK_HEIGHT = 512;
		YVals.SUBCHUNK_COUNT = 32;
		YVals.MIN_CHUNK_Y = -4;
		YVals.MAX_CHUNK_Y = 27;
	}
}
