package com.captrojo.crwg.mixins.early.common;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import com.captrojo.crwg.block.BlockSnowedPlant;

import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemSnow;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

@Mixin(ItemSnow.class)
public abstract class ItemSnowMixin {
	@Inject(
		method = "onItemUse(Lnet/minecraft/item/ItemStack;Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/world/World;IIIIFFF)Z",
		at = @At(
			value = "INVOKE_ASSIGN",
			target = "Lnet/minecraft/world/World;getBlock(III)Lnet/minecraft/block/Block;"
		),
		locals = LocalCapture.CAPTURE_FAILHARD,
		cancellable = true
	)
	private void onItemUse_addSnowToPlants(
		final ItemStack stack,
		final EntityPlayer player,
		final World world,
		final int x, final int y, final int z,
		final int side,
		final float hx, final float hy, final float hz,

		final CallbackInfoReturnable<Boolean> cir,

		final Block block
	) {
		ItemSnow self = (ItemSnow) (Object) this;
		if (!BlockSnowedPlant.tryPlaceAt(world, x, y, z)) {
			return;
		}
		world.playSoundEffect(
			(double) x + 0.5, (double) y + 0.5, (double) z + 0.5,
			self.field_150939_a.stepSound.func_150496_b(),
			(self.field_150939_a.stepSound.getVolume() + 1.0F) / 2.0F,
			self.field_150939_a.stepSound.getPitch() * 0.8F
		);
		stack.stackSize--;
		cir.setReturnValue(true);
		cir.cancel();
	}
}
