package com.captrojo.crwg.mixins.early.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.captrojo.crwg.config.ClientConfig;
import com.captrojo.crwg.main.CRWG;

import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.util.IIcon;

@Mixin(BlockLiquid.class)
public class BlockLiquidMixin {
	@Shadow(remap = false) private IIcon[] field_149806_a;

	@Inject(
		method = "registerBlockIcons(Lnet/minecraft/client/renderer/texture/IIconRegister;)V",
		at = @At(value = "RETURN")
	)
	private void registerBlockIcons_grayscaleTextures(IIconRegister reg, CallbackInfo ci) {
		BlockLiquid self = (BlockLiquid) (Object) this;
		if (ClientConfig.modern_water_colors && self.getMaterial() == Material.water) {
			crwg$icon_colored_water_still = this.field_149806_a[0];
			crwg$icon_colored_water_flow = this.field_149806_a[1];
			this.field_149806_a[0] = reg.registerIcon(CRWG.ident("water_still"));
			this.field_149806_a[1] = reg.registerIcon(CRWG.ident("water_flow"));
		}
	}

	@Unique private static IIcon crwg$icon_colored_water_still;
	@Unique private static IIcon crwg$icon_colored_water_flow;

	@Inject(
		method = "getLiquidIcon(Ljava/lang/String;)Lnet/minecraft/util/IIcon;",
		at = @At(value = "HEAD"),
		cancellable = true
	)
	private static void getLiquidIcon_handleGrayscaleTextures(
		String name, CallbackInfoReturnable<IIcon> cir
	) {
		if (ClientConfig.modern_water_colors) {
			if (name.equals("water_still")) {
				cir.setReturnValue(crwg$icon_colored_water_still);
			} else if (name.equals("water_flow")) {
				cir.setReturnValue(crwg$icon_colored_water_flow);
			}
		}
	}
}
