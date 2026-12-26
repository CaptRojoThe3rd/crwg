package com.captrojo.crwg.util.block;

import com.captrojo.crwg.block.ModBlocks;
import com.gtnewhorizon.gtnhlib.blockstate.core.BlockState;
import com.gtnewhorizon.gtnhlib.blockstate.core.BlockStatePool;
import com.gtnewhorizon.gtnhlib.blockstate.properties.IntegerBlockProperty;
import com.gtnewhorizon.gtnhlib.blockstate.registry.BlockPropertyRegistry;

import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public abstract class BlockStates {
	public static BlockState DIRT;
	public static BlockState COARSE_DIRT;
	public static BlockState GRASS;
	public static BlockState MYCELIUM;
	public static BlockState PODZOL;
	public static BlockState FARMLAND;

	public static BlockState STONE;
	public static BlockState GRAVEL;

	public static BlockState SAND;
	public static BlockState RED_SAND;
	public static BlockState ORANGE_SAND;

	public static BlockState SANDSTONE;
	public static BlockState ORANGE_SANDSTONE;

	public static BlockState WATER;
	public static BlockState ICE;
	public static BlockState PACKED_ICE;
	public static BlockState SNOW_BLOCK;

	public static void init() {
		DIRT = BlockPropertyRegistry.getBlockState(Blocks.dirt, 0);
		COARSE_DIRT = BlockPropertyRegistry.getBlockState(Blocks.dirt, 1);
		GRASS = BlockPropertyRegistry.getBlockState(Blocks.grass, 0);
		MYCELIUM = BlockPropertyRegistry.getBlockState(Blocks.mycelium, 0);
		PODZOL = BlockPropertyRegistry.getBlockState(Blocks.dirt, 2);
		FARMLAND = BlockPropertyRegistry.getBlockState(Blocks.farmland, 0);

		STONE = BlockPropertyRegistry.getBlockState(Blocks.stone, 0);
		GRAVEL = BlockPropertyRegistry.getBlockState(Blocks.gravel, 0);

		SAND = BlockPropertyRegistry.getBlockState(Blocks.sand, 0);
		RED_SAND = BlockPropertyRegistry.getBlockState(Blocks.sand, 1);
		ORANGE_SAND = BlockPropertyRegistry.getBlockState(ModBlocks.orange_sand, 0);

		SANDSTONE = BlockPropertyRegistry.getBlockState(Blocks.sandstone, 0);
		ORANGE_SANDSTONE = BlockPropertyRegistry.getBlockState(ModBlocks.orange_sandstone, 0);

		WATER = BlockPropertyRegistry.getBlockState(Blocks.water, 0);
		ICE = BlockPropertyRegistry.getBlockState(Blocks.ice, 0);
		PACKED_ICE = BlockPropertyRegistry.getBlockState(Blocks.packed_ice, 0);
		SNOW_BLOCK = BlockPropertyRegistry.getBlockState(Blocks.snow, 0);
	}

	public static BlockState getState(
		final BlockStatePool pool, final World world, final int x, final int y, final int z
	) {
		return BlockPropertyRegistry.getBlockState(pool, world, x, y, z);
	}

	public static void fixGTNHLib() {
		/* GTNH forgot about podzol and coarse dirt... Fair enough; metablocks
		 * are stupid anyway. Maybe I should write a mod to get rid of them.
		 */
		BlockPropertyRegistry.registerProperty(Blocks.dirt, IntegerBlockProperty.meta("type", 0b11, 0));
	}
}
