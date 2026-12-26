package com.captrojo.crwg.util.position;

import javax.annotation.Nonnull;

import com.captrojo.crwg.annotation.Direction;

import net.minecraftforge.common.util.ForgeDirection;

public interface IBlockPos {
	int x();

	int y();

	int z();

	IBlockPos down();

	IBlockPos up();

	IBlockPos north();

	IBlockPos south();

	IBlockPos west();

	IBlockPos east();

	IBlockPos northeast();

	IBlockPos southeast();

	IBlockPos northwest();

	IBlockPos southwest();

	IBlockPos down(int amount);

	IBlockPos up(int amount);

	IBlockPos north(int amount);

	IBlockPos south(int amount);

	IBlockPos west(int amount);

	IBlockPos east(int amount);

	IBlockPos northeast(int amount);

	IBlockPos southeast(int amount);

	IBlockPos northwest(int amount);

	IBlockPos southwest(int amount);

	IBlockPos offset(@Nonnull ForgeDirection dir);

	IBlockPos offset(@Nonnull Directions dir);

	IBlockPos offset(@Direction int dir);

	IBlockPos offset(@Nonnull ForgeDirection dir, final int amount);

	IBlockPos offset(@Nonnull Directions dir, final int amount);

	IBlockPos offset(@Direction int dir, final int amount);

	IBlockPos offset(int x, int y, int z);

	IBlockPos offsetX(int amount);

	IBlockPos offsetY(int amount);

	IBlockPos offsetZ(int amount);

	IBlockPos copy();

	default int distanceSquared(final IBlockPos that) {
		int dx = this.x() - that.x();
		int dy = this.y() - that.y();
		int dz = this.z() - that.z();
		return dx * dx + dy * dy + dz * dz;
	}

	default int horzDistanceSquared(final IBlockPos that) {
		int dx = this.x() - that.x();
		int dz = this.z() - that.z();
		return dx * dx + dz * dz;
	}
}
