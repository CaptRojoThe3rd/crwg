package com.captrojo.crwg.util.position;

import java.util.Iterator;

import javax.annotation.Nonnull;

import com.google.common.collect.AbstractIterator;

import com.captrojo.crwg.annotation.Direction;

import net.minecraftforge.common.util.ForgeDirection;

/* Hey look! GTNH made a class that I don't like again! */
public final class BlockPos implements IBlockPos {
	public int x;
	public int y;
	public int z;

	public BlockPos() {
	}

	public BlockPos(final int x, final int y, final int z) {
		this.x = x;
		this.y = y;
		this.z = z;
	}

	public void go(final @Nonnull ForgeDirection dir) {
		this.x += dir.offsetX;
		this.y += dir.offsetY;
		this.z += dir.offsetZ;
	}

	public void go(final @Nonnull Directions dir) {
		this.x += dir.x_offs;
		this.y += dir.y_offs;
		this.z += dir.z_offs;
	}

	public void go(final @Direction int dir) {
		this.x += Directions.X_OFFS[dir];
		this.y += Directions.Y_OFFS[dir];
		this.z += Directions.Z_OFFS[dir];
	}

	public void go(final @Nonnull ForgeDirection dir, final int amount) {
		this.x += dir.offsetX * amount;
		this.y += dir.offsetY * amount;
		this.z += dir.offsetZ * amount;
	}

	public void go(final @Nonnull Directions dir, final int amount) {
		this.x += dir.x_offs * amount;
		this.y += dir.y_offs * amount;
		this.z += dir.z_offs * amount;
	}

	public void go(final @Direction int dir, final int amount) {
		this.x += Directions.X_OFFS[dir] * amount;
		this.y += Directions.Y_OFFS[dir] * amount;
		this.z += Directions.Z_OFFS[dir] * amount;
	}

	public void go(final int x_offs, final int y_offs, final int z_offs) {
		this.x += x_offs;
		this.y += y_offs;
		this.z += z_offs;
	}

	@Override
	public int x() {
		return this.x;
	}

	@Override
	public int y() {
		return this.y;
	}

	@Override
	public int z() {
		return this.z;
	}

	@Override
	public BlockPos down() {
		return new BlockPos(this.x, this.y - 1, this.z);
	}

	@Override
	public BlockPos up() {
		return new BlockPos(this.x, this.y + 1, this.z);
	}

	@Override
	public BlockPos north() {
		return new BlockPos(this.x, this.y, this.z - 1);
	}

	@Override
	public BlockPos south() {
		return new BlockPos(this.x, this.y, this.z + 1);
	}

	@Override
	public BlockPos west() {
		return new BlockPos(this.x - 1, this.y, this.z);
	}

	@Override
	public BlockPos east() {
		return new BlockPos(this.x + 1, this.y, this.z);
	}

	@Override
	public BlockPos northeast() {
		return new BlockPos(this.x + 1, this.y, this.z - 1);
	}

	@Override
	public BlockPos southeast() {
		return new BlockPos(this.x + 1, this.y, this.z + 1);
	}

	@Override
	public BlockPos northwest() {
		return new BlockPos(this.x - 1, this.y, this.z - 1);
	}

	@Override
	public BlockPos southwest() {
		return new BlockPos(this.x - 1, this.y, this.z + 1);
	}

	@Override
	public BlockPos down(final int amount) {
		return new BlockPos(this.x, this.y - amount, this.z);
	}

	@Override
	public BlockPos up(final int amount) {
		return new BlockPos(this.x, this.y + amount, this.z);
	}

	@Override
	public BlockPos north(final int amount) {
		return new BlockPos(this.x, this.y, this.z - amount);
	}

	@Override
	public BlockPos south(final int amount) {
		return new BlockPos(this.x, this.y, this.z + amount);
	}

	@Override
	public BlockPos west(final int amount) {
		return new BlockPos(this.x - amount, this.y, this.z);
	}

	@Override
	public BlockPos east(final int amount) {
		return new BlockPos(this.x + amount, this.y, this.z);
	}

