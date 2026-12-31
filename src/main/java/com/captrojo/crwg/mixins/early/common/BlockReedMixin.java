package com.captrojo.crwg.mixins.early.common;

import java.util.Random;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import com.llamalad7.mixinextras.sugar.Local;

import com.captrojo.crwg.block.data.SoilBlock;

import net.minecraft.block.Block;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.BlockReed;
import net.minecraft.world.World;

@Mixin(BlockReed.class)
public abstract class BlockReedMixin {
	@ModifyVariable(
		method = "updateTick(Lnet/minecraft/world/World;IIILjava/util/Random;)V",
		at = @At(
			value = "INVOKE_ASSIGN",
			target = "Lnet/minecraft/world/World;getBlockMetadata(III)I"
		),
		ordinal = 1
	)
	private int updateTick_growCropBasedOnSoilFertility(
		int i1,
		final @Local(index = 1, argsOnly = true) World world,
		final @Local(index = 2, argsOnly = true) int x,
		final @Local(index = 3, argsOnly = true) int y,
		final @Local(index = 4, argsOnly = true) int z,
		final @Local(index = 5, argsOnly = true) Random rand
	) {
		final BlockReed self = (BlockReed) (Object) this;

		Block gnd = null;
		for (int yo = 0; yo < 3; yo++) {
			gnd = world.getBlock(x, y - yo, z);
			if (gnd != self) {
				break;
			}
		}
		float fertility;
		if (gnd instanceof SoilBlock soil) {
			fertility = soil.getSoilType().reed_fertility();
		} else if (gnd instanceof BlockFalling) {
			fertility = 1.5F;
		} else {
			fertility = 1.0F;
		}

		if (fertility > 1.0F) {
			if (i1 == 15) {
				/* will be incremented by vanilla code, so subtract 1 */
				i1 = ((rand.nextFloat() + 1.0F) < fertility) ? 0 : -1;
				/* since we changed i1, vanilla code won't place the new block */
				world.setBlock(x, y + 1, z, self);
			} else {
				if ((rand.nextFloat() + 1.0F) < fertility) {
					i1++;
				}
			}
		} else if (rand.nextFloat() > fertility) {
			i1--;
		}

		return i1;
	}
}
