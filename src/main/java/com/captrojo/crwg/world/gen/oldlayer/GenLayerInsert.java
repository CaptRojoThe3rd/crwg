package com.captrojo.crwg.world.gen.oldlayer;

import net.minecraft.world.gen.layer.GenLayer;

public class GenLayerInsert extends GenLayer {
	private int[] array;

	public GenLayerInsert() {
		super(0L);
	}

	public void insert(final int[] array) {
		this.array = array;
	}

	@Override
	public int[] getInts(final int ax, final int ay, final int aw, final int ah) {
		return this.array;
	}
}