	@Override
	public BlockPos northeast(final int amount) {
		return new BlockPos(this.x + amount, this.y, this.z - amount);
	}

	@Override
	public BlockPos southeast(final int amount) {
		return new BlockPos(this.x + amount, this.y, this.z + amount);
	}

	@Override
	public BlockPos northwest(final int amount) {
		return new BlockPos(this.x - amount, this.y, this.z - amount);
	}

	@Override
	public BlockPos southwest(final int amount) {
		return new BlockPos(this.x - amount, this.y, this.z + amount);
	}

	@Override
	public BlockPos offset(final @Nonnull ForgeDirection dir) {
		return new BlockPos(this.x + dir.offsetX, this.y + dir.offsetY, this.z + dir.offsetZ);
	}

	@Override
	public BlockPos offset(final @Nonnull Directions dir) {
		return new BlockPos(this.x + dir.x_offs, this.y + dir.y_offs, this.z + dir.z_offs);
	}

	@Override
	public BlockPos offset(final @Direction int dir) {
		return new BlockPos(
			this.x + Directions.X_OFFS[dir],
			this.y + Directions.Y_OFFS[dir],
			this.z + Directions.Z_OFFS[dir]
		);
	}

	@Override
	public BlockPos offset(final @Nonnull ForgeDirection dir, final int amount) {
		return new BlockPos(
			this.x + dir.offsetX * amount,
			this.y + dir.offsetY * amount,
			this.z + dir.offsetZ * amount
		);
	}

	@Override
	public BlockPos offset(final @Nonnull Directions dir, final int amount) {
		return new BlockPos(
			this.x + dir.x_offs * amount,
			this.y + dir.y_offs * amount,
			this.z + dir.z_offs * amount
		);
	}

	@Override
	public BlockPos offset(final @Direction int dir, final int amount) {
		return new BlockPos(
			this.x + Directions.X_OFFS[dir] * amount,
			this.y + Directions.Y_OFFS[dir] * amount,
			this.z + Directions.Z_OFFS[dir] * amount
		);
	}

	@Override
	public BlockPos offset(final int x, final int y, final int z) {
		return new BlockPos(this.x + x, this.y + y, this.z + z);
	}

	@Override
	public BlockPos offsetX(final int amount) {
		return new BlockPos(this.x + amount, this.y, this.z);
	}

	@Override
	public BlockPos offsetY(final int amount) {
		return new BlockPos(this.x, this.y + amount, this.z);
	}

	@Override
	public BlockPos offsetZ(final int amount) {
		return new BlockPos(this.x, this.y, this.z + amount);
	}

	@Override
	public BlockPos copy() {
		return new BlockPos(this.x, this.y, this.z);
	}

	public static Iterable<BlockPos> getAllInBox(final IBlockPos pos1, final IBlockPos pos2) {
		return getAllInBox(pos1.x(), pos1.y(), pos1.z(), pos2.x(), pos2.y(), pos2.z());
	}

	public static Iterable<BlockPos> getAllInBox(
		final int min_x, final int min_y, final int min_z,
		final int max_x, final int max_y, final int max_z
	) {
		return new Iterable<>() {
			@Override
			public Iterator<BlockPos> iterator() {
				return new AbstractIterator<>() {
					private BlockPos pos;

					@Override
					protected BlockPos computeNext() {
						if (this.pos == null) {
							this.pos = new BlockPos(min_x, min_y, min_z);
							return this.pos;
						}

						if (
							this.pos.x == max_x
							&& this.pos.y == max_y
							&& this.pos.z == max_z
						) {
							return this.endOfData();
						}

						if (this.pos.x < max_x) {
							this.pos.x++;
						} else if (this.pos.y < max_y) {
							this.pos.x = min_x;
							this.pos.y++;
						} else if (this.pos.z < max_z) {
							this.pos.x = min_x;
							this.pos.y = min_y;
							this.pos.z++;
						}
						return this.pos;
					}
				};
			}
		};
	}
}
