package com.captrojo.crwg.world.gen.feature;

import java.util.Random;

import com.captrojo.crwg.block.SoilBlocks;
import com.captrojo.crwg.util.block.BlockChecks;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.data.SoilType;
import com.captrojo.crwg.world.gen.GenWorld;

import net.minecraft.block.Block;
import net.minecraft.world.gen.feature.WorldGenerator;

import net.minecraftforge.common.util.ForgeDirection;

public interface Feature {
	boolean generate(GenWorld gw, Random rand, BlockPos origin);

	interface WorldGenFeature extends Feature {
		@Override
		default boolean generate(final GenWorld gw, final Random rand, final BlockPos origin) {
			return ((WorldGenerator) this).generate(
				gw.world(), rand, origin.x, origin.y, origin.z
			);
		}
	}

	public static int getRounds(final Random rand, final int half_rounds) {
		return rand.nextInt(half_rounds) + rand.nextInt(half_rounds);
	}

	public static BlockPos randNearbyPos(
		final GenWorld gw, final Random rand, final BlockPos pos, final int rad
	) {
		BlockPos pos2 = pos.offset(
			rand.nextInt(rad) - rand.nextInt(rad), pos.y, rand.nextInt(rad) - rand.nextInt(rad)
		);
		return pos2;
	}

	public static BlockPos randNearbyGndedPos(final GenWorld gw, final Random rand, final BlockPos pos) {
		BlockPos pos2 = pos.offset(
			rand.nextInt(8) - rand.nextInt(8), 0, rand.nextInt(8) - rand.nextInt(8)
		);
		gw.getPutGndHeight(pos2);
		return pos2;
	}

	public static BlockPos randAdjacentPos(final Random rand, final BlockPos pos) {
		return pos.offset(ForgeDirection.values()[rand.nextInt(4) + 2]);
	}

	public static void placePodzolAt2x2Tree(final GenWorld gw, final Random rand, final BlockPos pos) {
		placePodzolSquare(gw, rand, pos.offset(-1, 0, -1));
		placePodzolSquare(gw, rand, pos.offset(2, 0, -1));
		placePodzolSquare(gw, rand, pos.offset(-1, 0, 2));
		placePodzolSquare(gw, rand, pos.offset(2, 0, 2));

		for (int i = 0; i < 5; i++) {
			int p = rand.nextInt(64);
			int x = p & 7;
			int z = p >> 3;
			if (x == 0 || x == 7 || z == 0 || z == 7) {
				placePodzolSquare(gw, rand, pos.offset(x - 3, 0, z - 3));
			}
		}
	}

	public static void placePodzolSquare(final GenWorld gw, final Random rand, final BlockPos pos) {
		for (int x = -2; x <= 2; x++) {
			for (int z = -2; z <= 2; z++) {
				for (int y = -3; y <= 2; y++) {
					BlockPos pos2 = pos.offset(x, y, z);
					if (!gw.isAir(pos2.up())) {
						continue;
					}
					Block block = gw.getBlock(pos2);
					if (!BlockChecks.isGrass(block) && !BlockChecks.isAnyDirt(block)) {
						continue;
					}
					SoilType type = SoilBlocks.getSoilTypeFromBlock(block);
					gw.setBlock(pos2, type.podzol());
					break;
				}
			}
		}
	}
}
