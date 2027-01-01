package com.captrojo.crwg.world.biome.decoration.util;

import java.util.Random;

import com.github.bsideup.jabel.Desugar;

import com.captrojo.crwg.util.position.BlockPos;

@Desugar
public record DecoCoords(Random rand, int x0, int z0, int x8, int z8, int x15, int z15) {
	public DecoCoords(Random rand, int x0, int z0) {
		this(rand, x0, z0, x0 + 8, z0 + 8, x0 + 15, z0 + 15);
	}

	public void applyRandPos(BlockPos pos) {
		pos.x = this.rand.nextInt(16) + this.x8;
		pos.z = this.rand.nextInt(16) + this.z8;
	}
}
