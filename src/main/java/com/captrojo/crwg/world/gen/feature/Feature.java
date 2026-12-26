package com.captrojo.crwg.world.gen.feature;

import java.util.Random;

import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.gen.GenWorld;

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
}
