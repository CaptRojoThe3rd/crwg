package com.captrojo.crwg.world.gen.layer;

import com.captrojo.crwg.util.cache.ArrayCaches;

public abstract class Layer<T, P> {
	protected final ArrayCaches caches;
	private final long base_seed;
	private long world_seed;
	private long chunk_seed;

	protected Layer<P, ?> parent;

	public Layer(ArrayCaches caches) {
		this.caches = caches;
		this.base_seed = 0L;
	}

	public Layer(ArrayCaches caches, long base_seed) {
		this.caches = caches;
		long tmp = base_seed;
		tmp *= tmp * 6364136223846793005L + 1442695040888963407L;
		tmp += base_seed;
		tmp *= tmp * 6364136223846793005L + 1442695040888963407L;
		tmp += base_seed;
		tmp *= tmp * 6364136223846793005L + 1442695040888963407L;
		tmp += base_seed;
		this.base_seed = tmp;
	}

	public Layer(ArrayCaches caches, Layer<P, ?> parent) {
		this(caches, 0L);
		this.parent = parent;
	}

	public Layer(ArrayCaches caches, long base_seed, Layer<P, ?> parent) {
		this(caches, base_seed);
		this.parent = parent;
	}

	public abstract T generate(int ax, int ay, int aw, int ah);

	public void setWorldSeed(long world_seed) {
		if (this.parent != null) {
			this.parent.setWorldSeed(world_seed);
		}
		this.world_seed = world_seed;
		this.world_seed *= this.world_seed * 6364136223846793005L + 1442695040888963407L;
		this.world_seed += this.base_seed;
		this.world_seed *= this.world_seed * 6364136223846793005L + 1442695040888963407L;
		this.world_seed += this.base_seed;
		this.world_seed *= this.world_seed * 6364136223846793005L + 1442695040888963407L;
		this.world_seed += this.base_seed;
	}

	protected final void initChunkSeed(int x, int z) {
		this.chunk_seed = this.world_seed;
		this.chunk_seed *= this.chunk_seed * 6364136223846793005L + 1442695040888963407L;
		this.chunk_seed += x;
		this.chunk_seed *= this.chunk_seed * 6364136223846793005L + 1442695040888963407L;
		this.chunk_seed += z;
		this.chunk_seed *= this.chunk_seed * 6364136223846793005L + 1442695040888963407L;
		this.chunk_seed += x;
		this.chunk_seed *= this.chunk_seed * 6364136223846793005L + 1442695040888963407L;
		this.chunk_seed += z;
	}

	protected final byte randByteQL() {
		return (byte) (this.chunk_seed >> 48);
	}

	protected final int randIntQL() {
		return (int) (this.chunk_seed >> 24);
	}

	protected final long randLongQL() {
		return this.chunk_seed;
	}

	protected final byte randByteQL(byte bound) {
		return (byte) ((this.chunk_seed >> 48) % (long) bound);
	}

	protected final int randIntQL(int bound) {
		return (int) ((this.chunk_seed >> 24) % (long) bound);
	}

	protected final long randLongQL(long bound) {
		return this.chunk_seed % bound;
	}

	protected final byte randByte(byte bound) {
		byte n = (byte) ((this.chunk_seed >> 48) % (long) bound);

		if (n < 0) {
			n += bound;
		}

		this.chunk_seed *= this.chunk_seed * 6364136223846793005L + 1442695040888963407L;
		this.chunk_seed += this.world_seed;
		return n;
	}

	protected final int randInt(int bound) {
		int n = (int) ((this.chunk_seed >> 24) % (long) bound);

		if (n < 0) {
			n += bound;
		}

		this.chunk_seed *= this.chunk_seed * 6364136223846793005L + 1442695040888963407L;
		this.chunk_seed += this.world_seed;
		return n;
	}

	protected final long randLong(long bound) {
		long n = this.chunk_seed % bound;

		if (n < 0) {
			n += bound;
		}

		this.chunk_seed *= this.chunk_seed * 6364136223846793005L + 1442695040888963407L;
		this.chunk_seed += this.world_seed;
		return n;
	}

	protected final byte selectRand(byte... bytes) {
		return bytes[this.randInt(bytes.length)];
	}

	protected final int selectRand(int... ints) {
		return ints[this.randInt(ints.length)];
	}

	protected final long selectRand(long... longs) {
		return longs[this.randInt(longs.length)];
	}

	protected final byte selectModeOrRand(byte n1, byte n2, byte n3, byte n4) {

		if (n2 == n3 && n3 == n4) {
			return n2;
		}
		if (
/* @formatter:off */
			(n1 == n2 && n1 == n3)
			|| (n1 == n2 && n1 == n4)
			|| (n1 == n3 && n1 == n4)
			|| (n1 == n2 && n3 != n4)
			|| (n1 == n3 && n2 != n4)
			|| (n1 == n4 && n2 != n3)
/* @formatter:on */
		) {
			return n1;
		}
		if ((n2 == n3 && n1 != n4) || (n2 == n4 && n1 != n3)) {
			return n2;
		}
		if (n3 == n4 && n1 != n2) {
			return n3;
		}
		return this.selectRand(n1, n2, n3, n4);
	}

	protected final int selectModeOrRand(int n1, int n2, int n3, int n4) {

		if (n2 == n3 && n3 == n4) {
			return n2;
		}
		if (
/* @formatter:off */
			(n1 == n2 && n1 == n3)
			|| (n1 == n2 && n1 == n4)
			|| (n1 == n3 && n1 == n4)
			|| (n1 == n2 && n3 != n4)
			|| (n1 == n3 && n2 != n4)
			|| (n1 == n4 && n2 != n3)
/* @formatter:on */
		) {
			return n1;
		}
		if ((n2 == n3 && n1 != n4) || (n2 == n4 && n1 != n3)) {
			return n2;
		}
		if (n3 == n4 && n1 != n2) {
			return n3;
		}
		return this.selectRand(n1, n2, n3, n4);
	}

	protected final long selectModeOrRand(long n1, long n2, long n3, long n4) {

		if (n2 == n3 && n3 == n4) {
			return n2;
		}
		if (
/* @formatter:off */
			(n1 == n2 && n1 == n3)
			|| (n1 == n2 && n1 == n4)
			|| (n1 == n3 && n1 == n4)
			|| (n1 == n2 && n3 != n4)
			|| (n1 == n3 && n2 != n4)
			|| (n1 == n4 && n2 != n3)
/* @formatter:on */
		) {
			return n1;
		}
		if ((n2 == n3 && n1 != n4) || (n2 == n4 && n1 != n3)) {
			return n2;
		}
		if (n3 == n4 && n1 != n2) {
			return n3;
		}
		return this.selectRand(n1, n2, n3, n4);
	}

	protected final byte[] getByteArray(int size) {
		return this.caches.byte_cache().getArray(size);
	}

	protected final int[] getIntArray(int size) {
		return this.caches.int_cache().getArray(size);
	}

	protected final long[] getLongArray(int size) {
		return this.caches.long_cache().getArray(size);
	}
}
