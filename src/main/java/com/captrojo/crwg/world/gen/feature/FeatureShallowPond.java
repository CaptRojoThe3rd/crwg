package com.captrojo.crwg.world.gen.feature;

import java.util.Random;

import com.github.bsideup.jabel.Desugar;

import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.gen.GenWorld;

import net.minecraft.block.Block;

import net.minecraftforge.common.util.ForgeDirection;

@Desugar
public record FeatureShallowPond(Block liquid) implements Feature {
	@Override
	public boolean generate(final GenWorld gw, final Random rand, final BlockPos origin) {
		for (int i = 0; i < 3; i++) {
			BlockPos c = Feature.randNearbyPos(gw, rand, origin, 4);
			for (BlockPos p : BlockPos.getAllInBox(c.offset(-4, -4, -4), c.offset(4, 4, 4))) {
				if (p.distanceSquared(c) > 20) {
					continue;
				}
				if (!gw.isAir(p.offset(ForgeDirection.UP))) {
					continue;
				}
				if (!gw.isSolidOrLiquid(p.offset(ForgeDirection.DOWN))) {
					continue;
				}
				if (!gw.isSolidOrLiquid(p.offset(ForgeDirection.NORTH))) {
					continue;
				}
				if (!gw.isSolidOrLiquid(p.offset(ForgeDirection.SOUTH))) {
					continue;
				}
				if (!gw.isSolidOrLiquid(p.offset(ForgeDirection.EAST))) {
					continue;
				}
				if (!gw.isSolidOrLiquid(p.offset(ForgeDirection.WEST))) {
					continue;
				}
				gw.setBlock(p, this.liquid);
			}
		}
		return true;
	}
}
