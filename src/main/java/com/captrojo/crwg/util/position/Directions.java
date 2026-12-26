package com.captrojo.crwg.util.position;

public enum Directions {
	DOWN(0, -1, 0),
	UP(0, 1, 0),

	NORTH(0, 0, -1),
	SOUTH(0, 0, 1),
	WEST(-1, 0, 0),
	EAST(1, 0, 0),
	NE(1, 0, -1),
	SE(1, 0, 1),
	NW(-1, 0, -1),
	SW(-1, 0, 1),

	DN_NORTH(0, -1, -1),
	DN_SOUTH(0, -1, 1),
	DN_WEST(-1, -1, 0),
	DN_EAST(1, -1, 0),
	DN_NE(1, -1, -1),
	DN_SE(1, -1, 1),
	DN_NW(-1, -1, -1),
	DN_SW(-1, -1, 1),

	UP_NORTH(0, 1, -1),
	UP_SOUTH(0, 1, 1),
	UP_WEST(-1, 1, 0),
	UP_EAST(1, 1, 0),
	UP_NE(1, 1, -1),
	UP_SE(1, 1, 1),
	UP_NW(-1, 1, -1),
	UP_SW(-1, 1, 1);

	public static final byte[] X_OFFS;
	public static final byte[] Y_OFFS;
	public static final byte[] Z_OFFS;

	public static final Directions[] OPPOSITES;
	public static final byte[] OPPOSITE_INDICES;

	static {
		int length = Directions.values().length;

		X_OFFS = new byte[length];
		Y_OFFS = new byte[length];
		Z_OFFS = new byte[length];
		for (int i = 0; i < length; i++) {
			X_OFFS[i] = (byte) Directions.values()[i].x_offs;
			Y_OFFS[i] = (byte) Directions.values()[i].y_offs;
			Z_OFFS[i] = (byte) Directions.values()[i].z_offs;
		}

		OPPOSITES = new Directions[] {
			UP,
			DOWN,

			SOUTH,
			NORTH,
			EAST,
			WEST,
			SW,
			NW,
			SE,
			NE,

			UP_SOUTH,
			UP_NORTH,
			UP_EAST,
			UP_WEST,
			UP_SW,
			UP_NW,
			UP_SE,
			UP_NE,

			DN_SOUTH,
			DN_NORTH,
			DN_EAST,
			DN_WEST,
			DN_SW,
			DN_NW,
			DN_SE,
			DN_NE,
		};

		OPPOSITE_INDICES = new byte[length];
		for (int i = 0; i < length; i++) {
			OPPOSITE_INDICES[i] = (byte) OPPOSITES[i].ordinal();
		}
	}

	public final int x_offs;
	public final int y_offs;
	public final int z_offs;

	Directions(final int x_offs, final int y_offs, final int z_offs) {
		this.x_offs = x_offs;
		this.y_offs = y_offs;
		this.z_offs = z_offs;
	}
}
