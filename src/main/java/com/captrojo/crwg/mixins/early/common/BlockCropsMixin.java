package com.captrojo.crwg.mixins.early.common;

import java.util.Random;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import com.captrojo.crwg.block.BlockFarmlandCRWG;

import net.minecraft.block.Block;
import net.minecraft.block.BlockCrops;
import net.minecraft.world.World;

@Mixin(BlockCrops.class)
public abstract class BlockCropsMixin {
	@Inject(
		method = "updateTick(Lnet/minecraft/world/World;IIILjava/util/Random;)V",
		at = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;setBlockMetadataWithNotify(IIIII)Z"),
		locals = LocalCapture.CAPTURE_FAILSOFT
	)
	private void updateTick_growCropBasedOnSoilFertility(
		final World world,
		final int x, final int y, final int z,
		final Random rand,
		final CallbackInfo ci,
		int l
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
	}
}
