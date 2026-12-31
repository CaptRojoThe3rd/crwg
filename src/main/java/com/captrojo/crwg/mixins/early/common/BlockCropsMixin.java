package com.captrojo.crwg.mixins.early.common;

import java.util.Random;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import com.llamalad7.mixinextras.sugar.Local;

import com.captrojo.crwg.block.BlockFarmlandCRWG;

import net.minecraft.block.Block;
import net.minecraft.block.BlockCrops;
import net.minecraft.world.World;

@Mixin(BlockCrops.class)
public abstract class BlockCropsMixin {
	@ModifyArg(
		method = "updateTick(Lnet/minecraft/world/World;IIILjava/util/Random;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/World;setBlockMetadataWithNotify(IIIII)Z"
		),
		index = 3
	)
	private int updateTick_growCropBasedOnSoilFertility(
		int l,
		final @Local(index = 1, argsOnly = true) World world,
		final @Local(index = 2, argsOnly = true) int x,
		final @Local(index = 3, argsOnly = true) int y,
		final @Local(index = 4, argsOnly = true) int z,
		final @Local(index = 5, argsOnly = true) Random rand
	) {
		Block ground = world.getBlock(x, y - 1, z);
		float fertility;
		if (ground instanceof BlockFarmlandCRWG farmland) {
			fertility = farmland.getSoilType().fertility();
		} else {
			fertility = 1.0F;
		}
		if (fertility > 1.0F && l != 7) {
			if ((rand.nextFloat() + 1.0F) < fertility) {
				l++;
			}
		} else if (rand.nextFloat() > fertility) {
			l--;
		}
		return l;
	}
}
