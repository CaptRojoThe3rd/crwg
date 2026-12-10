package com.captrojo.crwg.mixins.early.common;

import java.util.Random;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import com.captrojo.crwg.block.data.SoilBlock;

import net.minecraft.block.Block;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.BlockReed;
import net.minecraft.world.World;

@Mixin(BlockReed.class)
public abstract class BlockReedMixin {
	@Inject(
		method = "updateTick(Lnet/minecraft/world/World;IIILjava/util/Random;)V",
		at = @At(value = "INVOKE_ASSIGN", target = "Lnet/minecraft/world/World;getBlockMetadata(III)I"),
		locals = LocalCapture.CAPTURE_FAILSOFT
	)
	private void updateTick_growCropBasedOnSoilFertility(
		final World world,
		final int x, final int y, final int z,
		final Random rand,
		final CallbackInfo ci,
		int i1
	) {
		final BlockReed self = (BlockReed) (Object) this;

		Block gnd = null;
		for (int yo = 0; yo < 3; yo++) {
			gnd = world.getBlock(x, y, z);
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
	}
}
