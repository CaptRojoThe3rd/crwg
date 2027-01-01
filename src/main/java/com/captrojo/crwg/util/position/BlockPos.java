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

	public BlockPos(int x, int y, int z) {
		this.x = x;
		this.y = y;
		this.z = z;
	}

	public void go(@Nonnull ForgeDirection dir) {
		this.x += dir.offsetX;
		this.y += dir.offsetY;
		this.z += dir.offsetZ;
	}

	public void go(@Nonnull Directions dir) {
		this.x += dir.x_offs;
		this.y += dir.y_offs;
		this.z += dir.z_offs;
	}

	public void go(@Direction int dir) {
		this.x += Directions.X_OFFS[dir];
		this.y += Directions.Y_OFFS[dir];
		this.z += Directions.Z_OFFS[dir];
	}

	public void go(@Nonnull ForgeDirection dir, int amount) {
		this.x += dir.offsetX * amount;
		this.y += dir.offsetY * amount;
		this.z += dir.offsetZ * amount;
	}

	public void go(@Nonnull Directions dir, int amount) {
		this.x += dir.x_offs * amount;
		this.y += dir.y_offs * amount;
		this.z += dir.z_offs * amount;
	}

	public void go(@Direction int dir, int amount) {
		this.x += Directions.X_OFFS[dir] * amount;
		this.y += Directions.Y_OFFS[dir] * amount;
		this.z += Directions.Z_OFFS[dir] * amount;
	}

	public void go(int x_offs, int y_offs, int z_offs) {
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
	public BlockPos down(int amount) {
		return new BlockPos(this.x, this.y - amount, this.z);
	}

	@Override
	public BlockPos up(int amount) {
		return new BlockPos(this.x, this.y + amount, this.z);
	}

	@Override
	public BlockPos north(int amount) {
		return new BlockPos(this.x, this.y, this.z - amount);
	}

	@Override
	public BlockPos south(int amount) {
		return new BlockPos(this.x, this.y, this.z + amount);
	}

	@Override
	public BlockPos west(int amount) {
		return new BlockPos(this.x - amount, this.y, this.z);
	}

	@Override
	public BlockPos east(int amount) {
		return new BlockPos(this.x + amount, this.y, this.z);
	}

	@Override
	public BlockPos northeast(int amount) {
		return new BlockPos(this.x + amount, this.y, this.z - amount);
	}

	@Override
	public BlockPos southeast(int amount) {
		return new BlockPos(this.x + amount, this.y, this.z + amount);
	}

	@Override
	public BlockPos northwest(int amount) {
		return new BlockPos(this.x - amount, this.y, this.z - amount);
	}

	@Override
	public BlockPos southwest(int amount) {
		return new BlockPos(this.x - amount, this.y, this.z + amount);
	}

	@Override
	public BlockPos offset(@Nonnull ForgeDirection dir) {
		return new BlockPos(this.x + dir.offsetX, this.y + dir.offsetY, this.z + dir.offsetZ);
	}

	@Override
	public BlockPos offset(@Nonnull Directions dir) {
		return new BlockPos(this.x + dir.x_offs, this.y + dir.y_offs, this.z + dir.z_offs);
	}

	@Override
	public BlockPos offset(@Direction int dir) {
		return new BlockPos(
			this.x + Directions.X_OFFS[dir],
			this.y + Directions.Y_OFFS[dir],
			this.z + Directions.Z_OFFS[dir]
		);
	}

	@Override
	public BlockPos offset(@Nonnull ForgeDirection dir, int amount) {
		return new BlockPos(
			this.x + dir.offsetX * amount,
			this.y + dir.offsetY * amount,
			this.z + dir.offsetZ * amount
		);
	}

	@Override
	public BlockPos offset(@Nonnull Directions dir, int amount) {
		return new BlockPos(
			this.x + dir.x_offs * amount,
			this.y + dir.y_offs * amount,
			this.z + dir.z_offs * amount
		);
	}

	@Override
	public BlockPos offset(@Direction int dir, int amount) {
		return new BlockPos(
			this.x + Directions.X_OFFS[dir] * amount,
			this.y + Directions.Y_OFFS[dir] * amount,
			this.z + Directions.Z_OFFS[dir] * amount
		);
	}

	@Override
	public BlockPos offset(int x, int y, int z) {
		return new BlockPos(this.x + x, this.y + y, this.z + z);
	}

	@Override
	public BlockPos offsetX(int amount) {
		return new BlockPos(this.x + amount, this.y, this.z);
	}

	@Override
	public BlockPos offsetY(int amount) {
		return new BlockPos(this.x, this.y + amount, this.z);
	}

	@Override
	public BlockPos offsetZ(int amount) {
		return new BlockPos(this.x, this.y, this.z + amount);
	}

	@Override
	public BlockPos copy() {
		return new BlockPos(this.x, this.y, this.z);
	}

	public static Iterable<BlockPos> getAllInBox(IBlockPos pos1, IBlockPos pos2) {
		return getAllInBox(pos1.x(), pos1.y(), pos1.z(), pos2.x(), pos2.y(), pos2.z());
	}

	public static Iterable<BlockPos> getAllInBox(
		int min_x, int min_y, int min_z,
		int max_x, int max_y, int max_z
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
