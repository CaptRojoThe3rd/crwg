package com.captrojo.crwg.world.gen.longlayer;

import net.minecraft.world.gen.layer.GenLayer;

public abstract class GenLayerLong extends GenLayer {
	protected GenLayerLong l_parent;

	public GenLayerLong(final long base_seed) {
		super(base_seed);
	}

	public abstract long[] getLongs(final int ax, final int ay, final int aw, final int ah);

	protected void setParent(final GenLayerLong parent) {
		this.l_parent = parent;
		this.parent = parent;
	}

	protected long selectRandom(final long... p_151619_1_) {
		return p_151619_1_[this.nextInt(p_151619_1_.length)];
	}

	protected long selectModeOrRandom(final long p1, final long p2, final long p3, final long p4) {
		/* I hope this is just a result of the decompiler and not something
		 * Mojang actually wrote...
		 */
		return p2 == p3 && p3 == p4 ? p2 : (p1 == p2 && p1 == p3 ? p1 : (p1 == p2 && p1 == p4 ? p1 : (p1 == p3 && p1 == p4 ? p1 : (p1 == p2 && p3 != p4 ? p1 : (p1 == p3 && p2 != p4 ? p1 : (p1 == p4 && p2 != p3 ? p1 : (p2 == p3 && p1 != p4 ? p2 : (p2 == p4 && p1 != p3 ? p2 : (p3 == p4 && p1 != p2 ? p3 : this.selectRandom(new long[] {p1, p2, p3, p4}))))))))));
	}

	@Override
	public int[] getInts(final int ax, final int ay, final int aw, final int ah) {
		throw new UnsupportedOperationException();
	}
}
