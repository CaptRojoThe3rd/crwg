package com.captrojo.crwg.mixins.early.common;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.captrojo.crwg.util.block.BlockChecks;

import net.minecraft.block.Block;
import net.minecraft.block.BlockStem;

@Mixin(BlockStem.class)
public abstract class BlockStemMixin {
	@Inject(
		method = "canPlaceBlockOn(Lnet/minecraft/block/Block;)Z",
		at = @At("HEAD"),
		cancellable = true
	)
	private void canPlaceBlockOn_allowGrass(final Block ground, final CallbackInfoReturnable<Boolean> cir) {
		if (BlockChecks.isGrass(ground) || BlockChecks.isAnyDirt(ground)) {
			cir.setReturnValue(true);
			cir.cancel();
		}
	}
}
