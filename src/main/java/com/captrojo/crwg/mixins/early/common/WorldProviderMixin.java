package com.captrojo.crwg.mixins.early.common;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.captrojo.crwg.world.WorldChunkManagerCRWG;
import com.captrojo.crwg.world.customization.BiomeTypeMode;
import com.captrojo.crwg.world.customization.LandTypeMode;

import net.minecraft.world.WorldProvider;

@Mixin(WorldProvider.class)
public abstract class WorldProviderMixin {
	@Inject(method = "canCoordinateBeSpawn(II)Z", at = @At("HEAD"), cancellable = true)
	private void canCoordinateBeSpawn_handleSingleBiomeOrLandTypeWorld(
		final int x, final int z, final CallbackInfoReturnable<Boolean> cir
	) {
		WorldProvider self = (WorldProvider) (Object) this;
		if (self.worldChunkMgr instanceof WorldChunkManagerCRWG wcm) {
			if (
				wcm.optns().biome_mode == BiomeTypeMode.SINGLE
				|| wcm.optns().land_mode == LandTypeMode.SINGLE
			) {
				cir.setReturnValue(true);
				cir.cancel();
			}
		}
	}
}
