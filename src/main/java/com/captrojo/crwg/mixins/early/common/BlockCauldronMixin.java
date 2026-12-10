package com.captrojo.crwg.mixins.early.common;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.captrojo.crwg.block.ModBlocks;
import com.captrojo.crwg.world.biome.data.SoilMaps;

import net.minecraft.block.BlockCauldron;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

@Mixin(BlockCauldron.class)
public abstract class BlockCauldronMixin {
	@Inject(
		method = "onBlockActivated(Lnet/minecraft/world/World;IIILnet/minecraft/entity/player/EntityPlayer;IFFF)Z",
		at = @At("HEAD"),
		cancellable = true
	)
	private void onBlockActivated_soilCauldron(
		final World world,
		final int x, final int y, final int z,
		final EntityPlayer player,
		final int side,
		final float sx, final float sy, final float sz,
		final CallbackInfoReturnable<Boolean> cir
	) {
		if (world.isRemote || world.getBlockMetadata(x, y, z) != 0) {
			return;
		}
		ItemStack stack = player.getHeldItem();
		if (stack == null) {
			return;
		}
		Item item = stack.getItem();
		if (item instanceof ItemBlock ib) {
			if (SoilMaps.BLOCK_TO_SOIL_MAP.containsKey(ib.field_150939_a)) {
				ModBlocks.soil_cauldron.onBlockActivated(
					world, x, y, z, player, side, sx, sy, sz
				);
				cir.setReturnValue(true);
			}
		}
	}
}
