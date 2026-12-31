package com.captrojo.crwg.mixins.early.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import com.captrojo.crwg.block.ModBlocks;

import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

@Mixin(ItemBlock.class)
public abstract class ItemBlockMixin {
	@Inject(
		method = "func_150936_a(Lnet/minecraft/world/World;IIIILnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/item/ItemStack;)Z",
		at = @At(
			value = "INVOKE_ASSIGN",
			target = "Lnet/minecraft/world/World;getBlock(III)Lnet/minecraft/block/Block;"
		),
		locals = LocalCapture.CAPTURE_FAILHARD,
		cancellable = true
	)
	private void func_150936_a_handleSnowedPlant(
		final World world,
		final int x, final int y, final int z,
		final int side,
		final EntityPlayer player,
		final ItemStack stack,
		
		final CallbackInfoReturnable<Boolean> cir,
		
		final Block block
	) {
		if (((Object) this) == Item.getItemFromBlock(Blocks.snow_layer)) {
			if (block instanceof BlockBush || block == ModBlocks.snowed_plant) {
				cir.setReturnValue(true);
				cir.cancel();
			}
		}
	}
}
